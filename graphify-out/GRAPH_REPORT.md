# Graph Report - v9-work  (2026-12-26)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 5840 nodes · 18416 edges · 336 communities (146 shown, 190 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 1354 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1437cb63`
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
- PlayerScreen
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
- .sp
- Boomer.kt
- PlayerEngine
- SearchScreen
- MediaProbe.kt
- PlayerLogic.kt
- PlaylistExpiry.kt
- Acct
- Item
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
- .objs
- .onPlayerError
- Sport24Logic
- DesktopContext
- AppVpn
- PTechOverlay
- .schedule
- Row
- SharedPreferences
- CountryBrowseScreen
- JsonReader
- MetaRepo
- TrackGroup
- StalkerLink
- SportHub
- DriveLogic
- Test
- AppUpdate
- Backup
- SyncLogic
- CalmLogicTest
- PlaylistCacheIO
- ListImportLogic
- rememberLauncherForActivityResult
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
- BrandMark
- .handle
- PackageManager
- StreamProbeLogic
- JvmStatic
- HostFailoverLogicTest
- AppIcons.kt
- Window
- BoomerPage
- CountryFilterScreen
- EpgCacheLogic
- Text
- XtreamApi.kt
- PIcon
- Color
- Test
- DataSpec
- LangTagLogic
- Test
- Calm
- .filterSources
- FocusRequester
- ViewSettings.kt
- .project
- CatOrderLogicTest
- Main.kt
- .secondaryIndices
- IgnoredGroups
- CategoriesScreen
- PlayerButtonsLogic
- StalkerCategoryTest
- ScreenAwake.kt
- PlaylistMode
- Service
- Kind
- LibMatch
- MatchLogic
- stream/Secrets.kt
- SportMatch
- CastRow
- MediaItem
- .move
- HostFailover
- Panel
- EngineListener
- SportTable
- LruCache
- PillButton
- Xmltv
- .detect
- Parameters
- HttpDataSource
- Mem
- Insets.kt
- DefaultLoadControl
- Test
- GroupSearchTest
- .fontFamily
- .init
- .run
- .isLazy
- QrCode.kt
- Test
- NewEpisodes
- AvSyncLogic
- Composable
- XtreamExpiryLogic
- ConnectivityManager
- BrowseLangPrefs
- Item
- .parse
- .canReplace
- JsonToken
- DefaultHttpDataSource
- MainActivity
- .currentName
- .move
- .init
- .shouldReloadAfterAddClosed
- BrowseScreen
- Round22Test
- Test
- .withTimeouts
- KeyCompat
- .box
- .newPullParser
- Misc.kt
- Res.kt
- .target
- .handle
- buildRows
- .fetch
- TimeIndex
- FIcon
- LiteStream macOS checkout
- ComponentActivity
- androidx_size
- .shouldShow
- LiteStream macOS v9 candidate — 2026-12-26
- Test
- Live.kt
- Live.kt
- Kind
- Keys.kt
- LinePump
- Reason
- DesignPreview
- Test
- Kind
- ScreenAwake.kt
- buildDisplayVersion
- HomeLayoutDefaultsTest.kt
- ResumeLogic
- Test
- SignIn
- VoiceSearch.kt
- urlencoder
- BgWorkLogicTest.kt
- St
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
1. `Context` - 781 edges
2. `Item` - 249 edges
3. `Text()` - 218 edges
4. `PlaylistStore` - 126 edges
5. `SportData` - 121 edges
6. `PlayerScreen()` - 118 edges
7. `dpx()` - 106 edges
8. `spx()` - 85 edges
9. `Intent` - 84 edges
10. `LiveTab()` - 83 edges

## Surprising Connections (you probably didn't know these)
- `AppContent()` --calls--> `BrowseState`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/BrowseScreen.kt
- `dir()` --references--> `Context`  [EXTRACTED]
  app/src/main/java/com/ipvio/stream/Credits.kt → mac/shim-jvm/android/content/Context.kt
