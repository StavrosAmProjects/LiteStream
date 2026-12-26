# LiteStream TV features

This is the current product summary for the LiteStream TV fork. The code is derived from [IPVIO Stream](https://github.com/Emrodev/IPVIO-Stream); see the repository README for authorship and upstream credit. Source references use `app/src/main/java/com/ipvio/stream/`.

Reviewed against the feature branch on 2 December 2026. A listed feature means it exists in source; it does not imply every provider or device combination has been tested.

## TV experience

- Home, Live TV, Movies, Series, and Settings work with a TV remote.
- Home rows can be arranged and hidden. Favourite Categories gives direct access to the user's saved Live TV categories.
- Live TV supports country-first browsing, provider categories, favourites, custom channel lists, a compact list view, and cards.
- Channel order and category/country order can be changed; live playback supports remote channel surfing.
- TV guide, catch-up, reminders, recording, timeshift, and multiple-view playback remain available where the provider/device supports them.

## Providers and playlists

- Xtream, M3U URL/file, and Stalker/Ministra providers.
- Phone-assisted local setup, TXT/provider URL import, and manual setup.
- Several playlists can be shown together, switched individually, or viewed as a merged/all list.
- Country/category selection is saved per provider. Excluded categories can be restored later; provider data is retained for supported import paths.
- Per-playlist country/category selections can be exported to or imported from JSON without exporting provider URLs or credentials.
- Large playlists use resumable downloads, local compressed storage, and language selection when needed.
- Unsized downloads receive an end-of-file check; Xtream `get.php` lists also receive a best-effort category completeness check when the API is available.
- Each playlist can follow the general refresh schedule or use its own schedule; background playlist refresh waits until playback is idle.
- Stalker portals can be edited over a temporary local phone setup session; TV confirmation is required before replacing a saved provider.

## Movies and series

- Search, provider categories, favourites, history, custom lists, and resume playback.
- Provider categories can be marked private so their titles remain accessible inside that category but stay out of ordinary home/search/history rows.
- Grid or cinema-view browsing with filters and title details.
- Optional title-page stream probing shows detected resolution, HDR, and available audio/subtitle tracks.
- TMDB/OMDb metadata requires user-supplied keys. Automatic genre scans are off by default; provider categories remain available.
- HLS, DASH, and common direct stream playback use the existing Media3 player, with audio/subtitle selection, bounded Live TV reconnect handling, quality variants, and optional live timeshift.
- Live TV player controls can be hidden per profile. Channel list, guide, and playback settings remain available.
- An optional WireGuard tunnel and custom DNS resolver are available in Settings. VPN requires Android consent; custom DNS applies to app OkHttp requests, while Media3 streams use system DNS unless routed through VPN.
- Parsed XMLTV guide data is cached in app cache storage for faster startup; Android may remove it, in which case the guide loads from the provider again.

## Sports and app setup

- Sports hub with fixtures matched against the user's channel list and EPG.
- Sport24.gr daily sports TV schedule with available channel matching and manual correction.
- Optional Google Drive sync and local backup/restore.
- App chrome is English. Provider names and programme information remain in their original form.

## Distribution status

The source is maintained on the `Litestream-Development` branch. The repository update feed is configured, but no public signed APK has been published yet. Build, signing and data-transfer notes are in [RELEASE.md](RELEASE.md).
