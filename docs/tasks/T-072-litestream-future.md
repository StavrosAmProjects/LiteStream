# T-072 – Litestream.Future identity and Graphify maps

**Status:** implementation committed to `Litestream.Future`; build and tablet verification pending.

## Goal

Keep the November locked branch recoverable while making the selected Future branch easy to distinguish and navigate with Graphify.

## Changes

- Add a local code-only Graphify map and report to both `codex/litestream-tv-fork` and `Litestream.Future`.
- Document the lightweight Graphify query/refresh workflow; ignore Graphify caches and generated HTML.
- Rename the update branch to `Litestream.Future` without changing the app ID, numeric `versionCode`, or numeric `versionName`.
- Show `Litestream.Future` in the Android launcher label, About/version details, debug/release APK filenames, and signed release asset/update metadata.
- Keep the existing opt-in WireGuard implementation only; do not add VPN protocol libraries or Surfshark-specific files.

## Affected files

- `app/build.gradle.kts`, `app/src/main/java/com/ipvio/stream/BuildIdentityLogic.kt`, `SettingsHub.kt`, and `app/src/test/java/com/ipvio/stream/BuildIdentityLogicTest.kt`
- `README.md`, `CHANGELOG.md`, `docs/RELEASE.md`, `docs/GRAPHIFY.md`, `.gitignore`, `.github/workflows/release.yml`
- `graphify-out/graph.json`, `graphify-out/GRAPH_REPORT.md`
- `docs/tasks/WORK_STATE.md`

## Validation

- Graphify code-only extraction and local `query` succeeded for both source snapshots. The locked map has 4,502 nodes; Future has 4,843 nodes. Graphify reported existing parser errors in ten Kotlin files, partial extraction in those files, and omitted unsupported/data/sensitive files; inspect source before relying on an edge.
- `git diff --check` passes and the release workflow YAML parses. Unit tests/build were not run: this environment has no configured Android SDK/Gradle access under repository guidance.
- Tablet installation and UI confirmation remain pending. Build `assembleDebug` in Android Studio; expected artifact: `app/build/outputs/apk/debug/Litestream.Future-debug.apk`. Confirm the launcher label and Settings > About version read `Litestream.Future · 0.1.0`.
- Future release workflow triggers are unchanged; only the APK artifact name and verification path changed.

## Risks

- Renaming the remote branch removes its old branch name after the replacement is pushed; the locked tag/branch remain a separate rollback point.
- The APK output filename uses AGP's `VariantOutput.outputFileName` API; it requires validation in the maintainer's Gradle environment.
- The checked-in Graphify report is a navigation aid, not a complete architecture proof or test result.
