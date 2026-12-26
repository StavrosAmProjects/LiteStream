# Graph Report - v9-work  (2026-12-26)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 5869 nodes · 18520 edges · 338 communities (145 shown, 193 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 1362 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1dd367da`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- PlaylistStore
- getvalue
- Billboard.kt
- Context
- LiveTab
- HomeParts.kt
- PhoneImport
- SubSearchLogic
- VlcEngine.kt
- Meta.kt
- Player
- SportData
- AppContent
- .prefs
- main
- PlayerScreen.kt
- Intent
- CoreLogicTest
- Log
- Uri
- ExoPlayer
- Catchup
- BlockLayoutPage
- AIcon
- Spec
- EpgCacheLogicTest
- SportTab
- AppDns
- .translate
- LiveControls
- Boomer.kt
- SportUi.kt
- SearchIndex
- MediaProbe.kt
- PlayerLogic.kt
- PlaylistExpiry.kt
- Acct
- LiveTab
- UpdateLogic
- PlaylistExpiry
- StalkerApi
- StalkerLogic
- Episode
- UpdateCardHost
- Sidebar
- Composable
- DriveSync
- .parseLines
- Activity
- ProviderLogic
- LiveTap
- LiveSync
- .onPlayerError
- Sport24Logic
- DesktopContext
- AppVpn
- PTechOverlay
- .schedule
- Text
- SharedPreferences
- Handler
- JsonReader
- MetaRepo
- TrackGroup
- StalkerLink
- .init
- DriveLogic
- Test
- AppUpdate
- Backup
- SyncLogic
- CalmLogicTest
- PlaylistCacheIO
- ListImportLogic
- XtreamApi
- LoadLogic
- .page
- Credits.kt
- UpdateLogicTest
- PlayerFacadeChecks
- Ed
- Ref
- TlsFallback
- LangSelect
- Recorder
- .parse
- .handle
- PackageManager
- StreamProbeLogic
- JvmStatic
- HostFailoverLogicTest
- AppIcons.kt
- Window
- BoomerPage
- CountryBrowseScreen
- IdAliasLogicTest
- dpx
- MacWireGuard
- PIcon
- Color
- Test
- DataSpec
- LangTagLogic
- Test
- Build
- Test
- FocusRequester
- ViewSettings.kt
- CatOrderLogicTest
- Main.kt
- .secondaryIndices
- IgnoredGroups
- CategoriesScreen
- PlayerButtonsLogic
- StalkerCategoryTest
- ScreenAwake
- .keyOf
- Service
- .check
- LibMatch
- MatchLogic
- stream/Secrets.kt
- SportMatch
- Round25Test
- MediaItem
- .move
- HostFailover
- Panel
- EngineListener
- HomeCountryShortcut
- IdAlias
- PillButton
- .start
- SearchRow
- .detect
- Parameters
- HttpDataSource
- Mem
- Insets.kt
- DefaultLoadControl
- AppVpn
- GroupSearchTest
- TransferSection
- .init
- .run
- .isLazy
- QrCode.kt
- Test
- .write
- AvSyncLogic
- BrowseScreen
- XtreamExpiryLogic
- ConnectivityManager
- BrowseLangPrefs
- Item
- Test
- .canReplace
- JsonToken
- DefaultHttpDataSource
- Library
- .check
- .load
- .init
- .shouldReloadAfterAddClosed
- StalkerMore
- Round22Test
- Test
- .bundle
- KeyCompat
- .box
- .newPullParser
- TrackLogic
- Misc.kt
- ImportedLists
- .target
- .handle
- buildRows
- Listener
- TimeIndex
- FIcon
- LiteStream macOS checkout
- ComponentActivity
- .defekteLinks
- .shouldShow
- LiteStream macOS v9 candidate — 2026-12-26
- Test
- Live.kt
- Live.kt
- Kind
- Keys.kt
- LinePump
- Reason
- .onPlaybackStateChanged
- Test
- Kind
- ScreenAwake.kt
- buildDisplayVersion
- HomeLayoutDefaultsTest.kt
- ResumeLogic
- Test
- Pulse
- Local
- SignIn
- VoiceSearch.kt
- PrivateCats
- BgWorkLogicTest.kt
- doctor.sh
- env.sh
- PlayerFacadeTest.kt
- check.sh
- PlayerControls.kt
- Trending
- DialogWindowProvider
- NOTICE.md
- R
- HomeLayoutDefaults.kt
- .resolve
- graphify-update.sh
- LiteStream macOS finalization status
- install-app.sh
- Media3ContractTest.kt

