#!/bin/bash
set -euo pipefail

project_root="$(cd "$(dirname "$0")/.." && pwd)"
release_app="$project_root/release/LiteStream.app"
installed_app="/Applications/LiteStream.app"
built_app="$project_root/mac/build/compose/binaries/main/app/LiteStream.app"

test -d "$release_app" || {
    echo "Release app missing. Run ./tools/build-release.sh first." >&2
    exit 1
}

/usr/bin/codesign --verify --deep --strict "$release_app"
sudo /bin/rm -rf "$installed_app"
sudo /usr/bin/ditto "$release_app" "$installed_app"
sudo /usr/bin/xattr -dr com.apple.quarantine "$installed_app" 2>/dev/null || true
/usr/bin/codesign --verify --deep --strict "$installed_app"

# The installed copy is canonical. Generated copies are reproducible and only
# create confusing duplicate Spotlight results, so remove them after install.
/bin/rm -rf "$release_app" "$built_app"
/usr/bin/touch "$project_root/.metadata_never_index"
/usr/bin/open "$installed_app"

echo "Installed: $installed_app"
echo "Portable ZIP kept at: $project_root/release/LiteStream-macOS-Apple-Silicon.zip"
