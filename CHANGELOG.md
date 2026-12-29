# Changelog

## Unreleased
- Group large country category sets under country flags across providers using country names and common country codes; keep original category names and order inside the group. Long-press a category to favourite it for quick access.
- Add an optional fixed start channel through the Live TV channel menu.
- Identify the Future build as **Litestream.Future** in the launcher, version details, debug/release APK filenames, and signed release asset; keep Android version numbers numeric for update checks.
- Add code-only Graphify maps and refresh/query instructions on both the locked baseline and Future branch.
- Keep playlist switching on the saved local catalogue and delay TV category updates until focus rests briefly; move background work to a lower-priority dispatcher and wait for remote activity to stop before starting optional work.
- Reuse a local XMLTV guide cache, refresh it when stale or requested, and keep the previous guide if refresh fails.
- Retry brief Live TV interruptions without changing VOD/catch-up retry behavior; let users hide unused player controls.
- Add per-playlist refresh schedules, visible refresh phase/byte progress, playlist and Java heap memory estimates, and Stalker portal editing through the existing temporary phone setup session.
- Add optional WireGuard VPN and custom DNS settings; VPN configuration is encrypted locally and requires the Android consent prompt. DNS applies to app OkHttp requests, not Media3 stream resolution.
- Deduplicate equivalent movie entries using provider/TMDB identity and preserve compatibility with older playlist caches.
- Keep the selected update scope surgical: no Sports Hub expansion, full-width previews, downloads manager, Trakt sync, profile PIN, weak-device redesign, sound levelling, or tunneled playback.
- Prepare Home in stages: show Live TV and saved category shortcuts first, then build full provider-category and movie/series indexes in the background.
- Make Live TV smart-genre playlists opt-in through the existing Automatic genres setting; default startup skips the smart-genre scan while provider categories stay available.
- Adapt approved IPVIO updates surgically: guard against incomplete unsized playlists, retry backup servers on 401/403/404, require consent before HTTPS certificate-mismatch fallback to HTTP, and improve `/live/` stream classification. Add private provider categories, optional Media3 stream details, and credential-free per-playlist country/category selection export/import.
- Change upstream sync to follow IPVIO's official `main` branch and open a daily/manual review PR into `codex/litestream-tv-fork`; keep LiteStream `main` release-only.
- Document the official IPVIO stable-release check from 2026-11-19: latest listed release is 1.4.3 at the existing upstream baseline `e55395a`; live comparison with upstream `main` was unavailable, so unreleased changes are unverified.
- Refresh the README and feature/architecture/security summaries to describe LiteStream TV accurately, credit `@StavrosAmProjects`, and thank the IPVIO contributors.
- Reuse an already loaded playlist when reopening the app, migrate startup refreshes to daily, disable automatic genre scans by default, and map Android TV Channel/Program Up/Down to live channel surfing.
- Remove the separate pinned country/group shortcut row above Home tiles; keep Favourite Categories as the single category shortcut section.
- Add long-press actions to country and category rows for moving up/down and pinning/unpinning Home shortcuts; map TV Channel Up/Down to reorder the focused country, category, or channel.
- Keep Update, Switch, and Edit playlist actions visible on every Live TV channel view; add a phone category picker under country flags and compact phone channel rows. Add Favourite Categories as a movable Home layout block after Live TV. Build full category previews for playlist customization, reload old M3U sources when local copies are missing, and report whether selection changes applied.
- Fix Sport24's empty schedule by loading its dated JSON feed, making Reload refetch, and adding previous/today/next-day navigation. Add playlist Update/Switch/Edit actions beside Cards/List, including merged/all switching; use a compact single-column country → category → channel browser on phones; clarify that playlist customization can restore previously excluded categories. Favourite category shortcuts were already available on Home and remain unchanged.
- Add direct Live TV playlist switching, Edit on phone and Update actions; simplify multi-playlist controls in Settings and add per-playlist live country/category customization. Import scans M3U categories first and keeps only selected live channels active while retaining the local source for later changes; Xtream/Stalker request selected live categories. Channel rows now fall back to XMLTV channel icons when provider logos are absent.
- Match Sport24 broadcaster names across common spacing, HD-tag, Nova Sports, and Magenta/Cosmote variations while keeping channel numbers exact.
- Keep build and PR checks off ordinary work-branch pushes; retain checks when a PR opens and preserve manual builds and release triggers.
- Add a Home shortcut to Sport24's daily Greek sports TV schedule, with automatic and manual playlist-channel matching.
- Credit `@StavrosAmProjects` for LiteStream's fork-specific product and UX work, while thanking Emrodev and IPVIO contributors and retaining upstream notices.
- Check IPVIO `main` daily or manually and open a review pull request into LiteStream's work branch; do not auto-merge or distribute upstream APKs.
- Put Home's personal TV shortcuts and primary navigation before a shorter, movable VOD hero; make the banner movable and hideable, and focus the first favourite shortcut (or Live TV) on entry.
- Move saved Live TV category favourites directly under the playlist selector; show them as country-flag shortcuts on Home and make country browsing more compact with page scrolling.
- Put provider channel groups ahead of automatically detected smart playlists in the Live TV category list.
- Recognize country flag emoji in provider labels and return clean HTTP responses for rejected local setup/upload requests.
- Add a saved Cards/List choice to the Live TV start view, reduce Live TV card size, and shorten the Home featured area so more useful choices are visible sooner.
- Replace the phone Live TV globe-only rail with a scrollable country-flag rail that filters the merged channel list; retain the detailed country browser and show confirmation when pinning a country or group to Home.
- Make phone Live TV browsing a full-width channel list with flag-led navigation and a channel detail page before Watch; add device-wide merged channel ordering and Greek smart-playlist matching.
- Add a Home shortcut to the existing Sports hub, which matches fixtures to channels using the user's IPTV channel list and EPG.
- Fix touch selection of Live TV categories: tapping now switches to the tapped category before opening its channels.
- Make country/group browsing preview update as focus moves; add per-profile Move Up/Down ordering for countries.
- Force app and local phone setup pages to English, regardless of the saved/device language; provider-supplied names remain unchanged.
- Add copyable Xtream text-file instructions and a downloadable blank provider TXT template to phone setup.
- Let users pin country or country/group shortcuts from Live TV to Home; shortcuts open the selected country/group browser and persist per profile.
- Fix debug compilation for phone-service constructors, stream diagnostics, and nullable phone-remote state.
- Give new provider setup initial TV focus on **Set up from phone**.
- Request Android 17 local-network access before opening any temporary phone service.
- Hide Android system bars during playback and restore their previous visibility when leaving the player.
- Add a TV playback-error action to check the current stream response and distinguish DNS, TLS, timeout, HTTP, and HLS outcomes without showing or logging the URL.
- Default fresh LiteStream TV installs to the English menu; an explicitly saved language choice remains unchanged.
- Add **Edit on phone** for saved Xtream and M3U providers, with TV confirmation before replacing credentials.
- Simplify the default TV Home while keeping optional rows in Home customization.
- Apply saved provider country/group filters to live channel surfing.
- Clarify that the Jellyfin decoder declaration does not verify transitive or bundled native binary licenses.
- Stop the setup-only phone server after submission or expiry; clear the expired QR on TV.
- Simplify first-run TV navigation to Home, Live TV, Movies, Series, and Settings; advanced sections remain available under Settings > Menu.
- Use LiteStream TV as the example TMDB app name in the setup guide.
- Clear provider country filters when their profile is deleted.
- Tell phone setup users that local credential transfer is unencrypted.
- Translate the LiteStream TV version label on the About page.
- Add phone-first provider setup with an expiring local QR session, TV confirmation, and TXT/JSON/URL import with a redacted preview; setup-only sessions reject all other phone routes and do not show the legacy pairing code.
- Add country-first Live TV browsing with a D-pad country, group, and channel view; unclassified channels remain available.
- Match country names inside provider labels even when extra prefix/suffix words are present.
- Add provider-scoped ALL / NONE / CUSTOMIZE visibility for Live TV, movies, series, and search without deleting playlist data.
- Show the correct catalogue when customizing a newly added provider in a multi-provider profile.
- Commit new provider filters only when CUSTOMIZE is confirmed; Cancel leaves default ALL visibility unchanged.
- Keep optional Xtream backup-server fields collapsed during normal setup; saved entries remain available.
- Set the playback-control auto-hide default to three seconds; saved user choices remain unchanged.
- Give the fork LiteStream branding and a separate `com.litestream.tv` package; keep IPVIO data untouched and support backup-based transfer.
- Disable upstream release checks and rename the release asset to `LiteStream-TV.apk` until a fork release address is configured.
- Update README and third-party notices for LiteStream TV; list the declared dependency versions and mark unresolved transitive licenses.