## God Nodes (most connected - your core abstractions)
1. `Context` - 780 edges
2. `Item` - 249 edges
3. `Text()` - 218 edges
4. `PlaylistStore` - 126 edges
5. `SportData` - 121 edges
6. `PlayerScreen()` - 118 edges
7. `dpx()` - 106 edges
8. `spx()` - 85 edges
9. `LiveTab()` - 83 edges
10. `Intent` - 82 edges

## Surprising Connections (you probably didn't know these)
- `AppContent()` --calls--> `BrowseState`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/BrowseScreen.kt
- `dir()` --references--> `Context`  [EXTRACTED]
  app/src/main/java/com/ipvio/stream/Credits.kt → mac/shim-jvm/android/content/Context.kt
- `AppContent()` --calls--> `AddPlaylistScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt
- `AppContent()` --calls--> `CategoriesScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/CategoriesScreen.kt
- `AppContent()` --calls--> `BoomerHome()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/Boomer.kt

## Import Cycles
- None detected.

## Communities (338 total, 193 thin omitted)

### Community 0 - "PlaylistStore"
Cohesion: 0.06
Nodes (10): AddPlaylistScreen(), DemoMode, LivePlaylistActions(), CountingOut, PL, PlaylistStore, AskAgain, Built (+2 more)

### Community 1 - "getvalue"
Cohesion: 0.06
Nodes (9): ArtImage(), PlaylistSelectionTransfer, FastGzip, TeeReader, Langs, SubStyle, ActivityResultContracts, Looper (+1 more)

### Community 2 - "Billboard.kt"
Cohesion: 0.13
Nodes (3): PivotSpec, fitScreenInset(), fitScreenInset()

### Community 3 - "Context"
Cohesion: 0.05
Nodes (14): ExistingInstalls, General, Area, LiteStyles, ChannelLists, LiveQuality, NewEpisodes, appVersion() (+6 more)

### Community 4 - "LiveTab"
Cohesion: 0.04
Nodes (49): AreaSource, BoomerData, ofSource(), EpgEntry, ChannelSearch, qualityOf(), Epg, EpgNet (+41 more)

### Community 5 - "HomeParts.kt"
Cohesion: 0.06
Nodes (3): FilterIcon(), MetaBadge(), DS

### Community 6 - "PhoneImport"
Cohesion: 0.05
Nodes (11): PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImport, ProviderImportLogic (+3 more)

### Community 7 - "SubSearchLogic"
Cohesion: 0.05
Nodes (11): Config, KeyCheck, SubSearch, Result, Sub, SubSearchLogic, Hit, Query (+3 more)

### Community 8 - "VlcEngine.kt"
Cohesion: 0.04
Nodes (10): VlcEngine, MediaEventAdapter, EngineTrack, OpenOptions, PlayerEngine, TrackKind, AUDIO, TEXT (+2 more)

### Community 10 - "Player"
Cohesion: 0.06
Nodes (12): Listener, secondStreamTip(), channelLabel(), langLabel(), collectTracks(), httpStatusOf(), trackLabel(), TrackOpt (+4 more)

### Community 11 - "SportData"
Cohesion: 0.10
Nodes (15): SportData, Entrant, Game, League, Sport, Team, HubMemory, HubPage (+7 more)

### Community 12 - "AppContent"
Cohesion: 0.06
Nodes (13): BrowseReq, CatMemory, CountryFilterStore, AppContent(), PlaylistRefresh, KeepScreenOn(), SearchScreen(), SearchSport (+5 more)

### Community 14 - "main"
Cohesion: 0.08
Nodes (10): HomeCountryShortcuts, LangFilter, App(), GuidePrefs, Profile, ProfilePicker(), Profiles, SidebarPrefs (+2 more)

### Community 15 - "PlayerScreen.kt"
Cohesion: 0.05
Nodes (17): pipModifier(), SecondStream(), applyStyle(), digitOf(), MiniSeekDock(), NextPill(), ScrubCard(), FrameEngine (+9 more)

### Community 16 - "Intent"
Cohesion: 0.06
Nodes (8): ActivityResult, StartActivityForResult, Intent, VpnService, DemoService, JsonChecks, PingReceiver, PrefsChecks

### Community 17 - "CoreLogicTest"
Cohesion: 0.06
Nodes (12): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+4 more)

### Community 18 - "Log"
Cohesion: 0.12
Nodes (5): LiveSyncLogic, Log, Rec, LiveSyncLogicTest, Rec

### Community 19 - "Uri"
Cohesion: 0.07
Nodes (13): fileUrl(), TapDataSource, rememberLocalNetworkAccess(), fileUrl(), ManagedActivityResultLauncher, rememberLauncherForActivityResult(), ActivityResultContract, CreateDocument (+5 more)

### Community 21 - "ExoPlayer"
Cohesion: 0.08
Nodes (4): LiveTimeshift, openStream(), LiveTimeshift, ExoPlayer

### Community 22 - "Catchup"
Cohesion: 0.09
Nodes (7): Catchup, Saved, CatchupInfo, CatchupLogic, XtreamLive, RestartActivity, CatchupLogicTest

### Community 23 - "BlockLayoutPage"
Cohesion: 0.23
Nodes (7): BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, HomeLayoutPage(), LayoutBlock

### Community 24 - "AIcon"
Cohesion: 0.04
Nodes (49): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+41 more)

### Community 25 - "Spec"
Cohesion: 0.11
Nodes (7): PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, PlaylistRefreshLogicTest, SettingsLogicTest

### Community 26 - "EpgCacheLogicTest"
Cohesion: 0.08
Nodes (11): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE, EpgCacheLogicTest, Configuration (+3 more)

### Community 27 - "SportTab"
Cohesion: 0.08
Nodes (18): ScoreOverlayDialog(), SportAlerts, Alert, Snap, SportFavs, SportFix, SportLeagues, SportLogic (+10 more)

### Community 28 - "AppDns"
Cohesion: 0.09
Nodes (4): AppDns, DnsLogic, Answer, DnsLogicTest

### Community 29 - ".translate"
Cohesion: 0.08
Nodes (6): loadWishboxTexts(), I18nCore, Pat, DictConsistencyTest, I18nCoreTest, Round18Test

### Community 30 - "LiveControls"
Cohesion: 0.25
Nodes (8): BrowsePrefs, CatPrefs, CardPreview(), LChip(), LiveControls(), LRow(), LStep(), ViewLivePanel()

### Community 31 - "Boomer.kt"
Cohesion: 0.13
Nodes (12): DetailFocus, HeroCache, HomeReturn, HomeVer, SearchState, LiveSource, RowDims, GuideBack (+4 more)

### Community 33 - "SearchIndex"
Cohesion: 0.14
Nodes (4): SearchIndex, WordSuggest, SearchCache, SearchLogicTest

### Community 34 - "MediaProbe.kt"
Cohesion: 0.10
Nodes (8): MediaProbe, ProbeLine(), MediaProbeLogic, Audio, Info, Track, Log, DefaultMediaSourceFactory

### Community 35 - "PlayerLogic.kt"
Cohesion: 0.11
Nodes (14): cleanEpg(), endClockSec(), fmtDelta(), fmtShort(), fmtTime(), PlaybackErrorCodes, PlayerLocale, PlayerLogic (+6 more)

### Community 36 - "PlaylistExpiry.kt"
Cohesion: 0.09
Nodes (24): PlaylistExpiryWorker, Updater, UpdateWorker, Constraints, Builder, CoroutineWorker, ExistingPeriodicWorkPolicy, CANCEL_AND_REENQUEUE (+16 more)

### Community 37 - "Acct"
Cohesion: 0.19
Nodes (4): XtreamLogic, Acct, Series, XtreamLogicTest

### Community 38 - "LiveTab"
Cohesion: 0.06
Nodes (21): PillButton(), ListImportPage(), LiveChannelOrderLogic, Move, LiveGenre, Genre, CatRow(), CountryFlagButton() (+13 more)

### Community 39 - "UpdateLogic"
Cohesion: 0.12
Nodes (10): UpdateLogic, Manifest, SignerVerdict, MATCH, MISMATCH, UNKNOWN, VersionProblem, CODE_MISMATCH (+2 more)

### Community 41 - "StalkerApi"
Cohesion: 0.14
Nodes (6): StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session

### Community 42 - "StalkerLogic"
Cohesion: 0.13
Nodes (5): StalkerLogic, ItemRef, SeriesRef, Source, StalkerLogicTest

### Community 43 - "Episode"
Cohesion: 0.10
Nodes (13): ArchiveRef, seriesInfo(), Episode, EpisodeTable, EpTitles, pickVariant(), PlaylistScan, seasonCount() (+5 more)

### Community 44 - "UpdateCardHost"
Cohesion: 0.10
Nodes (13): UpdateCardLogic, Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE, CHECKING (+5 more)

### Community 45 - "Sidebar"
Cohesion: 0.33
Nodes (6): enterTo(), MenuIcon(), PhoneSearchItem(), Sidebar(), sidebarPad(), SideItem()

### Community 46 - "Composable"
Cohesion: 0.10
Nodes (28): AspectLogic, IntroDb, Seg, exitTo(), ClockSample(), ClockText(), PChip(), PClock() (+20 more)

### Community 47 - "DriveSync"
Cohesion: 0.19
Nodes (4): DriveSync, DeviceCode, DriveException, Remote

### Community 48 - ".parseLines"
Cohesion: 0.15
Nodes (7): M3uParser, Entry, EpRaw, Kinded, LangOf, SeriesAcc, Stats

### Community 49 - "Activity"
Cohesion: 0.10
Nodes (5): Activity, ContentResolver, ContextWrapper, AssetManager, Bundle

### Community 50 - "ProviderLogic"
Cohesion: 0.14
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 51 - "LiveTap"
Cohesion: 0.10
Nodes (4): LiveTap, LiveTaps, isPermanentHttp(), TapLogic

### Community 52 - "LiveSync"
Cohesion: 0.13
Nodes (8): LiveSync, Channel, Kind, FILE, RECENT, SET, WATCH, Plan

### Community 53 - ".onPlayerError"
Cohesion: 0.17
Nodes (3): LiveRecoverLogic, Runnable, LiveRecoverLogicTest

### Community 54 - "Sport24Logic"
Cohesion: 0.14
Nodes (6): Sport24Guide, State, Sport24Logic, Pool, Row, Sport24LogicTest

### Community 55 - "DesktopContext"
Cohesion: 0.10
Nodes (8): ClipboardManager, ClipData, Item, ComponentName, AudioManager, VideoCapabilities, DesktopApp, DesktopContext

### Community 56 - "AppVpn"
Cohesion: 0.19
Nodes (6): AppVpn, St, CONNECTING, ERROR, OFF, ON

### Community 57 - "PTechOverlay"
Cohesion: 0.14
Nodes (5): codecName(), PTechOverlay(), BufferLogic, TechText, Round17Test

### Community 58 - ".schedule"
Cohesion: 0.11
Nodes (6): Reminders, ChannelListLogic, ChList, Reminder, ReminderLogic, LiveLogicTest

### Community 59 - "Text"
Cohesion: 0.06
Nodes (34): BackupFields(), backupList(), HostHealthLine(), PhoneCard(), ProviderChoiceDialog(), ProviderConfirmDialog(), Step(), BoomerChips() (+26 more)

### Community 60 - "SharedPreferences"
Cohesion: 0.10
Nodes (4): FileSharedPreferences, SharedPreferences, OnSharedPreferenceChangeListener, Base64

### Community 61 - "Handler"
Cohesion: 0.11
Nodes (7): Handler, ForwardingRenderer, DecoderCounters, DefaultRenderersFactory, ExoPlaybackException, RenderersFactory, Renderer

### Community 63 - "MetaRepo"
Cohesion: 0.19
Nodes (5): rememberFullMeta(), ipvioGroups(), Meta, MetaRepo, Genres

### Community 64 - "TrackGroup"
Cohesion: 0.08
Nodes (17): ColorInfo, Format, TrackGroup, Tracks, Group, TrackSelectionOverride, TrackSelectionParameters, TrackState (+9 more)

### Community 65 - "StalkerLink"
Cohesion: 0.15
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 66 - ".init"
Cohesion: 0.48
Nodes (3): SportHubFavs, PlayerFav, TeamFav

### Community 67 - "DriveLogic"
Cohesion: 0.14
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 68 - "Test"
Cohesion: 0.21
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 69 - "AppUpdate"
Cohesion: 0.20
Nodes (4): AppUpdate, UpdateInfo, UpdateCardHost(), UpdatePromptHost()

### Community 71 - "SyncLogic"
Cohesion: 0.13
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 73 - "PlaylistCacheIO"
Cohesion: 0.15
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 74 - "ListImportLogic"
Cohesion: 0.26
Nodes (5): ListImportLogic, Row, Status, WATCHED, WATCHLIST

### Community 75 - "XtreamApi"
Cohesion: 0.21
Nodes (3): DetailReturn, PlaylistError, XtreamApi

### Community 76 - "LoadLogic"
Cohesion: 0.08
Nodes (6): LoadLogic, PartInfo, Pending, ParsedPlaylist, ParseStop, LoadLogicTest

### Community 77 - ".page"
Cohesion: 0.10
Nodes (7): DualPrefs, MobilePrefs, DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, SettingsReset

### Community 78 - "Credits.kt"
Cohesion: 0.28
Nodes (11): Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person, refOf() (+3 more)

### Community 82 - "Ref"
Cohesion: 0.23
Nodes (5): Cand, PersonInfo, CastLogic, Ref, CreditsLogicTest

### Community 83 - "TlsFallback"
Cohesion: 0.13
Nodes (8): Diag, TlsConsentDialog(), TlsFallback, TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 84 - "LangSelect"
Cohesion: 0.06
Nodes (18): BrandMark(), countryName(), filterCountryLabel(), LangIntro(), LangPicker(), LangSelect(), mb(), PlaylistLoadingOverlay() (+10 more)

### Community 85 - "Recorder"
Cohesion: 0.12
Nodes (3): Recorder, Rec, RecFile

### Community 86 - ".parse"
Cohesion: 0.12
Nodes (4): openExternal(), openTrailer(), ListImportApply, Toast

### Community 88 - "PackageManager"
Cohesion: 0.12
Nodes (9): UpdateVerify, Signers, ActivityInfo, PackageInfo, PackageManager, NameNotFoundException, ServiceInfo, Signature (+1 more)

### Community 89 - "StreamProbeLogic"
Cohesion: 0.09
Nodes (13): StreamProbe, StreamProbeLogic, Kind, CONNECTION, DNS, HLS, HTTP, INVALID_ADDRESS (+5 more)

### Community 90 - "JvmStatic"
Cohesion: 0.25
Nodes (3): BgWork, LowPriorityDispatcher, Process

### Community 91 - "HostFailoverLogicTest"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 92 - "AppIcons.kt"
Cohesion: 0.19
Nodes (11): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+3 more)

### Community 93 - "Window"
Cohesion: 0.16
Nodes (8): Point, Display, Mode, KeyEvent, Window, WindowManager, LayoutParams, WindowSize

### Community 94 - "BoomerPage"
Cohesion: 0.12
Nodes (5): Boomer, BoomerBuilder(), BoomerPage(), Parental, PinGuard

### Community 95 - "CountryBrowseScreen"
Cohesion: 0.06
Nodes (25): BrowseCountry, BrowseGroup, CountryBrowseLogic, CountryBrowseOrder, CountryBrowseOrderLogic, BrowseHint(), BrowseRow(), countryAction() (+17 more)

### Community 96 - "IdAliasLogicTest"
Cohesion: 0.26
Nodes (3): IdAliasLogic, Alias, IdAliasLogicTest

### Community 97 - "dpx"
Cohesion: 0.07
Nodes (82): BoomerHome(), BoomerPlayerOverlay(), Design, dpx(), spx(), typeSize(), dayLabel(), ClockWidget() (+74 more)

### Community 98 - "MacWireGuard"
Cohesion: 0.16
Nodes (5): MacWireGuard, Status, ACTIVE, CLEANUP, OFF

### Community 99 - "PIcon"
Cohesion: 0.10
Nodes (21): PIcon, Aspect, AudioSubs, Channels, Check, Chevron, Close, Episodes (+13 more)

### Community 100 - "Color"
Cohesion: 0.21
Nodes (10): tileArt(), drawPIcon(), fillShape(), ln(), PlayerIcon(), starPath(), strokeShape(), catColors() (+2 more)

### Community 101 - "Test"
Cohesion: 0.16
Nodes (4): PlaylistLogic, PlaylistLogicTest, Runde14ListTest, TitleTextTest

### Community 102 - "DataSpec"
Cohesion: 0.07
Nodes (11): TapAwareDataSource, Factory, TapAwareDataSource, Factory, TapDataSource, BaseDataSource, DataSource, Factory (+3 more)

### Community 104 - "Test"
Cohesion: 0.14
Nodes (5): MultiLogic, ImportUrlTest, MultiLogicTest, SportLogicTest, TapLogicTest

### Community 105 - "Build"
Cohesion: 0.11
Nodes (6): Calm, Build, VERSION, VERSION_CODES, SystemClock, BuildConfig

### Community 106 - "Test"
Cohesion: 0.18
Nodes (4): QualityLogic, SegLogic, PlaybackLogicTest, SegLogicTest

### Community 107 - "FocusRequester"
Cohesion: 0.12
Nodes (11): FavFocus, followFav(), AppNav, ContentFocus, ContentMemory, HomeFlags, LastFocus, NavState (+3 more)

### Community 108 - "ViewSettings.kt"
Cohesion: 0.40
Nodes (15): ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab(), Img() (+7 more)

### Community 111 - "Main.kt"
Cohesion: 0.09
Nodes (5): PT, ToastHost(), TrackWindowSize(), DesktopBack, Entry

### Community 114 - "CategoriesScreen"
Cohesion: 0.26
Nodes (9): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+1 more)

### Community 115 - "PlayerButtonsLogic"
Cohesion: 0.19
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 119 - "Service"
Cohesion: 0.17
Nodes (3): RecordService, Service, IBinder

### Community 122 - "MatchLogic"
Cohesion: 0.24
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 124 - "SportMatch"
Cohesion: 0.07
Nodes (25): Net, J, SportLeaders, Category, Leader, SportPlayer, Detail, SportStandings (+17 more)

### Community 126 - "MediaItem"
Cohesion: 0.12
Nodes (6): MediaItem, Builder, LocalConfiguration, SubtitleConfiguration, Builder, Builder

### Community 128 - "HostFailover"
Cohesion: 0.11
Nodes (5): HostFailover, DataSourceWrapper, Factory, Health, Interceptor

### Community 129 - "Panel"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 131 - "HomeCountryShortcut"
Cohesion: 0.32
Nodes (3): HomeCountryShortcut, HomeCountryShortcutLogic, HomeCountryShortcutLogicTest

### Community 133 - "PillButton"
Cohesion: 0.16
Nodes (22): DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), LiveBufferSection(), RecordingsList(), DnsSection() (+14 more)

### Community 134 - ".start"
Cohesion: 0.12
Nodes (3): Xmltv, LiveSettings, PlaylistMode

### Community 135 - "SearchRow"
Cohesion: 0.31
Nodes (6): KbKey(), MiniChip(), SearchAllTile(), SearchKeyboard(), SearchRow(), SearchRowHeader()

### Community 136 - ".detect"
Cohesion: 0.30
Nodes (5): NewEpisodeLogic, Notice, Result, Show, NewEpisodeLogicTest

### Community 137 - "Parameters"
Cohesion: 0.20
Nodes (3): LiveBundleExceptions, Parameters, Builder

### Community 138 - "HttpDataSource"
Cohesion: 0.11
Nodes (7): IptvLoadErrorPolicy, HttpDataSource, HttpDataSourceException, InvalidResponseCodeException, DefaultLoadErrorHandlingPolicy, LoadErrorHandlingPolicy, LoadErrorInfo

### Community 139 - "Mem"
Cohesion: 0.10
Nodes (4): ImportFiles, CrashLog, Mem, Coil

### Community 140 - "Insets.kt"
Cohesion: 0.19
Nodes (4): WindowInsets, WindowInsetsCompat, Type, WindowInsetsControllerCompat

### Community 141 - "DefaultLoadControl"
Cohesion: 0.22
Nodes (3): Builder, DefaultLoadControl, Builder

### Community 144 - "TransferSection"
Cohesion: 0.29
Nodes (4): RemoteOverlay(), QrImage(), QrWithLabel(), TransferSection()

### Community 148 - "QrCode.kt"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 151 - "AvSyncLogic"
Cohesion: 0.13
Nodes (5): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test

### Community 152 - "BrowseScreen"
Cohesion: 0.10
Nodes (20): BrowseKey, BrowseScreen(), CinemaView(), Facets, facetsOf(), filterAndSort(), FocusCounter(), sortedByCached() (+12 more)

### Community 153 - "XtreamExpiryLogic"
Cohesion: 0.21
Nodes (8): XtreamExpiryLogic, Cache, Expiry, State, ACTIVE, EXPIRED, UNKNOWN, UNLIMITED

### Community 154 - "ConnectivityManager"
Cohesion: 0.24
Nodes (4): unusedIntentRef(), ConnectivityManager, NetworkCallback, Network

### Community 156 - "Item"
Cohesion: 0.06
Nodes (49): AppIcon(), Billboard, BillboardBackdrop(), billboardFocus(), BillboardInfo(), Kicker(), PersonScreen(), Badge() (+41 more)

### Community 159 - "JsonToken"
Cohesion: 0.10
Nodes (12): TempCounter, JsonToken, BEGIN_ARRAY, BEGIN_OBJECT, BOOLEAN, END_ARRAY, END_DOCUMENT, END_OBJECT (+4 more)

### Community 174 - "Misc.kt"
Cohesion: 0.31
Nodes (5): SoftAudio, AudioRendererEventListener, AudioSink, DefaultAudioSink, Builder

### Community 177 - ".handle"
Cohesion: 0.13
Nodes (4): RemoteHub, Play, RemoteLogic, RemoteLogicTest

### Community 178 - "buildRows"
Cohesion: 0.31
Nodes (5): BoomerLogic, BRow, BTile, buildRows(), vodRow()

### Community 181 - "FIcon"
Cohesion: 0.22
Nodes (9): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+1 more)

### Community 182 - "LiteStream macOS checkout"
Cohesion: 0.50
Nodes (3): Build on macOS, LiteStream macOS checkout, Status

### Community 183 - "ComponentActivity"
Cohesion: 0.14
Nodes (4): MainActivity, findActivity(), MainActivity, ComponentActivity

### Community 186 - "LiteStream macOS v9 candidate — 2026-12-26"
Cohesion: 0.40
Nodes (4): Build and validation on an unrestricted Mac, LiteStream macOS v9 candidate — 2026-12-26, Scope and evidence, Verification

### Community 189 - "Live.kt"
Cohesion: 0.09
Nodes (9): BootReceiver, ReminderReceiver, Notification, Builder, NotificationChannel, NotificationManager, BroadcastReceiver, Manifest (+1 more)

### Community 190 - "Kind"
Cohesion: 0.50
Nodes (4): Kind, LIVE, MOVIE, SERIES

### Community 191 - "Keys.kt"
Cohesion: 0.61
Nodes (4): favKeys(), LongOk, longOkKeys(), menuKeys()

### Community 193 - "Reason"
Cohesion: 0.33
Nodes (6): Reason, GOOGLE, NETWORK, NOT_CONNECTED, NOT_FOUND, TOO_BIG

### Community 196 - "Kind"
Cohesion: 0.25
Nodes (8): Kind, CONTAINER, DECODER, FORMAT, HTTP, NETWORK, TIMEOUT, UNKNOWN

### Community 200 - "ResumeLogic"
Cohesion: 0.26
Nodes (3): ResumeLogic, EpPos, EpProgress

### Community 203 - "Local"
Cohesion: 0.50
Nodes (4): Local, FAILED, NONE, OK

### Community 204 - "SignIn"
Cohesion: 0.40
Nodes (5): SignIn, CONNECTED, DENIED, EXPIRED, FAILED

### Community 205 - "VoiceSearch.kt"
Cohesion: 0.28
Nodes (3): VoiceSearch, RecognizerIntent, SpeechRecognizer

### Community 206 - "PrivateCats"
Cohesion: 0.10
Nodes (6): ParentalLogic, PrivateCats, Snap, privateToggle(), PrivateLogic, ParentalLogicTest

### Community 212 - "doctor.sh"
Cohesion: 0.70
Nodes (4): fail(), ok(), doctor.sh script, warn()

### Community 213 - "env.sh"
Cohesion: 0.60
Nodes (4): find_java_home(), java_major(), env.sh script, use_java()

### Community 220 - "check.sh"
Cohesion: 0.40
Nodes (3): check.sh script, summarize(), build-release.sh script

### Community 222 - "PlayerControls.kt"
Cohesion: 0.17
Nodes (10): DesignPreview, FitCalibration(), fillMaxWidth(), HeaderFocus, HomeEdit, BackdropFade, RemoteUi, androidx_size() (+2 more)

### Community 350 - "LiteStream macOS finalization status"
Cohesion: 0.50
Nodes (3): Implemented, LiteStream macOS finalization status, Required verification on macOS

## Knowledge Gaps
- **182 isolated node(s):** `ARCHIVE`, `ASPECT`, `AVDELAY`, `CLOCK`, `EPISODES` (+177 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 859 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **193 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Context` connect `Context` to `PlaylistStore`, `getvalue`, `LiveTab`, `SubSearchLogic`, `Meta.kt`, `AppContent`, `.prefs`, `main`, `PlayerScreen.kt`, `Intent`, `Uri`, `ExoPlayer`, `Catchup`, `BlockLayoutPage`, `SportTab`, `AppDns`, `LiveControls`, `Boomer.kt`, `SportUi.kt`, `MediaProbe.kt`, `PlaylistExpiry.kt`, `LiveTab`, `PlaylistExpiry`, `StalkerApi`, `DriveSync`, `Activity`, `ProviderLogic`, `LiveSync`, `Sport24Logic`, `DesktopContext`, `AppVpn`, `.schedule`, `Text`, `Handler`, `MetaRepo`, `TrackGroup`, `AppUpdate`, `Backup`, `.page`, `Credits.kt`, `TlsFallback`, `Recorder`, `.parse`, `.handle`, `PackageManager`, `BoomerPage`, `CountryBrowseScreen`, `dpx`, `DataSpec`, `FocusRequester`, `ViewSettings.kt`, `IgnoredGroups`, `PlayerButtonsLogic`, `HostFailover`, `HomeCountryShortcut`, `IdAlias`, `PillButton`, `.start`, `Parameters`, `Mem`, `AppVpn`, `TransferSection`, `.init`, `.run`, `AvSyncLogic`, `ConnectivityManager`, `BrowseLangPrefs`, `Item`, `DefaultHttpDataSource`, `Library`, `.check`, `.load`, `.init`, `StalkerMore`, `Misc.kt`, `ImportedLists`, `.handle`, `ComponentActivity`, `Live.kt`, `Live.kt`, `ResumeLogic`, `VoiceSearch.kt`, `PrivateCats`, `PlayerControls.kt`?**
  _High betweenness centrality (0.422) - this node is a cross-community bridge._
