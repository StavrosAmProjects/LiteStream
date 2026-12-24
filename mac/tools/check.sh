#!/bin/bash
# Builds the Mac app and collects every compiler error in one file you can send back.
#   ./tools/check.sh                 compile (fast, no packaging)
#   ./tools/check.sh test            compile and run all tests
#   ./tools/check.sh --summarize F   only summarise an existing log F
cd "$(dirname "$0")/.." || exit 1
. tools/env.sh
if ! use_java; then echo "No Java 17+ found. Run ./tools/doctor.sh for details."; exit 1; fi
echo "Using Java at $JAVA_HOME"

summarize() {
  log="$1"; out="build-errors-summary.txt"
  # Kotlin errors look like:  e: file:///path/File.kt:12:34 message      Java:  /path/File.java:5: error: message
  grep -E '^e: |: error: ' "$log" | sed -E 's#^e: file://##; s#^e: ##' > .errors.tmp
  total=$(wc -l < .errors.tmp | tr -d ' ')
  {
    if [ "$total" -eq 0 ] && grep -qE 'BUILD FAILED|FAILURE:|Exception in thread' "$log"; then
      echo "LiteStream Mac build failed before compiler diagnostics were available."
    else
      echo "LiteStream Mac build: $total compiler error(s)"
    fi
    echo
    if [ "$total" -gt 0 ]; then
      echo "--- errors per file ---"
      sed -E 's#^(.*/)?([^/:]+\.(kt|java)):.*#\2#' .errors.tmp | sort | uniq -c | sort -rn | head -30
      echo; echo "--- all errors (first 400) ---"
      head -400 .errors.tmp | sed -E 's#^(.*/)?([^/]+\.(kt|java)):#\2:#' | cut -c1-240
      echo; echo "--- most common messages ---"
      sed -E 's#^[^ ]+ ##' .errors.tmp | sed -E "s/'[^']*'/'X'/g" | cut -c1-120 | sort | uniq -c | sort -rn | head -15
    fi
    grep -E 'FAILED|What went wrong|Could not resolve|Execution failed' -A2 "$log" | head -30
  } > "$out"
  rm -f .errors.tmp
  cat "$out"
  echo; echo "Send me: $out  and  build-errors.txt"
}

if [ "$1" = "--summarize" ]; then summarize "$2"; exit 0; fi

task="compileKotlin compileJava"
[ "$1" = "test" ] && task="test"
echo "Running: ./gradlew $task (first run downloads libraries, several minutes)"
./gradlew --console=plain --continue $task 2>&1 | tee build-errors.txt
status=${PIPESTATUS[0]}
echo
if [ "$status" -eq 0 ]; then echo "BUILD OK"; else summarize build-errors.txt; fi
exit "$status"
