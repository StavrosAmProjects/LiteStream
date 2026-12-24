#!/bin/bash
# Checks that this Mac can build and run LiteStream. Usage: ./tools/doctor.sh
# Prints OK / WARN / FAIL with a fix for each problem; exits 1 if anything FAILs.

fails=0
ok()   { printf '  \033[32mOK\033[0m    %s\n' "$1"; }
warn() { printf '  \033[33mWARN\033[0m  %s\n        -> %s\n' "$1" "$2"; }
fail() { printf '  \033[31mFAIL\033[0m  %s\n        -> %s\n' "$1" "$2"; fails=$((fails + 1)); }

echo "LiteStream environment check"

# --- system -----------------------------------------------------------------
os=$(uname -s); machine=$(uname -m)
if [ "$os" = "Darwin" ]; then ok "macOS ($machine)"; else warn "Not macOS ($os)" "The app and .dmg are built for macOS."; fi

# --- Java --------------------------------------------------------------------
. "$(dirname "$0")/env.sh"
jn=""
if use_java; then
  major=$(java_major "$JAVA_HOME/bin/java")
  ok "Java $major at $JAVA_HOME"
  jarch=$("$JAVA_HOME/bin/java" -XshowSettings:properties -version 2>&1 | sed -n -E 's/^ *os\.arch = //p' | head -1)
  # normalise names: aarch64 == arm64, amd64 == x86_64
  case "$jarch" in aarch64|arm64) jn=arm64;; x86_64|amd64) jn=x86_64;; *) jn="$jarch";; esac
  case "$machine" in aarch64|arm64) mn=arm64;; x86_64|amd64) mn=x86_64;; *) mn="$machine";; esac
  if [ "$os" = "Darwin" ] && [ "$jn" != "$mn" ]; then
    fail "This Java is $jn but the Mac is $mn (runs under Rosetta); VLC's libraries cannot be loaded from it." "Install a native JDK: brew install --cask temurin@21"
  else ok "Java architecture matches the Mac ($jn)"; fi
else
  fail "No Java 17+ found in any of the usual places (java_home, Homebrew, /Library/Java, SDKMAN)" "Install one: brew install --cask temurin@21   -- then open a NEW Terminal window. To see what is installed: /usr/libexec/java_home -V ; ls /Library/Java/JavaVirtualMachines ; brew list | grep -i -E 'jdk|temurin'"
fi

# --- VLC (video playback) ----------------------------------------------------
vlc="/Applications/VLC.app"
if [ "$os" = "Darwin" ]; then
  if [ -d "$vlc" ]; then
    vv=$(defaults read "$vlc/Contents/Info" CFBundleShortVersionString 2>/dev/null)
    case "$vv" in
      3.*) ok "VLC $vv" ;;
      "")  warn "VLC found but its version could not be read" "Reinstall: brew reinstall --cask vlc" ;;
      *)   fail "VLC $vv is not supported (the player library needs VLC 3.x)" "Install VLC 3: brew install --cask vlc" ;;
    esac
    archs=$(lipo -archs "$vlc/Contents/MacOS/VLC" 2>/dev/null)
    if [ -n "$archs" ] && [ -n "$jn" ]; then
      case " $archs " in *" $jn "*) ok "VLC contains $jn code ($archs)";; *) fail "VLC has only: $archs, Java is $jn" "Install the VLC build for your Mac (brew reinstall --cask vlc)";; esac
    fi
  else
    fail "VLC is not installed in /Applications" "brew install --cask vlc"
  fi
fi

# --- Gradle wrapper / network ------------------------------------------------
here=$(cd "$(dirname "$0")/.." && pwd)
if [ -x "$here/gradlew" ]; then ok "gradlew is executable"; else fail "gradlew is not executable" "chmod +x $here/gradlew"; fi
for u in https://repo1.maven.org/maven2/ https://services.gradle.org/ https://plugins.gradle.org/m2/ https://dl.google.com/dl/android/maven2/androidx/annotation/annotation/maven-metadata.xml; do
  code=$(curl -s -o /dev/null -m 10 -w '%{http_code}' -I "$u" 2>/dev/null)
  case "$code" in 2*|3*) ok "reachable: $u";; *) fail "cannot reach $u (HTTP ${code:-none})" "Check your network, VPN or proxy; Gradle downloads its libraries from there.";; esac
done

# --- disk --------------------------------------------------------------------
free_kb=$(df -k "$HOME" | awk 'NR==2 {print $4}')
if [ -n "$free_kb" ] && [ "$free_kb" -lt 3000000 ] 2>/dev/null; then warn "Less than 3 GB free" "Gradle needs about 2 GB of cache."; else ok "enough free disk space"; fi

echo
if [ "$fails" -eq 0 ]; then echo "Ready. Next: ./tools/check.sh"; else echo "$fails problem(s) to fix first."; fi
exit $([ "$fails" -eq 0 ] && echo 0 || echo 1)