- `AppContent()` --calls--> `AddPlaylistScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt
- `AppContent()` --calls--> `CategoriesScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/CategoriesScreen.kt
- `AppContent()` --calls--> `KeepScreenOn()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/ScreenAwake.kt

## Import Cycles
- None detected.

## Communities (336 total, 190 thin omitted)

### Community 0 - "PlaylistStore"
Cohesion: 0.05
Nodes (16): AddPlaylistScreen(), DemoMode, LivePlaylistActions(), CountingOut, CountingStream, PL, PlaylistStore, AskAgain (+8 more)

### Community 1 - "getvalue"
Cohesion: 0.05
Nodes (8): ArtImage(), PlaylistSelectionTransfer, FastGzip, Langs, SubStyle, Handler, Looper, C

### Community 2 - "Billboard.kt"
Cohesion: 0.11
Nodes (5): Billboard, PivotSpec, fitScreenInset(), fitScreenInset(), Bundle

### Community 3 - "Context"
Cohesion: 0.04
Nodes (14): ExistingInstalls, General, Area, ImportFiles, LiteStyles, LiveSettings, appVersion(), VariantPref (+6 more)

### Community 4 - "LiveTab"
Cohesion: 0.05
Nodes (29): EpgEntry, ChannelSearch, dayLabel(), Epg, epgZone(), fmt(), hhmm(), EpgFull (+21 more)

### Community 5 - "HomeParts.kt"
Cohesion: 0.05
Nodes (9): FilterIcon(), CardGrid, cardGrid(), HeroCache, HomeReturn, HomeVer, SearchState, MetaBadge() (+1 more)

### Community 6 - "PhoneImport"
Cohesion: 0.05
Nodes (11): PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImport, ProviderImportLogic (+3 more)

### Community 7 - "SubSearchLogic"
Cohesion: 0.06
Nodes (10): Config, KeyCheck, SubSearch, Result, Sub, SubSearchLogic, Hit, Query (+2 more)

### Community 10 - "Player"
Cohesion: 0.05
Nodes (17): Listener, secondStreamTip(), channelLabel(), langLabel(), Listener, collectTracks(), httpStatusOf(), trackLabel() (+9 more)

### Community 11 - "SportData"
Cohesion: 0.10
Nodes (17): SportData, Entrant, Game, League, Sport, Team, featured(), HubMemory (+9 more)

### Community 12 - "AppContent"
Cohesion: 0.12
Nodes (6): BrowseReq, CatMemory, AppContent(), PlaylistRefresh, QualityStore, AppContent()

### Community 13 - "PlayerScreen"
Cohesion: 0.06
Nodes (10): favMoveActions(), PrivateCats, privateToggle(), TrackSettingsSection(), AppSettings, Entry, History, Library (+2 more)

### Community 14 - "main"
Cohesion: 0.09
Nodes (8): App(), Parental, PinGuard, Profile, ProfilePicker(), Profiles, App(), main()

### Community 15 - "PlayerScreen.kt"
Cohesion: 0.06
Nodes (14): FavFocus, followFav(), applyStyle(), digitOf(), FrameEngine, VideoFrameView(), LocalView, AndroidView() (+6 more)

### Community 16 - "Intent"
Cohesion: 0.05
Nodes (10): ActivityResult, StartActivityForResult, unusedIntentRef(), ComponentName, Intent, VpnService, DemoService, JsonChecks (+2 more)

### Community 17 - "CoreLogicTest"
Cohesion: 0.06
Nodes (11): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+3 more)

### Community 18 - "Log"
Cohesion: 0.06
Nodes (13): LiveSync, Channel, Kind, FILE, RECENT, SET, WATCH, Plan (+5 more)

### Community 19 - "Uri"
Cohesion: 0.09
Nodes (7): fileUrl(), TapDataSource, fileUrl(), ContentResolver, Uri, ContextCompat, FileProvider

### Community 21 - "ExoPlayer"
Cohesion: 0.08
Nodes (4): LiveTimeshift, openStream(), LiveTimeshift, ExoPlayer

### Community 22 - "Catchup"
Cohesion: 0.09
Nodes (8): Catchup, Saved, CatchupInfo, CatchupLogic, XtreamLive, ParsedPlaylist, RestartActivity, CatchupLogicTest

### Community 23 - "BlockLayoutPage"
Cohesion: 0.21
Nodes (7): BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, HomeLayoutPage(), LayoutBlock

### Community 24 - "AIcon"
Cohesion: 0.04
Nodes (49): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+41 more)

### Community 25 - "Spec"
Cohesion: 0.11
Nodes (7): PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, PlaylistRefreshLogicTest, SettingsLogicTest

### Community 27 - "SportTab"
Cohesion: 0.10
Nodes (16): MiniGame(), MiniTeam(), ScoreOverlayDialog(), SportAlertHost(), SportAlerts, Alert, Snap, SportFavs (+8 more)

### Community 28 - "AppDns"
Cohesion: 0.09
Nodes (4): AppDns, DnsLogic, Answer, DnsLogicTest

### Community 29 - ".translate"
Cohesion: 0.05
Nodes (10): loadWishboxTexts(), I18nCore, Pat, IdAlias, IdAliasLogic, Alias, DictConsistencyTest, I18nCoreTest (+2 more)

### Community 30 - ".sp"
Cohesion: 0.06
Nodes (15): BrowsePrefs, CatPrefs, CountryBrowseOrder, CountryFilterStore, LangFilter, LiveQuality, LiveMemory, GuidePrefs (+7 more)

### Community 31 - "Boomer.kt"
Cohesion: 0.12
Nodes (8): DetailFocus, LiveSource, RowDims, GuideBack, SettingsNav, BackHandler(), LocalConfiguration, LocalContext

### Community 32 - "PlayerEngine"
Cohesion: 0.08
Nodes (9): EngineFactory, EngineTrack, OpenOptions, PlayerEngine, TrackKind, AUDIO, TEXT, VIDEO (+1 more)

### Community 33 - "SearchScreen"
Cohesion: 0.07
Nodes (14): SearchIndex, WordSuggest, KbKey(), MiniChip(), SearchAllTile(), SearchCache, SearchKeyboard(), SearchRow() (+6 more)

### Community 34 - "MediaProbe.kt"
Cohesion: 0.11
Nodes (7): MediaProbe, ProbeLine(), MediaProbeLogic, Audio, Info, Track, Log

### Community 35 - "PlayerLogic.kt"
Cohesion: 0.10
Nodes (16): PEndsAt(), cleanEpg(), endClockSec(), fmtDelta(), fmtShort(), fmtTime(), isPermanentHttp(), PlaybackErrorCodes (+8 more)

### Community 36 - "PlaylistExpiry.kt"
Cohesion: 0.08
Nodes (24): PlaylistExpiryWorker, Updater, UpdateWorker, Constraints, Builder, CoroutineWorker, ExistingPeriodicWorkPolicy, CANCEL_AND_REENQUEUE (+16 more)

### Community 37 - "Acct"
Cohesion: 0.18
Nodes (4): XtreamApi, XtreamLogic, Acct, Series

### Community 38 - "Item"
Cohesion: 0.04
Nodes (40): AreaSource, billboardFocus(), BoomerData, ofSource(), seasonsText(), LiveChannelOrderLogic, Move, LiveGenre (+32 more)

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
Cohesion: 0.12
Nodes (11): ArchiveRef, Episode, EpisodeTable, pickVariant(), PlaylistScan, StringPool, Variant, EpRow (+3 more)

### Community 44 - "UpdateCardHost"
Cohesion: 0.10
Nodes (14): UpdateCardHost(), UpdateCardLogic, Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE (+6 more)

### Community 45 - "Sidebar"
Cohesion: 0.17
Nodes (13): enterTo(), HeaderBar(), HeaderTab, NavTab(), RoundHeaderButton(), SearchPill(), TextHeaderButton(), ViewButton() (+5 more)

### Community 46 - "Composable"
Cohesion: 0.09
Nodes (31): pipModifier(), SecondStream(), IntroDb, Seg, exitTo(), DetailReturn, ClockSample(), ClockText() (+23 more)

### Community 47 - "DriveSync"
Cohesion: 0.21
Nodes (4): DriveSync, DeviceCode, DriveException, Remote

### Community 48 - ".parseLines"
Cohesion: 0.15
Nodes (7): M3uParser, Entry, EpRaw, Kinded, LangOf, SeriesAcc, Stats

### Community 49 - "Activity"
Cohesion: 0.10
Nodes (3): Activity, ContextWrapper, AssetManager

### Community 50 - "ProviderLogic"
Cohesion: 0.14
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 51 - "LiveTap"
Cohesion: 0.10
Nodes (3): LiveTap, LiveTaps, TapLogic

### Community 52 - ".objs"
Cohesion: 0.22
Nodes (6): J, SportLeaders, Category, Leader, SportPlayer, Detail

### Community 53 - ".onPlayerError"
Cohesion: 0.06
Nodes (10): LiveRecoverLogic, DeadLinkLogic, QualityLogic, SegLogic, StallLogic, TrackLogic, Runnable, LiveRecoverLogicTest (+2 more)

### Community 54 - "Sport24Logic"
Cohesion: 0.14
Nodes (6): Sport24Guide, State, Sport24Logic, Pool, Row, Sport24LogicTest

### Community 55 - "DesktopContext"
Cohesion: 0.11
Nodes (7): ClipboardManager, ClipData, Item, AudioManager, VideoCapabilities, DesktopApp, DesktopContext

### Community 56 - "AppVpn"
Cohesion: 0.12
Nodes (8): AppVpn, St, CONNECTING, ERROR, OFF, ON, VpnLogic, VpnLogicTest

### Community 57 - "PTechOverlay"
Cohesion: 0.14
Nodes (5): codecName(), PTechOverlay(), BufferLogic, TechText, Round17Test

### Community 58 - ".schedule"
Cohesion: 0.09
Nodes (8): ChannelLists, Reminders, ChannelListLogic, ChList, Reminder, ReminderLogic, ReminderSettingsSection(), LiveLogicTest

### Community 59 - "Row"
Cohesion: 0.15
Nodes (16): BackupFields(), backupList(), HostHealthLine(), PhoneCard(), ProviderChoiceDialog(), ProviderConfirmDialog(), Step(), BoomerChips() (+8 more)

### Community 60 - "SharedPreferences"
Cohesion: 0.13
Nodes (3): FileSharedPreferences, SharedPreferences, OnSharedPreferenceChangeListener

### Community 61 - "CountryBrowseScreen"
Cohesion: 0.22
Nodes (13): BrowseCountry, BrowseGroup, BrowseHint(), BrowseRow(), countryAction(), countryActions(), CountryBrowseScreen(), countryLabel() (+5 more)

### Community 63 - "MetaRepo"
Cohesion: 0.22
Nodes (3): rememberFullMeta(), Meta, MetaRepo

### Community 64 - "TrackGroup"
Cohesion: 0.08
Nodes (14): ColorInfo, Format, TrackGroup, Group, TrackSelectionOverride, TrackSelectionParameters, TrackState, MediaSource (+6 more)

### Community 65 - "StalkerLink"
Cohesion: 0.15
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 66 - "SportHub"
Cohesion: 0.11
Nodes (31): Sport24Tab(), buildOverview(), current(), FeaturedPanel(), groupedGames(), HubCtx, HubLive(), HubOverview() (+23 more)

### Community 67 - "DriveLogic"
Cohesion: 0.14
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 68 - "Test"
Cohesion: 0.18
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 71 - "SyncLogic"
Cohesion: 0.15
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 73 - "PlaylistCacheIO"
Cohesion: 0.16
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 74 - "ListImportLogic"
Cohesion: 0.07
Nodes (11): ListImportLogic, Row, Status, WATCHED, WATCHLIST, ImportedLists, ListImportApply, LiveBundleLogic (+3 more)

### Community 75 - "rememberLauncherForActivityResult"
Cohesion: 0.15
Nodes (8): rememberLocalNetworkAccess(), ManagedActivityResultLauncher, rememberLauncherForActivityResult(), ActivityResultContract, ActivityResultContracts, CreateDocument, OpenDocument, RequestPermission

### Community 76 - "LoadLogic"
Cohesion: 0.09
Nodes (5): LoadLogic, PartInfo, Pending, ParseStop, LoadLogicTest

### Community 77 - ".page"
Cohesion: 0.09
Nodes (10): DualPrefs, MobilePrefs, DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, CatchupSection(), DeadLinksSection() (+2 more)

### Community 78 - "Credits.kt"
Cohesion: 0.28
Nodes (11): Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person, refOf() (+3 more)

### Community 82 - "Ref"
Cohesion: 0.23
Nodes (5): Cand, PersonInfo, CastLogic, Ref, CreditsLogicTest

### Community 83 - "TlsFallback"
Cohesion: 0.15
Nodes (7): TlsConsentDialog(), TlsFallback, TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 84 - "LangSelect"
Cohesion: 0.15
Nodes (12): countryName(), filterCountryLabel(), LangIntro(), LangPicker(), LangSelect(), LangTile(), mb(), PlaylistLoadingOverlay() (+4 more)

### Community 85 - "Recorder"
Cohesion: 0.21
Nodes (5): LiveBufferSection(), RecordingsList(), Recorder, Rec, RecFile

### Community 86 - "BrandMark"
Cohesion: 0.15
Nodes (6): BrandMark(), painterResource(), Font(), R, drawable, font

### Community 88 - "PackageManager"
Cohesion: 0.12
Nodes (9): UpdateVerify, Signers, ActivityInfo, PackageInfo, PackageManager, NameNotFoundException, ServiceInfo, Signature (+1 more)

### Community 89 - "StreamProbeLogic"
Cohesion: 0.18
Nodes (4): StreamProbe, StreamProbeLogic, Result, StreamProbeLogicTest

### Community 90 - "JvmStatic"
Cohesion: 0.22
Nodes (3): BgWork, LowPriorityDispatcher, Process

### Community 91 - "HostFailoverLogicTest"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 92 - "AppIcons.kt"
Cohesion: 0.18
Nodes (11): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+3 more)

### Community 93 - "Window"
Cohesion: 0.16
Nodes (8): Point, Display, Mode, KeyEvent, Window, WindowManager, LayoutParams, WindowSize

### Community 94 - "BoomerPage"
Cohesion: 0.24
Nodes (3): Boomer, BoomerBuilder(), BoomerPage()

### Community 95 - "CountryFilterScreen"
Cohesion: 0.23
Nodes (6): CountryFilterLogic, CountryFilterScreen(), FilterHint(), FilterPane(), FilterPreviewRow(), FilterRow()

### Community 96 - "EpgCacheLogic"
Cohesion: 0.27
Nodes (6): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE

### Community 97 - "Text"
Cohesion: 0.07
Nodes (64): BoomerHome(), BoomerPicker(), BoomerPlayerOverlay(), BoomerPreview(), BoomerTile(), PickRow(), Design, dpx() (+56 more)

### Community 99 - "PIcon"
Cohesion: 0.10
Nodes (21): PIcon, Aspect, AudioSubs, Channels, Check, Chevron, Close, Episodes (+13 more)

### Community 100 - "Color"
Cohesion: 0.18
Nodes (12): tileArt(), drawPIcon(), fillShape(), ln(), PlayerIcon(), starPath(), strokeShape(), catColors() (+4 more)

### Community 101 - "Test"
Cohesion: 0.14
Nodes (5): PlaylistError, PlaylistLogic, PlaylistLogicTest, Runde14ListTest, TitleTextTest

### Community 102 - "DataSpec"
Cohesion: 0.07
Nodes (12): Diag, TapAwareDataSource, Factory, TapAwareDataSource, Factory, TapDataSource, BaseDataSource, DataSource (+4 more)

### Community 104 - "Test"
Cohesion: 0.10
Nodes (5): EpTitles, MultiLogic, ImportUrlTest, MultiLogicTest, TapLogicTest

### Community 107 - "FocusRequester"
Cohesion: 0.18
Nodes (9): AppNav, ContentFocus, ContentMemory, HomeFlags, LastFocus, NavState, restoreFocus(), RowStates (+1 more)

### Community 108 - "ViewSettings.kt"
Cohesion: 0.39
Nodes (16): Hint(), ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab() (+8 more)

### Community 111 - "Main.kt"
Cohesion: 0.09
Nodes (5): PT, ToastHost(), TrackWindowSize(), DesktopBack, Entry

### Community 114 - "CategoriesScreen"
Cohesion: 0.29
Nodes (9): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+1 more)

### Community 115 - "PlayerButtonsLogic"
Cohesion: 0.19
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 119 - "Service"
Cohesion: 0.17
Nodes (3): RecordService, Service, IBinder

### Community 120 - "Kind"
Cohesion: 0.22
Nodes (9): Kind, CONNECTION, DNS, HLS, HTTP, INVALID_ADDRESS, RESPONDS, TIMEOUT (+1 more)

### Community 122 - "MatchLogic"
Cohesion: 0.24
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 123 - "stream/Secrets.kt"
Cohesion: 0.09
Nodes (3): Secrets, Secrets, Base64

### Community 124 - "SportMatch"
Cohesion: 0.26
Nodes (10): columns(), SportMatch, Block, Detail, Ev, Form, H2H, Player (+2 more)

### Community 125 - "CastRow"
Cohesion: 0.39
Nodes (3): CastRow(), PersonCard(), SimilarRow()

### Community 126 - "MediaItem"
Cohesion: 0.12
Nodes (6): MediaItem, Builder, LocalConfiguration, SubtitleConfiguration, Builder, Builder

### Community 128 - "HostFailover"
Cohesion: 0.14
Nodes (5): HostFailover, DataSourceWrapper, Factory, Health, Interceptor

### Community 129 - "Panel"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 133 - "PillButton"
Cohesion: 0.12
Nodes (17): PillButton(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), ListImportPage(), DnsSection() (+9 more)

### Community 136 - ".detect"
Cohesion: 0.30
Nodes (5): NewEpisodeLogic, Notice, Result, Show, NewEpisodeLogicTest

### Community 137 - "Parameters"
Cohesion: 0.18
Nodes (3): LiveBundleExceptions, Parameters, Builder

### Community 138 - "HttpDataSource"
Cohesion: 0.11
Nodes (7): IptvLoadErrorPolicy, HttpDataSource, HttpDataSourceException, InvalidResponseCodeException, DefaultLoadErrorHandlingPolicy, LoadErrorHandlingPolicy, LoadErrorInfo

### Community 139 - "Mem"
Cohesion: 0.13
Nodes (3): CrashLog, Mem, Coil

### Community 140 - "Insets.kt"
Cohesion: 0.19
Nodes (4): WindowInsets, WindowInsetsCompat, Type, WindowInsetsControllerCompat

### Community 141 - "DefaultLoadControl"
Cohesion: 0.24
Nodes (3): Builder, DefaultLoadControl, Builder

### Community 147 - ".isLazy"
Cohesion: 0.19
Nodes (4): DetailScreen(), LazySeries, Hit, Round21Test

### Community 148 - "QrCode.kt"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 151 - "AvSyncLogic"
Cohesion: 0.09
Nodes (7): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test, ForwardingRenderer, Renderer

### Community 152 - "Composable"
Cohesion: 0.38
Nodes (4): focusGlow(), shimmerColor(), SkeletonBox(), Spinner()

### Community 153 - "XtreamExpiryLogic"
Cohesion: 0.20
Nodes (8): XtreamExpiryLogic, Cache, Expiry, State, ACTIVE, EXPIRED, UNKNOWN, UNLIMITED

### Community 154 - "ConnectivityManager"
Cohesion: 0.36
Nodes (4): NetworkCallback, ConnectivityManager, NetworkCallback, Network

### Community 156 - "Item"
Cohesion: 0.06
Nodes (52): AppIcon(), BillboardBackdrop(), BillboardInfo(), Kicker(), PersonScreen(), Badge(), cardPoster(), colorFor() (+44 more)

### Community 159 - "JsonToken"
Cohesion: 0.15
Nodes (11): JsonToken, BEGIN_ARRAY, BEGIN_OBJECT, BOOLEAN, END_ARRAY, END_DOCUMENT, END_OBJECT, NAME (+3 more)

### Community 166 - "BrowseScreen"
Cohesion: 0.11
Nodes (14): BrowseKey, BrowseScreen(), BrowseState, CinemaView(), Facets, facetsOf(), filterAndSort(), FocusCounter() (+6 more)

### Community 174 - "Misc.kt"
Cohesion: 0.15
Nodes (9): SoftAudio, AudioRendererEventListener, AudioSink, DefaultAudioSink, Builder, DecoderCounters, DefaultRenderersFactory, ExoPlaybackException (+1 more)

### Community 175 - "Res.kt"
Cohesion: 0.24
Nodes (4): Configuration, DisplayMetrics, getSystem(), LocaleList

### Community 177 - ".handle"
Cohesion: 0.14
Nodes (4): RemoteHub, Play, RemoteLogic, RemoteLogicTest

### Community 178 - "buildRows"
Cohesion: 0.31
Nodes (5): BoomerLogic, BRow, BTile, buildRows(), vodRow()

### Community 179 - ".fetch"
Cohesion: 0.80
Nodes (4): SportTeamData, Detail, Person, StatGroup

### Community 181 - "FIcon"
Cohesion: 0.22
Nodes (9): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+1 more)

### Community 182 - "LiteStream macOS checkout"
Cohesion: 0.50
Nodes (3): Build on macOS, LiteStream macOS checkout, Status

### Community 183 - "ComponentActivity"
Cohesion: 0.31
Nodes (3): findActivity(), MainActivity, ComponentActivity

### Community 186 - "LiteStream macOS v9 candidate — 2026-12-26"
Cohesion: 0.40
Nodes (4): Build and validation on an unrestricted Mac, LiteStream macOS v9 candidate — 2026-12-26, Scope and evidence, Verification

### Community 188 - "Live.kt"
Cohesion: 0.14
Nodes (3): AlarmManager, Builder, PendingIntent

### Community 189 - "Live.kt"
Cohesion: 0.10
Nodes (12): BootReceiver, ReminderReceiver, Notification, NotificationChannel, NotificationManager, BroadcastReceiver, Manifest, permission (+4 more)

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

### Community 197 - "ScreenAwake.kt"
Cohesion: 0.26
Nodes (3): AwakeLogic, AwakeTags, AwakeLogicTest

### Community 200 - "ResumeLogic"
Cohesion: 0.26
Nodes (3): ResumeLogic, EpPos, EpProgress

### Community 204 - "SignIn"
Cohesion: 0.40
Nodes (5): SignIn, CONNECTED, DENIED, EXPIRED, FAILED

### Community 205 - "VoiceSearch.kt"
Cohesion: 0.28
Nodes (3): VoiceSearch, RecognizerIntent, SpeechRecognizer

### Community 206 - "urlencoder"
Cohesion: 0.06
Nodes (7): HomeCountryShortcut, HomeCountryShortcutLogic, HomeCountryShortcuts, ParentalLogic, PrivateLogic, HomeCountryShortcutLogicTest, ParentalLogicTest

### Community 211 - "St"
Cohesion: 0.40
Nodes (5): St, CONNECTING, ERROR, OFF, ON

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
Cohesion: 0.19
Nodes (7): fillMaxWidth(), HeaderFocus, HomeEdit, BackdropFade, RemoteUi, ViewLive, DialogProperties()

### Community 350 - "LiteStream macOS finalization status"
Cohesion: 0.50
Nodes (3): Implemented, LiteStream macOS finalization status, Required verification on macOS

## Knowledge Gaps
- **183 isolated node(s):** `FAILED`, `NONE`, `OK`, `CONNECTION`, `DNS` (+178 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 860 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **190 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Context` connect `Context` to `PlaylistStore`, `getvalue`, `PillButton`, `Xmltv`, `SubSearchLogic`, `Parameters`, `Meta.kt`, `Mem`, `AppContent`, `PlayerScreen`, `main`, `PlayerScreen.kt`, `Intent`, `.init`, `Log`, `.isLazy`, `.run`, `ExoPlayer`, `Catchup`, `BlockLayoutPage`, `NewEpisodes`, `Spec`, `Uri`, `BrowseLangPrefs`, `AppDns`, `Item`, `.sp`, `Boomer.kt`, `.translate`, `SportTab`, `.currentName`, `MediaProbe.kt`, `.init`, `PlaylistExpiry.kt`, `Item`, `BrowseScreen`, `PlaylistExpiry`, `StalkerApi`, `DefaultHttpDataSource`, `PlayerEngine`, `Misc.kt`, `DriveSync`, `.handle`, `ProviderLogic`, `Activity`, `Sport24Logic`, `ComponentActivity`, `AppVpn`, `DesktopContext`, `.schedule`, `Row`, `Live.kt`, `Live.kt`, `MetaRepo`, `TrackGroup`, `SportHub`, `AppUpdate`, `Backup`, `ResumeLogic`, `ListImportLogic`, `.page`, `urlencoder`, `Credits.kt`, `VoiceSearch.kt`, `TlsFallback`, `Recorder`, `.handle`, `PackageManager`, `BoomerPage`, `PlayerControls.kt`, `Text`, `DataSpec`, `ViewSettings.kt`, `IgnoredGroups`, `PlayerButtonsLogic`, `PlaylistMode`?**
  _High betweenness centrality (0.404) - this node is a cross-community bridge._
