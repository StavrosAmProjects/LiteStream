# LiteStream development updates

`main` follows IPVIO upstream source. `Litestream-Development` is the active LiteStream TV/Future work branch; `LitestreamTV_Stable` is the stable LiteStream TV branch. They are initially aligned to the same commit, without a merge commit. Future work stays on Development; update Stable only to a validated snapshot when requested. The previous stable snapshot is preserved by the annotated rollback tag `LitestreamTV_Stable_Before_Development_Sync_2026-12-29`. `LiteStream_Mac` is a separate macOS product branch. The development build uses package ID `com.litestream.tv`, version `0.2.0` (code 2). Debug builds use `com.litestream.tv.test` and install alongside production.

## Existing installations

Android upgrades an installed app in place only when the new APK has the **same package ID**, a **higher version code**, and a compatible **signing certificate**. The update verifier enforces these checks before opening the installer. Such an update preserves the app's playlists and settings. A debug install cannot be upgraded by the production APK; IPVIO (`com.ipvio.stream`) is also a separate app. Use the app's backup/restore flow to transfer data between different package IDs. The About screen shows the installed package ID and any detected LiteStream/IPVIO edition.

Before claiming compatibility, inspect the actual TV package IDs and signing certificates. The signing key used for the previous production build must be used for all subsequent production APKs. A missing or different key requires backup/restore into a separate install; Android does not permit a silent signer bypass. Never uninstall an existing app before its playlists have been backed up and checked.

The app checks the repository-hosted manifest at `update/android-tv/update.json` by default and offers only the adjacent `update/android-tv/Litestream.Future.apk`; it never selects an upstream IPVIO APK. No release should be published until Android build, JVM tests, and three-subscription TV checks pass. An update appears only when a compatible, higher-code, signed APK is published. Android still requires the user's installation confirmation.

## Private VPN build

The eight WireGuard profiles staged with `tools/prepare-private-vpn.sh` are ignored by Git but embedded in a local APK. They contain extractable private keys. Do not publish that APK. Remove `app/src/main/assets/private_vpn/` and run a clean build for a distributable release. A profile already imported on a TV remains in its encrypted local settings after a compatible update.

## Release workflow

The workflow is manual and guards against publishing from the upstream-aligned `main`. Run it only from `Litestream-Development` after validation, with signing secrets for the **same** release key. It builds a signed release APK, verifies its certificate, writes `update/android-tv/Litestream.Future.apk`, calculates its SHA-256, and commits the matching `update/android-tv/update.json` to `Litestream-Development`.

Before running it:

1. Raise both `versionCode` and `versionName` in `app/build.gradle.kts`.
2. Confirm `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, and `ANDROID_KEY_PASSWORD` use the established production signing key.
3. Run `./gradlew test` and a release build, then validate the build on the required TV subscriptions.
4. Confirm no `app/src/main/assets/private_vpn/` directory, WireGuard profile, key store, or debug APK is staged.

After the workflow commits the files, review that the manifest's `versionCode`, `versionName`, `apk`, and SHA-256 describe the adjacent APK. Do not edit the manifest independently. The starter manifest deliberately has no SHA-256 and points to no committed APK; because its version is not newer than the app, it cannot offer an update. The normal fork remains under GPL-3.0 with upstream notices preserved.