## 1.4.3 (versionCode 9)
- Live sync (Google Drive): favorites and history follow your devices automatically. Switch it on in Settings > Storage > Google Drive on each device; it is off by default. Upload a few seconds after a change, download when the app is in front (about every minute). Merged on the device, a safety copy is kept before each merge. Not device tested yet
- Live TV: a provider category can float like in Movies and Series ("Mit Hoch/Runter verschieben"): Up/Down move it, OK or Back puts it down; new menu entry "Ans Ende verschieben" (move to the end)
- Live TV: BACK in the channel list goes to the chosen category, like Left; BACK from a stream returns to the channel list with the last channel and category; OK and Right enter the channel list again after returning to the categories (Fire TV focus fix)
- Search: the background image is darker behind the info text, and the results column lines up with the search field (including the Sports Hub button)
- Update card: smaller, placed at the bottom right so it does not cover the content
- Build: the release build receives the Google client keys from the GitHub secrets GOOGLE_CLIENT_ID and GOOGLE_CLIENT_SECRET

## 1.4.1
- Fix: 1.4 did not open after the update on user devices. R8 over the whole app (T-024) is switched off again (`enable = false` in app/build.gradle.kts, the rollback from ADR 0005); versionCode 6. Cause not confirmed by a crash log (unverified). Install 1.4.1 over 1.4; data is kept (same signature)

