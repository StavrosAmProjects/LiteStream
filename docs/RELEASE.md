# LiteStream development updates

`main` follows IPVIO upstream source. `LitestreamTV` is the TV product branch; `Litestream-Development` contains current experimental work. The development build uses package ID `com.litestream.tv`, version `0.2.0` (code 2). Debug builds use `com.litestream.tv.test` and install alongside production.

## Existing installations

Android upgrades an installed app in place only when the new APK has the **same package ID**, a **higher version code**, and a compatible **signing certificate**. The update verifier enforces these checks before opening the installer. Such an update preserves the app's playlists and settings. A debug install cannot be upgraded by the production APK; IPVIO (`com.ipvio.stream`) is also a separate app. Use the app's backup/restore flow to transfer data between different package IDs. The About screen shows the installed package ID and any detected LiteStream/IPVIO edition.

Before claiming compatibility, inspect the actual TV package IDs and signing certificates. The signing key used for the previous production build must be used for all subsequent production APKs. A missing or different key requires backup/restore into a separate install; Android does not permit a silent signer bypass. Never uninstall an existing app before its playlists have been backed up and checked.

The app checks this fork's GitHub Releases feed by default and offers only `Litestream.Future.apk`; it never selects an upstream IPVIO APK. No release should be published until Android build, JVM tests, and three-subscription TV checks pass. An update appears only when a compatible, higher-code, signed APK is published. Android still requires the user's installation confirmation.

## Private VPN build

The eight WireGuard profiles staged with `tools/prepare-private-vpn.sh` are ignored by Git but embedded in a local APK. They contain extractable private keys. Do not publish that APK. Remove `app/src/main/assets/private_vpn/` and run a clean build for a distributable release. A profile already imported on a TV remains in its encrypted local settings after a compatible update.

## Release workflow

The workflow is manual and guards against publishing from the upstream-aligned `main`. Run it only from `Litestream-Development` after validation, with signing secrets for the **same** release key. It generates `Litestream.Future.apk` and `update.json` and refuses to overwrite an existing version tag. The normal fork remains under GPL-3.0 with upstream notices preserved.
