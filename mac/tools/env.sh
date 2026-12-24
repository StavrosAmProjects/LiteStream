# Shared by doctor.sh and check.sh: finds a Java 17+ JDK even when `java` on the PATH is macOS's empty stub.
# Sets JAVA_HOME (and puts it first on PATH) when one is found.

java_major() {   # $1 = path to a java binary; prints its major version, or nothing if it does not run
  local out v
  out=$("$1" -version 2>&1 | head -1) || true
  case "$out" in *version\ \"*) ;; *) return 0;; esac
  v=$(printf '%s' "$out" | sed -E 's/.*version "([^"]+)".*/\1/')
  case "$v" in 1.*) printf '%s\n' "${v#1.}" | cut -d. -f1;; *) printf '%s\n' "$v" | cut -d. -f1;; esac
}

find_java_home() {
  local candidates="" d h p
  [ -n "${JAVA_HOME:-}" ] && candidates="$JAVA_HOME"
  if [ -x /usr/libexec/java_home ]; then
    h=$(/usr/libexec/java_home -v 17+ 2>/dev/null) && [ -n "$h" ] && candidates="$candidates
$h"
  fi
  for d in /opt/homebrew/opt/openjdk*/libexec/openjdk.jdk/Contents/Home /opt/homebrew/opt/openjdk* \
           /usr/local/opt/openjdk*/libexec/openjdk.jdk/Contents/Home /usr/local/opt/openjdk* \
           /Library/Java/JavaVirtualMachines/*/Contents/Home "$HOME"/Library/Java/JavaVirtualMachines/*/Contents/Home \
           "$HOME"/.sdkman/candidates/java/current "$HOME"/.sdkman/candidates/java/* "$HOME"/.jenv/versions/* \
           /usr/lib/jvm/*; do
    [ -x "$d/bin/java" ] && candidates="$candidates
$d"
  done
  p=$(command -v java 2>/dev/null)
  if [ -n "$p" ]; then
    p=$(readlink "$p" 2>/dev/null || printf '%s' "$p")
    candidates="$candidates
$(cd "$(dirname "$p")/.." 2>/dev/null && pwd)"
  fi
  printf '%s\n' "$candidates" | while IFS= read -r c; do
    [ -z "$c" ] && continue
    m=$(java_major "$c/bin/java")
    if [ -n "$m" ] && [ "$m" -ge 17 ] 2>/dev/null; then printf '%s\n' "$c"; break; fi
  done
}

use_java() {   # exports JAVA_HOME / PATH; returns 1 if no JDK 17+ exists
  local h; h=$(find_java_home | head -1)
  [ -z "$h" ] && return 1
  export JAVA_HOME="$h"
  export PATH="$JAVA_HOME/bin:$PATH"
  return 0
}
