# Private WireGuard build

Run `bash tools/prepare-private-vpn.sh "/path/to/VPN"` before a private Android build. The script requires the eight named `.conf` profiles and stages them under `app/src/main/assets/private_vpn/`, which Git ignores. The app lists their country names in Settings > VPN. Choosing a country stores that configuration encrypted on the device; it does not connect. Android VPN consent and an explicit Connect action are still required.

The APK contains the profile private keys in extractable assets. Distribute this APK only to devices you control. Do not publish it as a GitHub Release. To build a distributable APK without private profiles, remove `app/src/main/assets/private_vpn/` and run a clean build. The on-device file picker remains available in either build.

Validation pending: Android compilation, eight-profile country selection, switching while connected, fresh-install VPN consent, reconnect after app restart, and a clean public build with no bundled profiles. Never include a profile or its key in logs, test output, or Graphify input.
