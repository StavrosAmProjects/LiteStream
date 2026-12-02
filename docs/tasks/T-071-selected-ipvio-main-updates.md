# T-071 – Adapt selected IPVIO main updates

**Status:** implementation complete in the working tree; build, unit tests, and device checks pending. Maintainer selected the ten accepted groups through the local decision deck on 2 Dec 2026.

## Goal

Adapt selected improvements from official IPVIO `main` (`2c6bd1c`, v1.5.4) onto `codex/litestream-update-2026-11`, based on the locked LiteStream fork (`38d0731`). Preserve LiteStream's TV-first navigation and all previously approved T-068–T-070 work. Keep the maintainer's seven rejected groups out.

## Selected groups

1. Smoother Live TV category browsing and playlist switching.
2. Defer background work while the remote is active.
3. Reuse a stored XMLTV guide and refresh it when stale or requested.
4. Quietly retry short Live TV interruptions.
5. Improve channel keys and configurable Live TV player buttons.
6. Give each playlist its own refresh schedule and existing edit/update controls.
7. Extend phone playlist editing to Stalker while retaining the current local pairing flow.
8. Deduplicate equivalent VOD entries and retain useful filters.
9. Show clear refresh progress and memory details.
10. Add optional WireGuard VPN and custom DNS.

## Existing LiteStream behavior to preserve

- Channel/Program Up/Down already zap during Live TV playback.
- Settings and Live TV already expose playlist update/edit actions; phone editing already supports Xtream/M3U.
- T-068 playlist completeness, backup failover, TLS consent, private categories, stream details, and selection export/import.
- T-069 automatic genres opt-in and T-070 favourite-first staged startup.
- Existing EPG, player, refresh, provider selection, and local phone-session infrastructure.

## Explicitly excluded by the maintainer

Sports Hub expansion, full-width Home previews/live stills, downloads/storage choice, Trakt sync, profile PIN, weak-device/focus redesign, sound levelling, and tunneled playback.

## Plan and affected areas

- Compare the selected behavior with the current LiteStream code and reuse existing state/network/player paths.
- Add pure logic and JVM tests for new cache decisions, per-playlist refresh rules, DNS parsing, player-button preferences, and any deduplication rules.
- Extend `Epg.kt` with a bounded app-cache file for parsed guide data; treat it as disposable cache, never as provider/user data.
- Adapt existing category/channel/player event handling and playlist switching; do not replace navigation or Media3.
- Add per-playlist scheduling metadata without changing existing playlist credentials or catalogue caches. Unconfigured playlists continue following the current general refresh behavior.
- Extend existing phone-edit route and validation for Stalker fields; use only the existing temporary setup listener and TV confirmation. No permanent web server or credential logging.
- Add optional VPN/DNS settings. VPN remains off until the user grants Android's VPN consent and starts it. Store the WireGuard configuration only through the existing encrypted `Secrets` mechanism; refuse storage if encryption is unavailable. DNS resolution falls back to system DNS if the configured resolver fails. The selected DNS resolver does not replace Media3's stream DNS unless the VPN itself routes the stream.
- Show a per-playlist refresh phase and transfer progress; distinguish estimated playlist memory from current Java heap use.
- Add user-facing strings, `CHANGELOG.md`, `docs/FEATURES.md`, `docs/SECURITY.md`, `docs/TESTING.md`, and this task's validation record.

## Risks and rollback

- Per-playlist refresh preferences must preserve the current general schedule for all existing playlists unless a user chooses an override.
- Guide cache corruption, expiry, changed URLs, changed channel IDs, oversized cache files, and explicit reload must safely fall back to the existing XMLTV network load. Cache reads bound file size and collection counts.
- Retry changes must not restart VOD or catch-up playback as if it were live, and must remain bounded/visible on persistent failures.
- VPN introduces the WireGuard tunnel dependency and Android's system VPN permission flow. It must remain opt-in; no kill switch or automatic boot connection is included.
- DNS over HTTPS uses the app's normal network stack to avoid resolver recursion. Plain DNS and DoH failures fall back to Android system DNS.
- Rollback is by reverting this task's commit; the locked tag and branch remain unchanged.

## Validation and acceptance

- `git diff --check` passes; new pure logic tests are added but are not run in this environment.
- No Gradle build or device check is claimed here; repository guidance says this environment cannot run Gradle.
- Manual Android TV checks cover category response, channel zapping, retries, guide cache/refresh, per-playlist schedules, phone Stalker edits, refresh diagnostics, VPN consent/connect/disconnect, DNS test/fallback, and confirmation that excluded features remain absent.
- The WireGuard library's own manifest supplies its `GoBackend.VpnService` component; the upstream `main` implementation uses the same direct dependency. See the [official WireGuard tunnel manifest](https://github.com/WireGuard/wireguard-android/blob/master/tunnel/src/main/AndroidManifest.xml).
- Do not push until source checks and task documentation are complete. Preserve the existing uncommitted `HomeLayout.kt` edit and untracked `AGENTS.md`.
