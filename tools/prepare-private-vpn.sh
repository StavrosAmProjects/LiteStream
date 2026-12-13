#!/usr/bin/env bash
set -euo pipefail

source_dir=${1:?Usage: prepare-private-vpn.sh /path/to/WireGuard/configs}
project_dir=$(cd "$(dirname "$0")/.." && pwd)
destination="$project_dir/app/src/main/assets/private_vpn"
names=(al-tia bg-sof cy-nic gr-ath hr-zag il-tlv rs-beg tr-ist)

for name in "${names[@]}"; do
  file="$source_dir/$name.conf"
  test -f "$file" || { printf 'Missing %s.conf\n' "$name" >&2; exit 1; }
  test "$(wc -c < "$file")" -le 16384 || { printf 'Profile too large: %s.conf\n' "$name" >&2; exit 1; }
  grep -q '^\[Interface\]' "$file" && grep -q '^\[Peer\]' "$file" || {
    printf 'Not a WireGuard profile: %s.conf\n' "$name" >&2; exit 1;
  }
done

mkdir -p "$destination"
chmod 700 "$destination"
for name in "${names[@]}"; do
  cp "$source_dir/$name.conf" "$destination/$name.conf"
  chmod 600 "$destination/$name.conf"
done
printf 'Staged %s private WireGuard profiles in ignored Android assets.\n' "${#names[@]}"
