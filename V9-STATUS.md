# LiteStream macOS v9 candidate — 2026-12-26

Repository: https://github.com/StavrosAmProjects/LiteStream
Branch: LiteStream_Mac only
Baseline: 24b1cc2c79ad813608dc0dd34455716b7ad632e9 (v8)

## Scope and evidence
- The original shared upstream-derived code already provides live retry backoff, silent initial retries, and channel/episode switching. The macOS facade was not using all of those semantics correctly.
- VLC time advancement now clears stuck buffering; generation guards ignore queued callbacks after stream changes. Live reconnect opens once rather than twice; delayed error and end retries are scoped to the current request and lifecycle.
- VLC error probes are deduplicated and generation-checked; HTTP connections are disconnected even on errors. Frame publication is bounded to one queued update, rendering reads state in the draw phase; delayed Handler callbacks are removed after execution or cancellation. These are source-level performance improvements, not measured CPU/RAM gains.
- Desktop controls: Space plays/pauses, M toggles controls, PageUp/PageDown change live channels, double-click/F11/Control+Command+F toggle fullscreen, Escape exits fullscreen before leaving playback. Mouse movement reveals controls and resets the inactivity timer. Persistent clock and automatic channel/episode/technical banners are suppressed in fullscreen; errors, subtitles and deliberate interaction remain visible.
- Removed upstream donation UI and common product branding. Package names, preferences, backup/sync identifiers and explicit legal attribution stay intact. Added GPL-3.0 text and attribution notice. Consult upstream's THIRD_PARTY_NOTICES.md for additional dependency attribution.
- Original project: https://github.com/Emrodev/IPVIO-Stream. Public repository, FAQ and changelog examined. The upstream 1.5.8 changelog describes bounded live 401/403 retries (3/5/8/12 seconds); v9 implements that behavior with an independent capped counter and unit test. Latest actual upstream source files could not be fetched in this environment. No blind merge of Android code.

## Verification
- Normal mac/tools/check.sh test: blocked by sandbox global Gradle lock access and, with isolated cache, socket permission (both exit 1).
- Fallback: compiled the full Kotlin and Java project from source with cached Kotlin 2.2.20, Compose compiler and v8 dependency jars (without the v8 application jar). Ran 536 JVM tests: 526 passed; 10 failed (PhoneImportTest/PhoneTransferTest). The exact same 10 failures reproduced against v8 in the same environment. No claim that network tests pass on a normal Mac.
- Candidate bundle: full newly compiled application jar and own resources, installed v8 dependency/runtime/launcher copied to a separate bundle, GPL/notice included, version set to 1.0.9, ad-hoc re-signed. codesign --verify --deep --strict passed; both required runtime management classes verified; ZIP integrity passed.
- 518 tests outside the two socket-dependent test classes passed when executed against the actual candidate bundle jars.
- SHA-256 of release/LiteStream-v9-candidate.zip: 67492709ac1554e08ccf4992b9a96afdf59a8ba5e0d5a65fbcfa60aada9397bd.
- Actual VLC playback, long-running resource measurements, mouse/keyboard behavior on a real window and fresh clean Gradle-native package remain to be verified. Do not install as a replacement until tested.

## Build and validation on an unrestricted Mac
```bash
cd "$HOME/Documents/ChatGPT/LITESTREAM/macOS/v9-work"
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
./mac/tools/check.sh test
./tools/build-release.sh
```
The official release script uses Gradle to create a fresh distributable. The candidate currently present is the offline fallback package, not the result of that script.

Existing installed /Applications/LiteStream.app and all v8 archives remain unchanged. Actual saved data not touched. GitHub DNS access blocked; verify remote branch before pushing non-force.