- **Are the 11 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 11 INFERRED edges - model-reasoned connections that need verification._
- **What connects `ARCHIVE`, `ASPECT`, `AVDELAY` to the rest of the system?**
  _182 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `PlaylistStore` be split into smaller, more focused modules?**
  _Cohesion score 0.05867620751341682 - nodes in this community are weakly interconnected._
- **Why does `Item` connect `LiveTab` to `PlaylistStore`, `HomeCountryShortcut`, `Context`, `.start`, `SearchRow`, `SportData`, `AppContent`, `PlayerScreen.kt`, `CoreLogicTest`, `.run`, `.isLazy`, `Catchup`, `BrowseScreen`, `BrowseLangPrefs`, `Item`, `SportTab`, `Library`, `SearchIndex`, `.load`, `StalkerMore`, `LiveTab`, `.bundle`, `StalkerApi`, `Episode`, `ImportedLists`, `.parseLines`, `buildRows`, `ProviderLogic`, `Sport24Logic`, `Text`, `Kind`, `MetaRepo`, `PlaylistCacheIO`, `ListImportLogic`, `XtreamApi`, `LoadLogic`, `.page`, `PrivateCats`, `Ref`, `Recorder`, `PlayerControls.kt`, `CountryBrowseScreen`, `dpx`, `Test`, `IgnoredGroups`, `CategoriesScreen`, `LibMatch`, `Round25Test`?**
  _High betweenness centrality (0.118) - this node is a cross-community bridge._
- **Are the 203 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 203 INFERRED edges - model-reasoned connections that need verification._
- **Should `getvalue` be split into smaller, more focused modules?**
  _Cohesion score 0.05546218487394958 - nodes in this community are weakly interconnected._