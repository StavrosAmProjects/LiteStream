# LiteStream differences and upstream sync

Updated: 2026-12-13. This is a source-state record, not an APK release or a claim of device validation.

## Branch roles and versions

| Ref | Role | Recorded commit / version |
| --- | --- | --- |
| `main` | Upstream-aligned IPVIO baseline | `87b30707` (upstream 1.5.7 merge) |
| `LitestreamTV` | Personal TV product branch; keep its Graphify maps | Published separately; verify its remote head before a merge |
| `Litestream-Development` | LiteStream development branch | `7f6bd35f` at this document's creation; Android `0.2.0`, code `2` |
| `codex/litestream-tv-fork`, `Litestream.Future` | Earlier branch names | Historical inputs; do not treat them as current release targets |

The merge base between local `upstream/main` and `Litestream-Development` is `e55395a7`. The local upstream tracking ref and fork `main` were last recorded at `87b30707`; refresh refs before claiming current upstream parity. Development includes upstream history by a merge but is not a mirror of upstream's current tree.

## Intentional differences

| Area | LiteStream direction | Related commits / status |
| --- | --- | --- |
| Live TV | Ranked subscriptions; rank 1 first, on-demand switching, optional merged views, country navigation and custom category order | Existing fork work and `58454a18`; the exact lightweight background favourites/categories flow is still pending |
| Channel variants | Separate entries by default; optional grouping within one subscription, source menu, saved per-entry ungroup correction | `7f6bd35f` |
| Startup | No automatic playback in the requested design; last channel selection and category fallback need final wiring | Existing start-channel option `fcad54f1` requires reconciliation with this newer decision |
| Interface | LiteStream branding, Minimal/Modern dark presets, selective readability fixes | Existing fork work and `c6c2464c` |
| VPN | Eight private WireGuard country profiles, manual Connect | `8b5410d4`; profiles ignored by Git and bundled only into a private APK |
| Xtream accounts | Editable credentials with stable movie/live IDs, expiry and reminders | `9bf2f9bb`, `f5e20ad3`; test on actual installs before update |
| Updates | Fork-specific APK selection and version code increase | `7cf52364`; package/signing compatibility must be verified before an in-place install |
| Diagnostics | Session log and load counts in Settings | `7f6bd35f`; full upstream exclusion-reason breakdown remains to be ported |

## Upstream features deliberately excluded or deferred

MDBList ratings and curated categories, guide video preview, player aspect/end-page changes, colour-key actions, automatic Drive backup, and recording uploads are outside the current LiteStream scope. Sports Hub, Home previews, and downloads remain on the fork's existing path. Trakt account sync, expanded PIN behavior, sound levelling, and tunneled playback have no new decision. Existing list import and parental-control functions are not removed.

## Sync procedure

1. Fetch both fork and upstream, inspect their heads, and review upstream changes since the recorded baseline. Keep fork `main` aligned with IPVIO separately from LiteStream work.
2. Selectively adapt relevant upstream fixes onto `Litestream-Development`; review playlist identity, memory use, UI focus, package ID and signing before accepting a change.
3. Update this file's ref table, commit hash, Android version, deviations and validation evidence with each sync. Regenerate `graphify-out/` after source changes.
4. Build and test the APK, then verify the installed package and signer on each device before installation. Android preserves app data only for a compatible in-place update with the same package and signing certificate and a higher version code.

Current validation: source diff checked; Android build and unit tests unavailable in this sandbox because the Gradle distribution is uncached and outbound download is blocked. No TV/tablet update has been performed. The private VPN profiles and signing key must never be committed or published in a public release.