- **Are the 11 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 11 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FAILED`, `NONE`, `OK` to the rest of the system?**
  _183 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `PlaylistStore` be split into smaller, more focused modules?**
  _Cohesion score 0.049031648559282 - nodes in this community are weakly interconnected._
- **Why does `Item` connect `Item` to `PlaylistStore`, `LiveTab`, `Xmltv`, `AppContent`, `PlayerScreen`, `CoreLogicTest`, `.run`, `.isLazy`, `Catchup`, `NewEpisodes`, `SportTab`, `Item`, `SearchScreen`, `Acct`, `BrowseScreen`, `StalkerApi`, `Episode`, `Composable`, `.parseLines`, `buildRows`, `ProviderLogic`, `Sport24Logic`, `CountryBrowseScreen`, `Kind`, `MetaRepo`, `SportHub`, `PlaylistCacheIO`, `ListImportLogic`, `.page`, `urlencoder`, `Ref`, `Recorder`, `PlayerControls.kt`, `CountryFilterScreen`, `Text`, `.filterSources`, `.project`, `IgnoredGroups`, `CategoriesScreen`, `PlaylistMode`, `LibMatch`, `CastRow`?**
  _High betweenness centrality (0.116) - this node is a cross-community bridge._
- **Are the 203 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 203 INFERRED edges - model-reasoned connections that need verification._
- **Should `getvalue` be split into smaller, more focused modules?**
  _Cohesion score 0.045171339563862926 - nodes in this community are weakly interconnected._