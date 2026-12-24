# LiteStream → macOS port: status

Route: Kotlin + Compose Multiplatform Desktop (JVM). The Android sources in ../app are untouched. `mac/` is a standalone
Gradle project (no Android SDK needed) that compiles those same sources plus replacements for the Android APIs.
Pinned: Kotlin 2.2.20, Compose Multiplatform 1.9.3, Gradle 8.14.3, JDK 17+, vlcj 4.8.3 (needs VLC 3.x: brew install --cask vlc).

## Layout
shim-jvm/      android.* re-implemented on the JVM. COMPILED AND TESTED in the sandbox.
shim-media3/   androidx.media3 API (ExoPlayer, Player, tracks, errors, data sources) on top of litestream.player.PlayerEngine.
               COMPILED AND TESTED in the sandbox against a fake engine (src/test/.../PlayerFacadeChecks.kt).
shim-compose/  Compose/AndroidX pieces: back handler (Esc), file dialogs, fonts/images, Coil adapter, WorkManager, AndroidView/PlayerView. NOT compiled yet.
desktop-src/   Main.kt, DesktopRoot.kt + LiveTimeshift.kt (generated from the Android files), Secrets.kt, AppVpn.kt, MainActivity.kt,
               vlc/VlcEngine.kt (libVLC through vlcj) and vlc/VideoFrameView.kt (draws frames). NOT compiled yet.
tools/make-desktop-sources.py   regenerates DesktopRoot.kt and LiveTimeshift.kt when the Android files change.

## Verified in the sandbox
- 80+ behaviours of shim-jvm (JSON, preferences, Context, alarms, services, Secrets) and 100+ checks of the ExoPlayer-compatible
  player layer: states, playWhenReady, position, seeking, errors (HTTP status as cause), reconnect, track selection by language
  (incl. ger/fre style codes), overrides, subtitles on/off, release.
- The app's real player files (PlayerScreen, PlayerTracks, PlayerPanels, PlayerTech, PlayerNet, HostFailover, LiveTimeshift,
  PlayerSync, SoftAudio, MediaProbe, DualView, SubSearch, Mem) were compiled against these layers: every Media3 reference resolves
  (the remaining errors in that run were all missing Compose/OkHttp/coroutines, which the sandbox cannot download).

## Not verified (needs your Mac): VlcEngine (vlcj calls), Compose shims, Main.kt, the Gradle build itself.

## Known differences on the Mac (v1)
- Live TV plays directly: no on-device live buffer, so no pause/rewind of live TV and no recording yet (the Media3 data-source
  tap cannot be used with VLC; it needs a loopback proxy).
- No VPN tunnel (use the WireGuard app), no APK updater, no voice search, no HDMI frame-rate switching.
- Audio/subtitle delay settings (PlayerSync) are not yet passed to VLC (engine has setAudioDelayMs/setSubtitleDelayMs ready).
- Notifications use macOS notifications; reminders fire while the app is running.
- Esc = Back.

## Build (on the Mac)
./tools/doctor.sh              # checks Java (and that it matches the Mac's chip), VLC 3.x, network
./tools/check.sh              # builds and writes build-errors-summary.txt + build-errors.txt to send back
brew install --cask vlc
cd mac && ./gradlew test      # shim tests + player tests + the Android project's logic tests
cd mac && ./gradlew run
cd mac && ./gradlew packageDmg

## First Mac build (round 1) -> fixes in this version
129 compiler errors, all Android-only calls: key events (repeatCount/isLongPress/key codes), window insets, XmlPullParser, DateFormat,
FileProvider/ContextCompat, DialogProperties(decorFitsSystemWindows), DeviceFontFamilyName, finishAffinity/requestedOrientation,
AudioManager volume, Clipboard.setPrimaryClip, Color.parseColor, WorkManager.cancelUniqueWork, JsonReader.isLenient, Process.setThreadPriority(int),
and 3 vlcj API mismatches in VlcEngine (checked against the vlcj 4.8.3 source). All handled without editing ../app:
shims, plus one mechanical rewrite at build time (x.nativeKeyEvent -> litestream.desktop.nativeKey(x), 16 places).
Upstream bug found: CountryBrowseScreen calls HomeCountryShortcuts.remove(...) which the source snapshot does not define
(it would not compile on Android either); desktop-src/Compat.kt provides it.

## Round 2 (11 errors) -> fixed
- ComponentActivity: LifecycleRegistry is a runtime-only dependency of Compose; added androidx.lifecycle:lifecycle-runtime:2.9.4 for compiling.
- VlcEngine: TrackType is uk.co.caprica.vlcj.media.TrackType (my wrong import made both overrides fail); no annotation on a local variable.
- PlayerScreen:1741: TrackSelectionParameters.overrides must be a Map keyed by TrackGroup (it.type is the track type); fixed in the Media3 layer.
- DualView: setMaxVideoBitrate added (no-op; VLC scales video itself).
- SettingsHub: DS.Error is not defined in the source snapshot (DS.Danger is); extension property in desktop-src/Compat.kt.