## 1.4
- Sport: the tab no longer matches games to channels on the main thread; the channels of a game appear shortly after the page. Not measured (T-023)
- Performance (not measured): home poster cards no longer compute their screen position on every scroll frame (T-020); small devices decode two images at a time instead of four (T-021); the settings files needed at start are loaded in parallel (T-022)
- Live TV: moving the focus through the channel list no longer rebuilds the content of the rows (guide times, status icons); only the highlight frame changes. Not measured (T-019)
>- Settings > Playlists: switching the content mode no longer jumps back to the first settings page. When the switch re-read the stored playlist copy, the loading screen briefly replaced the settings; it now stays on the settings tab unless a language choice is waiting
- Remote: a long OK (menu on channels, categories and favorites, marking an episode as seen) now triggers after 0.35 s instead of the system long press (about 0.5 s or more)
- Playlist refresh: existing installs that still use "at every start" switch once to "daily"; choosing "at every start" again later is kept
- Donate page and README: new support text, Ko-fi and PayPal links in the README
- Settings: the reset button at the bottom of each settings page (General, Language & region, View, Design, Menu, Player, Sound & subtitles, Genres, Live TV) now resets only that page. Before, every page ran the same global reset, so resetting for example Genres also reset the design. The design page's own "Design zurücksetzen" button is replaced by the page reset, which also covers font, text size, clock and screen margin
- Settings: new page "Alles zurücksetzen" (Reset all) with a confirmation dialog; it resets all settings at once and replaces the reset button in "Über IPVIO Stream". Playlists, favorites, history, resume positions, API keys, the parental-control PIN, the custom XMLTV address and the reminder list are not touched
- Favorites: sort your favorite channels, movies and series by hand. In Favorites (and in Live TV > Favorites) press the menu key or hold OK on an entry and choose Move up / Move down / Move to top; the focus follows the entry. In the Favorites tab this menu also holds "Remove from favorites" (before, the menu key removed it at once). The order is saved with the favorites, part of the backup, and used for zapping (T-018)
- Onboarding: "Weiter ohne Playlist" now opens a demo mode with sample channels, movies and series so the UI can be explored without connecting anything; artwork is replaced by neutral placeholder blocks, no images or metadata are requested, playback is disabled, and nothing is saved (leaves when a playlist is added)
- App update: the app reads `update.json` from the latest release first (GitHub API as fallback; a custom address still works). Before the installer opens it checks the SHA-256, the package name, the version number and that the new APK is signed with the same key as the installed app, and shows a clear message instead of Android's "App not installed". `update.json` can mark an update as required (T-015, not device tested yet)
- First start: a small card at the bottom checks for an app update once and shows the result (checking / up to date / update available / error with "Retry"), with the switch for the automatic check. It appears only once and only on a start without a playlist, never takes the focus from the add-playlist screen, and works with the TV remote (T-014)
- First start: the update check card now closes by itself as soon as a playlist is added (loading starts) or "Weiter ohne Playlist" is chosen; it no longer stays on top of the home screen. (T-025)
- Favorites: sort your favorite channels, movies and series by hand. In Favorites (and in Live TV > Favorites) press the menu key or hold OK on an entry and choose Move up / Move down / Move to top; the focus follows the entry. In the Favorites tab this menu also holds "Remove from favorites" (before, the menu key removed it at once). The order is saved with the favorites, part of the backup, and used for zapping (T-014)
- Onboarding: "Weiter ohne Playlist" now opens a demo mode with sample channels, movies and series so the UI can be explored without connecting anything; artwork is replaced by neutral placeholder blocks, no images or metadata are requested, playback is disabled, and nothing is saved (leaves when a playlist is added)
>- Internal: player helper code split from Media3 (no user-visible change).
- Build: the release build uses R8 again, now over the whole app, with the app's own code kept unchanged and no renaming or repackaging of classes. Expected: smoother UI and a smaller APK. Rollback is `enable = false` in `app/build.gradle.kts` (T-024)
- Search: the query box above the app keyboard can now be selected; OK or a tap opens the device keyboard for typing
- TV guide in the player: a playback error box (for example "check username, password or subscription") no longer sits on top of the guide
- TV guide search: channel hits show the show running right now with its times (also for providers without XMLTV, via the guide query)
- Live TV: when a playlist has no live channels, the empty list points to Settings > Playlists (content mode)
- Movies, series and home: when a playlist has none (content mode "live TV only"), the empty page points to Settings > Playlists
- Live TV: the tab always opens on "Start" (home) instead of the last category or "Alle Sender"; the hint above also shows there
- Search: Back from a selected result goes to the input (keyboard); Back again opens the sidebar, also when the Search entry is hidden in the menu (the default) (T-013)
- Backup: dual view, new-episode marks, imported lists and the resume log are now part of the backup export and restore (T-006)
- Playlist refresh defaults to "daily" instead of "at every start" for users who never chose a mode; the first start still loads once (T-009, refresh default)
- Live TV, movies and series: sort categories by provider order, A-Z or an own order; move categories with the menu key or a long OK (T-011)
- Player: search subtitles online (OpenSubtitles and SubDL) under Audio & subtitles; the chosen subtitle is attached while playing and remembered per title. Needs your own API keys (Settings > API keys) (PR #9)
- Settings > Playlists: switching the content mode (live TV only / movies & series only) keeps the settings page open instead of showing the empty-list screen, and cancelling the add-playlist screen no longer reloads a playlist that is only empty because of the mode
**Playlists (T-009)**
- Xtream: any number of backup server addresses per login (same username and password). If the main server stops answering, the app switches to the next one by itself, for the playlist, TV guide, catch-up and streams
- Each server shows whether it is reachable or since when it is not; the playlist row in Settings > Playlists lists servers that are down
- Backup servers are included in the backup export and import
**Playlists (Stalker)**
- Stalker/Ministra portals load movie and series categories on demand: the first load fetches all channels plus the newest page of each category, further titles come when a category is opened, previewed or scrolled (PR #7)
- Stalker: movies with their own files (`has_files`) play, relative covers are shown, channels in movie-named genres stay in Live TV (PR #7)
- Stalker: a portal that only echoes the requested command no longer yields a broken play address, and a portal that ignores `movie_id` no longer plays the first movie of a category instead; movie and series categories with the same name keep separate title counts (follow-up to PR #7)
- Stalker: movies and episodes play on more portals: several `create_link` request forms, addresses from `url`, relative paths or `play_token`, file lookup for episodes, a new login when the portal rejects the session, a short wait on HTTP 429; when nothing plays, the error shows a masked summary of the portal's answer (Stalker part of PR #19)
- Stalker: a `create_link` answer with an error (e.g. `nothing_to_play`) or a bare video club command no longer counts as a play address, so the file lookup still runs; a file list that is really a whole category no longer starts another title; after a timeout, "429 Too Many Requests" or the account's stream limit no further request forms are sent; live channels log in again once after a failed start, as before PR #19 (follow-up to PR #19)

**Playlists (T-008)**
- Xtream logins loaded via the API: the loading screen now counts movies and series while they download. Before, it stood still at the size of the channel list (often "256 KB") until everything was there

## 1.3
**Playlists and loading**
- Large playlists load faster: reading, unpacking and parsing now overlap, and the category and quality checks are cheaper
- Providers whose certificate does not match their address ("certificate is for ...") no longer fail: for this one error the app tries the same address over http once and remembers the host. Every other certificate error is still refused
- Stalker portals: optional serial number and device IDs (as in TiviMate or STB Emu) for providers that ask for them; empty means the old behaviour
- The setup screen is more compact (everything visible at once, no animated scrolling) and offers "Continue without playlist" on the first start

**Playback**
- Short network drops are retried up to 6 times with a growing pause before an error is shown (no retries where they cannot help: wrong login, subscription or address)
- After a stall, playback resumes only with a few seconds in the buffer, so it does not stall again right away

**Watched marks and search**
- Mark a movie, season or whole series as watched or unwatched (also per episode: hold OK or the menu key); single titles can be removed from "Recently watched"
- Option "Device keyboard in search" in the settings (other languages, voice input, paste)

**Updates**
- "Update available" dialog at app start with one button to download and install, also on the "add playlist" screen. "Later" hides it until the next start

## 1.2
**Removed**
- Optional backup to Google Drive (sign-in with a code). Planned again for 1.4 as LiveSync. The old code is in tag V1.1

**Stalker portals**
- More robust login (several portal address variants, tolerant JSON), fallback paging for channel lists, clearer error messages
- Series support (own series area and series inside VOD); the second stream can play Stalker channels

**Sports hub (rebuilt)**
- Sports sidebar, day tabs, game cards with scores (unofficial ESPN data, can be switched off), matching of games to your channels, leagues on and off
- Favourite teams, alerts when a favourite team plays or scores (with optional delay), mini scoreboard in a corner (position, size, logos or names, game time)
- Long press a channel to correct which channel belongs to a game

**Live TV**
- New info bar when zapping (logo, LIVE, number, channel, quality, show, time left, progress, next)
- Genre filters (Sport, Movies, Documentaries, Kids, News, Music) and a "Start" page
- Quality and frame rate shown in the channel list (learned while watching)
- Hide live categories (favourite key in Live TV, "Hidden" at the bottom of the list)
- Ignore groups by country or language tag (Settings > Genres & categories), effective at once

**Interface**
- Seven ready-made designs, one click each
- Clock next to the profile icon (can be switched off)
- "Fit to your screen": margin for sides and top/bottom (0-10 %)
- Own on-screen keyboard in search with live results while typing
- Switch the playlist from the header when there are two or more
- On phones the app stays in landscape; the "add playlist" screen and the player button row can be swiped

**Boomer mode**
- Mode for older relatives, set up by someone else (Settings > Boomer Mode, PIN of the parental control): big channel tiles, only left/right zaps in the player, hidden exit (hold Back for 10 seconds, then PIN), start after boot
- Look is adjustable with a live preview (card size, text size, highlight colour, border, animations, logos) and the tiles can be chosen by hand

**Backup and search**
- Backup can be saved to and loaded from a file (Settings > Backup); more settings are included
- Phone search shows "Continue watching" when the search is empty
- Playlist download identifies itself as a common player (some providers slowed unknown clients)

## 1.1
**Updates and your data**
- In-app updates from GitHub Releases: the app checks once a day and shows "Update available" in the bell; one click downloads and installs
- Release signing via `keystore.properties` (see docs/RELEASE.md) so updates install over the old version and keep history, favorites and settings

**Playlists**
- Xtream: if `get.php` fails or returns no playlist (e.g. custom error codes like 884), the app loads the account through `player_api.php` automatically
- Several playlists at the same time: "Also show" in Settings > Playlists; movies and series merged (duplicate movies once, same series as one series with several sources), "Source" filter in Movies/Series, source switch in Live TV
- Stalker/Ministra portals (portal address + MAC): live channels and movies
- M3U file from the device (file picker) or uploaded from the phone page

**Live TV**
- Rewind live TV (optional on-device buffer, 256 MB – 2 GB), pause without missing anything, "Back to live"
- Record the current show (from the buffer, no second connection), storage internal or USB, recordings list in Live TV
- Endless reconnect for live streams, automatic reconnect when the server ends a stream
- New "Sports" section: sports live now and coming up (from the TV guide), all sports channels

**Player**
- MPEG-DASH (.mpd) streams; unsupported formats show a message instead of crashing

**Interface**
- View options moved from the header to Settings > View, with a live preview of card size and artwork
- Sidebar on the left, right or top; icons only or always with text
- Phones: landscape by default, tap for controls, double-tap left/right to skip

**Sports, playlists, second stream**
- Sports hub with filters: sport (football, basketball, tennis, F1, MMA, ...) and time (now, today, tomorrow, next 48 h)
- In the Live TV list you can switch the playlist (or "All playlists") without going into the settings
- Second stream in the live player: picture-in-picture or split screen, sound from either stream, swap streams. Arrangement, window size (4 sizes) and corner are saved (Settings > Player > Second stream)

**Phone search**
- New button at the bottom of the sidebar: shows a QR code. Scan it and search movies, series and live channels on your phone (a web page served by the TV, same Wi-Fi, nothing to install). Tap a result to play it on the TV; pause, skip, stop and volume buttons included

**Languages**
- Dutch (Nederlands) is the 10th language

**Metadata**
- Own API keys for TMDB and OMDb in Settings > API keys
- Without keys: description, cover, rating, genres, running time and trailer straight from the Xtream provider
- OMDb ratings also without TMDB (lookup by title and year)
- Rating order for sorting and "Top rated": IMDb, Rotten Tomatoes, TMDB, provider

**Interface (new)**
- Settings > View rebuilt: 5 tabs (cards, sidebar, grid, home, categories) with a live preview of every option
- New "Donate" card in the settings (PayPal link and QR code)

**Transfer**
- Transfer history, favorites and settings to another device over Wi-Fi (optionally with playlists)
- QR codes: scan instead of typing the address (add playlist from phone, Wi-Fi transfer, Google sign-in)
- Settings > About: optional donation link (PayPal) with QR code
- Much faster loading of large Xtream accounts: series episodes are fetched when a series is opened instead of 50,000 requests while loading
- Optional backup to Google Drive (sign-in with a code, see docs/GOOGLE_DRIVE.md)
- Read the last crash report on the phone (no clipboard needed)

## 1.0 - first open-source release
- Android TV / Google TV / Fire TV IPTV player for Xtream Codes and M3U playlists
- Home, Movies, Series, Live TV with TV guide and catch-up
- Cinema and grid browse views, filters, search with typo tolerance
- Player with audio/subtitle selection, FFmpeg audio decoder, skip intro/credits, source fallback
- Profiles, parental controls, history, my list, favourites, backup and restore
- 9 languages, 12 colour themes
- Licensed under GPL-3.0
