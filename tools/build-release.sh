#!/bin/bash
set -euo pipefail
project_root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$project_root/mac"
. tools/env.sh
use_java || { echo "No Java 17+ found. Run ./mac/tools/doctor.sh for details." >&2; exit 1; }

./gradlew --console=plain clean
./tools/check.sh test
./gradlew --console=plain createDistributable --rerun-tasks

built_app="$project_root/mac/build/compose/binaries/main/app/LiteStream.app"
test -d "$built_app"
/usr/bin/codesign --verify --deep --strict "$built_app"

# Packaging can compile successfully while omitting JDK modules needed only at
# runtime. Refuse to publish an app that cannot load the management APIs used by
# playback diagnostics.
module_image="$(find "$built_app/Contents" -type f -path "*/lib/modules" -print -quit)"
test -n "$module_image"
jimage_tool="$JAVA_HOME/bin/jimage"
test -x "$jimage_tool"
"$jimage_tool" list "$module_image" | /usr/bin/grep -q 'java/lang/management/ManagementFactory.class'
"$jimage_tool" list "$module_image" | /usr/bin/grep -q 'com/sun/management/OperatingSystemMXBean.class'
echo "Verified packaged runtime: java.management + jdk.management"

release_dir="$project_root/release"
mkdir -p "$release_dir"
/bin/rm -rf "$release_dir/LiteStream.app"
/usr/bin/ditto "$built_app" "$release_dir/LiteStream.app"
/usr/bin/ditto -c -k --sequesterRsrc --keepParent "$release_dir/LiteStream.app" "$release_dir/LiteStream-macOS-Apple-Silicon.zip"
/usr/bin/unzip -tq "$release_dir/LiteStream-macOS-Apple-Silicon.zip"

echo "Release ready at: $release_dir/LiteStream.app"
echo "Portable ZIP: $release_dir/LiteStream-macOS-Apple-Silicon.zip"
