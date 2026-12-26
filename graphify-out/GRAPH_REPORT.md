# Graph Report - v9-work  (2026-12-26)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 5837 nodes · 18411 edges · 338 communities (141 shown, 197 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 1356 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `24b1cc2c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- PlaylistStore
- getvalue
- Billboard.kt
- General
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
- SportUi.kt
- PlayerEngine
- SearchScreen
- MediaProbe.kt
- PlayerLogic.kt
- PlaylistExpiry.kt
- Acct
- SportLogic
- UpdateLogic
- PlaylistExpiry
- StalkerApi
- StalkerLogic
- Episode
- UpdateCardHost
- BrowseScreen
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
- Test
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
- DataSource
- Handler
- PackageManager
- PrivateCats
- SubSearch
- HostFailoverLogicTest
- AppIcons.kt
- SportLogic
- BoomerPage
- CountryFilterScreen
- .isAdult
- Text
- IdAlias
- PIcon
- Color
- Test
- DataSpec
- LangTagLogic
- .merge
- ChList
- .read
- FocusRequester
- ViewSettings.kt
- .project
- CatOrderLogicTest
- Main.kt
- LiveTab
- IgnoredGroups
- CategoriesScreen
- PlayerButtonsLogic
- StalkerCategoryTest
- Config
- .getSharedPreferences
- Service
- Round25Test
- .parse
- MatchLogic
- stream/Secrets.kt
- SportMatch
- AsyncImage
- TrackSelectionParameters
- .move
- HostFailover
- Panel
- EngineListener
- HttpDataSource
- PillButton
- Xmltv
- .parseStream
- .detect
- Parameters
- .getRetryDelayMsFor
- .loadControl
- Insets.kt
- DefaultLoadControl
- Test
- GroupSearchTest
- .bundle
- .init
- .run
- .isLazy
- QrCode.kt
- Test
- DetailReturn
- AvSyncLogic
- .open
- XtreamExpiryLogic
- ConnectivityManager
- .exclude
- Item
- .setSel
- .canReplace
- JsonToken
- DefaultHttpDataSource
- MainActivity
- .currentName
- .move
- .init
- .shouldReloadAfterAddClosed
- StalkerMore
- Round22Test
- Test
- filterAndSort
- KeyCompat
- .box
- .newPullParser
- Misc.kt
- Res.kt
- .target
- .handle
- buildRows
- FavReorder.kt
- TimeIndex
- FIcon
- Log
- ComponentActivity
- .filter
- .shouldShow
- LiteStream macOS v9 candidate — 2026-12-26
- Test
- Live.kt
- Build
- Kind
- Keys.kt
- LinePump
- Reason
- ButtonColors
- Test
- Kind
- ScreenAwake.kt
- buildDisplayVersion
- HomeLayoutDefaultsTest.kt
- ResumeLogic
- Test
- SignIn
- VoiceSearch.kt
- BgWorkLogicTest.kt
- Pulse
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
- `dir()` --references--> `Context`  [EXTRACTED]
  app/src/main/java/com/ipvio/stream/Credits.kt → mac/shim-jvm/android/content/Context.kt
- `AppContent()` --calls--> `BrowseState`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/BrowseScreen.kt
- `AppContent()` --calls--> `AddPlaylistScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt
- `AppContent()` --calls--> `ReminderCard()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/LiveTab.kt
- `AppContent()` --calls--> `CategoriesScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/CategoriesScreen.kt

## Import Cycles
- None detected.

## Communities (338 total, 197 thin omitted)

### Community 0 - "PlaylistStore"
Cohesion: 0.05
Nodes (15): AddPlaylistScreen(), LivePlaylistActions(), CountingOut, CountingStream, PL, PlaylistStore, AskAgain, Built (+7 more)

### Community 1 - "getvalue"
Cohesion: 0.05
Nodes (6): PlaylistSelectionTransfer, FastGzip, Langs, SubStyle, Looper, C

### Community 2 - "Billboard.kt"
Cohesion: 0.10
Nodes (4): Billboard, PivotSpec, fitScreenInset(), fitScreenInset()

### Community 3 - "General"
Cohesion: 0.09
Nodes (3): General, Area, DateFormat

### Community 4 - "LiveTab"
Cohesion: 0.05
Nodes (42): AreaSource, billboardFocus(), BoomerData, ofSource(), EpgEntry, dayLabel(), Epg, epgZone() (+34 more)

### Community 5 - "HomeParts.kt"
Cohesion: 0.05
Nodes (13): FilterIcon(), HeroCache, HomeReturn, HomeVer, SearchState, LiveSource, RowDims, MetaBadge() (+5 more)

### Community 6 - "PhoneImport"
Cohesion: 0.05
Nodes (11): PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImport, ProviderImportLogic (+3 more)

### Community 7 - "SubSearchLogic"
Cohesion: 0.11
Nodes (7): Result, SubSearchLogic, Hit, Query, SdParse, SubSearchPanel(), SubSearchLogicTest

### Community 10 - "Player"
Cohesion: 0.06
Nodes (13): Listener, secondStreamTip(), Listener, collectTracks(), TrackOpt, PlaybackException, Tracks, VideoSize (+5 more)

### Community 11 - "SportData"
Cohesion: 0.11
Nodes (18): SportData, Entrant, Game, League, Sport, Team, buildOverview(), featured() (+10 more)

### Community 12 - "AppContent"
Cohesion: 0.09
Nodes (11): BrowseReq, CatMemory, DetailScreen(), loadWishboxTexts(), LazySeries, Hit, AppContent(), PlaylistRefresh (+3 more)

### Community 13 - "PlayerScreen"
Cohesion: 0.05
Nodes (14): ExistingInstalls, favMoveActions(), appVersion(), AppSettings, Entry, EpProgress, History, Library (+6 more)

### Community 14 - "main"
Cohesion: 0.06
Nodes (13): CountryBrowseOrder, HomeCountryShortcuts, App(), CrashLog, Mem, Parental, PinGuard, Profile (+5 more)

### Community 15 - "PlayerScreen.kt"
Cohesion: 0.07
Nodes (14): pipModifier(), SecondStream(), applyStyle(), digitOf(), FrameEngine, VideoFrameView(), LocalView, AndroidView() (+6 more)

### Community 16 - "Intent"
Cohesion: 0.06
Nodes (8): ActivityResult, StartActivityForResult, Intent, VpnService, DemoService, JsonChecks, PingReceiver, PrefsChecks

### Community 17 - "CoreLogicTest"
Cohesion: 0.06
Nodes (12): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+4 more)

### Community 18 - "Log"
Cohesion: 0.06
Nodes (13): LiveSync, Channel, Kind, FILE, RECENT, SET, WATCH, Plan (+5 more)

### Community 19 - "Uri"
Cohesion: 0.08
Nodes (8): fileUrl(), ContentResolver, Uri, MediaItem, Builder, LocalConfiguration, SubtitleConfiguration, Builder

### Community 21 - "ExoPlayer"
Cohesion: 0.11
Nodes (4): LiveTimeshift, openStream(), LiveTimeshift, ExoPlayer

### Community 22 - "Catchup"
Cohesion: 0.05
Nodes (13): BgWork, LowPriorityDispatcher, Calm, Catchup, Saved, CatchupInfo, CatchupLogic, XtreamLive (+5 more)

### Community 23 - "BlockLayoutPage"
Cohesion: 0.09
Nodes (12): HomeCountryShortcut, HomeCountryShortcutLogic, BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, LayoutBlock (+4 more)

### Community 24 - "AIcon"
Cohesion: 0.04
Nodes (49): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+41 more)

### Community 25 - "Spec"
Cohesion: 0.12
Nodes (7): PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, PlaylistRefreshLogicTest, SettingsLogicTest

### Community 26 - "EpgCacheLogicTest"
Cohesion: 0.14
Nodes (7): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE, EpgCacheLogicTest

### Community 27 - "SportTab"
Cohesion: 0.09
Nodes (12): RemoteMore, ScoreOverlayDialog(), SportAlerts, Alert, Snap, SportFavs, SportFix, SportLeagues (+4 more)

### Community 28 - "AppDns"
Cohesion: 0.11
Nodes (4): AppDns, DnsLogic, Answer, DnsLogicTest

### Community 29 - ".translate"
Cohesion: 0.09
Nodes (5): I18nCore, Pat, DictConsistencyTest, I18nCoreTest, Round18Test

### Community 30 - ".sp"
Cohesion: 0.05
Nodes (16): BrowseLangPrefs, BrowsePrefs, CatPrefs, CountryFilterStore, LangFilter, LiteStyles, LiveQuality, NewEpisodes (+8 more)

### Community 31 - "SportUi.kt"
Cohesion: 0.16
Nodes (4): DetailFocus, GuideBack, featuredBrush(), teamColor()

### Community 32 - "PlayerEngine"
Cohesion: 0.09
Nodes (8): EngineTrack, OpenOptions, PlayerEngine, TrackKind, AUDIO, TEXT, VIDEO, FakeEngine

### Community 33 - "SearchScreen"
Cohesion: 0.07
Nodes (14): SearchIndex, WordSuggest, KbKey(), MiniChip(), SearchAllTile(), SearchCache, SearchKeyboard(), SearchRow() (+6 more)

### Community 34 - "MediaProbe.kt"
Cohesion: 0.14
Nodes (6): MediaProbe, ProbeLine(), MediaProbeLogic, Audio, Info, Track

### Community 35 - "PlayerLogic.kt"
Cohesion: 0.09
Nodes (20): PEndsAt(), channelLabel(), cleanEpg(), endClockSec(), epgSane(), fmtDelta(), fmtShort(), fmtTime() (+12 more)

### Community 36 - "PlaylistExpiry.kt"
Cohesion: 0.09
Nodes (24): PlaylistExpiryWorker, Updater, UpdateWorker, Constraints, Builder, CoroutineWorker, ExistingPeriodicWorkPolicy, CANCEL_AND_REENQUEUE (+16 more)

### Community 37 - "Acct"
Cohesion: 0.16
Nodes (5): PlaylistError, XtreamApi, XtreamLogic, Acct, Series

### Community 38 - "SportLogic"
Cohesion: 0.13
Nodes (5): LiveChannelOrderLogic, Move, LiveGenre, Genre, LiveChannelOrderLogicTest

### Community 39 - "UpdateLogic"
Cohesion: 0.12
Nodes (10): UpdateLogic, Manifest, SignerVerdict, MATCH, MISMATCH, UNKNOWN, VersionProblem, CODE_MISMATCH (+2 more)

### Community 41 - "StalkerApi"
Cohesion: 0.17
Nodes (6): StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session

### Community 42 - "StalkerLogic"
Cohesion: 0.11
Nodes (5): StalkerLogic, ItemRef, SeriesRef, Source, StalkerLogicTest

### Community 43 - "Episode"
Cohesion: 0.15
Nodes (8): Episode, EpisodeTable, EpTitles, pickVariant(), PlaylistScan, StringPool, Variant, EpisodeTableTest

### Community 44 - "UpdateCardHost"
Cohesion: 0.10
Nodes (14): UpdateCardHost(), UpdateCardLogic, Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE (+6 more)

### Community 45 - "BrowseScreen"
Cohesion: 0.09
Nodes (19): BackupFields(), backupList(), BrowseScreen(), CinemaView(), FocusCounter(), DropdownPill(), enterTo(), CardGrid (+11 more)

### Community 46 - "Composable"
Cohesion: 0.10
Nodes (31): ArchiveRef, IntroDb, Seg, exitTo(), ClockSample(), ClockText(), PChip(), PClock() (+23 more)

### Community 47 - "DriveSync"
Cohesion: 0.19
Nodes (4): DriveSync, DeviceCode, DriveException, Remote

### Community 48 - ".parseLines"
Cohesion: 0.16
Nodes (7): M3uParser, Entry, EpRaw, Kinded, LangOf, SeriesAcc, Stats

### Community 49 - "Activity"
Cohesion: 0.06
Nodes (14): MobilePrefs, SettingsReset, Activity, ContextWrapper, AssetManager, Point, Bundle, Display (+6 more)

### Community 50 - "ProviderLogic"
Cohesion: 0.14
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 52 - ".objs"
Cohesion: 0.15
Nodes (12): J, SportLeaders, Category, Leader, SportPlayer, Detail, SportStandings, Group (+4 more)

### Community 53 - ".onPlayerError"
Cohesion: 0.07
Nodes (10): LiveRecoverLogic, DeadLinkLogic, QualityLogic, SegLogic, StallLogic, TrackLogic, httpStatusOf(), LiveRecoverLogicTest (+2 more)

### Community 54 - "Sport24Logic"
Cohesion: 0.14
Nodes (6): Sport24Guide, State, Sport24Logic, Pool, Row, Sport24LogicTest

### Community 55 - "DesktopContext"
Cohesion: 0.09
Nodes (8): ClipboardManager, ClipData, Item, ComponentName, AudioManager, VideoCapabilities, DesktopApp, DesktopContext

### Community 56 - "AppVpn"
Cohesion: 0.12
Nodes (8): AppVpn, St, CONNECTING, ERROR, OFF, ON, VpnLogic, VpnLogicTest

### Community 57 - "PTechOverlay"
Cohesion: 0.19
Nodes (4): codecName(), PTechOverlay(), TechText, Round17Test

### Community 58 - ".schedule"
Cohesion: 0.19
Nodes (3): Reminders, Reminder, ReminderLogic

### Community 60 - "SharedPreferences"
Cohesion: 0.13
Nodes (3): FileSharedPreferences, SharedPreferences, OnSharedPreferenceChangeListener

### Community 61 - "CountryBrowseScreen"
Cohesion: 0.21
Nodes (12): BrowseGroup, BrowseHint(), BrowseRow(), countryAction(), countryActions(), CountryBrowseScreen(), countryLabel(), CountryPane() (+4 more)

### Community 64 - "TrackGroup"
Cohesion: 0.08
Nodes (11): ColorInfo, Format, TrackGroup, Group, MediaSource, Factory, DefaultMediaSourceFactory, TrackGroupArray (+3 more)

### Community 65 - "StalkerLink"
Cohesion: 0.15
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 66 - "SportHub"
Cohesion: 0.12
Nodes (27): Sport24Tab(), current(), FeaturedPanel(), groupedGames(), HubCtx, HubLive(), HubOverview(), HubSchedule() (+19 more)

### Community 67 - "DriveLogic"
Cohesion: 0.15
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 68 - "Test"
Cohesion: 0.22
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 71 - "SyncLogic"
Cohesion: 0.15
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 73 - "PlaylistCacheIO"
Cohesion: 0.16
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 74 - "ListImportLogic"
Cohesion: 0.26
Nodes (5): ListImportLogic, Row, Status, WATCHED, WATCHLIST

### Community 75 - "rememberLauncherForActivityResult"
Cohesion: 0.19
Nodes (8): rememberLocalNetworkAccess(), ManagedActivityResultLauncher, rememberLauncherForActivityResult(), ActivityResultContract, ActivityResultContracts, CreateDocument, OpenDocument, RequestPermission

### Community 76 - "LoadLogic"
Cohesion: 0.12
Nodes (3): LoadLogic, PartInfo, Pending

### Community 77 - ".page"
Cohesion: 0.13
Nodes (6): DualPrefs, DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, SourceSettingsSection()

### Community 78 - "Credits.kt"
Cohesion: 0.27
Nodes (11): Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person, refOf() (+3 more)

### Community 82 - "Ref"
Cohesion: 0.16
Nodes (7): Cand, PersonInfo, CastLogic, LibMatch, Index, Ref, CreditsLogicTest

### Community 83 - "TlsFallback"
Cohesion: 0.14
Nodes (7): TlsConsentDialog(), TlsFallback, TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 84 - "LangSelect"
Cohesion: 0.07
Nodes (17): BrandMark(), LangIntro(), LangPicker(), LangSelect(), LangTile(), mb(), PlaylistLoadingOverlay(), SlowHint() (+9 more)

### Community 85 - "Recorder"
Cohesion: 0.19
Nodes (6): LiveBufferSection(), RecordingsList(), fileUrl(), Recorder, Rec, RecFile

### Community 86 - "DataSource"
Cohesion: 0.18
Nodes (8): Factory, TapAwareDataSource, Factory, TapAwareDataSource, Factory, DataSource, Factory, Factory

### Community 87 - "Handler"
Cohesion: 0.10
Nodes (8): Runnable, Handler, ForwardingRenderer, DecoderCounters, DefaultRenderersFactory, ExoPlaybackException, RenderersFactory, Renderer

### Community 88 - "PackageManager"
Cohesion: 0.12
Nodes (9): UpdateVerify, Signers, ActivityInfo, PackageInfo, PackageManager, NameNotFoundException, ServiceInfo, Signature (+1 more)

### Community 89 - "PrivateCats"
Cohesion: 0.16
Nodes (4): PrivateCats, Snap, privateToggle(), PrivateLogic

### Community 91 - "HostFailoverLogicTest"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 92 - "AppIcons.kt"
Cohesion: 0.24
Nodes (15): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+7 more)

### Community 93 - "SportLogic"
Cohesion: 0.13
Nodes (5): SportLogic, Cat, SportWatch, Hit, SportLogicTest

### Community 94 - "BoomerPage"
Cohesion: 0.23
Nodes (3): Boomer, BoomerBuilder(), BoomerPage()

### Community 95 - "CountryFilterScreen"
Cohesion: 0.17
Nodes (8): BrowseCountry, CountryFilterLogic, CountryFilterScreen(), filterCountryLabel(), FilterPane(), FilterPreviewRow(), FilterRow(), CountryFilterLogicTest

### Community 97 - "Text"
Cohesion: 0.06
Nodes (81): HostHealthLine(), PhoneCard(), ProviderChoiceDialog(), ProviderConfirmDialog(), Step(), BoomerChips(), BoomerHome(), BoomerPicker() (+73 more)

### Community 98 - "IdAlias"
Cohesion: 0.16
Nodes (4): IdAlias, IdAliasLogic, Alias, IdAliasLogicTest

### Community 99 - "PIcon"
Cohesion: 0.10
Nodes (21): PIcon, Aspect, AudioSubs, Channels, Check, Chevron, Close, Episodes (+13 more)

### Community 100 - "Color"
Cohesion: 0.21
Nodes (6): drawPIcon(), fillShape(), ln(), PlayerIcon(), starPath(), strokeShape()

### Community 101 - "Test"
Cohesion: 0.14
Nodes (5): PlaylistLogic, TitleText, PlaylistLogicTest, Runde14ListTest, TitleTextTest

### Community 102 - "DataSpec"
Cohesion: 0.09
Nodes (6): Diag, TapDataSource, TapDataSource, BaseDataSource, DataSpec, TransferListener

### Community 105 - "ChList"
Cohesion: 0.26
Nodes (3): ChannelListLogic, ChList, LiveLogicTest

### Community 106 - ".read"
Cohesion: 0.17
Nodes (3): TapLogic, ImportUrlTest, TapLogicTest

### Community 107 - "FocusRequester"
Cohesion: 0.17
Nodes (9): AppNav, ContentFocus, ContentMemory, HomeFlags, LastFocus, NavState, restoreFocus(), RowStates (+1 more)

### Community 108 - "ViewSettings.kt"
Cohesion: 0.40
Nodes (15): ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab(), Img() (+7 more)

### Community 111 - "Main.kt"
Cohesion: 0.09
Nodes (5): PT, ToastHost(), TrackWindowSize(), DesktopBack, Entry

### Community 112 - "LiveTab"
Cohesion: 0.15
Nodes (12): ChannelLists, CatRow(), ChannelLine(), ChannelMenu(), CountryFlagButton(), FocusedBackdrop(), FocusedNowPanel(), LiveHome() (+4 more)

### Community 114 - "CategoriesScreen"
Cohesion: 0.17
Nodes (10): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+2 more)

### Community 115 - "PlayerButtonsLogic"
Cohesion: 0.19
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 118 - ".getSharedPreferences"
Cohesion: 0.11
Nodes (4): ImportFiles, LiveSettings, PlaylistMode, LiveSettings

### Community 119 - "Service"
Cohesion: 0.17
Nodes (3): RecordService, Service, IBinder

### Community 121 - ".parse"
Cohesion: 0.08
Nodes (7): openExternal(), openTrailer(), ImportedLists, ListImportApply, Toast, ContextCompat, FileProvider

### Community 122 - "MatchLogic"
Cohesion: 0.24
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 123 - "stream/Secrets.kt"
Cohesion: 0.09
Nodes (3): Secrets, Secrets, Base64

### Community 124 - "SportMatch"
Cohesion: 0.06
Nodes (27): EpgNet, Net, columns(), SportMatch, Block, Detail, Ev, Form (+19 more)

### Community 125 - "AsyncImage"
Cohesion: 0.10
Nodes (11): CastRow(), PersonCard(), SimilarRow(), ArtImage(), DemoMode, ChannelLogo(), androidx_size(), MiniGame() (+3 more)

### Community 126 - "TrackSelectionParameters"
Cohesion: 0.24
Nodes (4): TrackSelectionOverride, TrackSelectionParameters, Builder, TrackState

### Community 128 - "HostFailover"
Cohesion: 0.17
Nodes (4): HostFailover, DataSourceWrapper, Health, Interceptor

### Community 129 - "Panel"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 132 - "HttpDataSource"
Cohesion: 0.21
Nodes (3): HttpDataSource, HttpDataSourceException, InvalidResponseCodeException

### Community 133 - "PillButton"
Cohesion: 0.11
Nodes (26): PillButton(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), HomeLayoutPage(), ListImportPage() (+18 more)

### Community 136 - ".detect"
Cohesion: 0.30
Nodes (5): NewEpisodeLogic, Notice, Result, Show, NewEpisodeLogicTest

### Community 138 - ".getRetryDelayMsFor"
Cohesion: 0.23
Nodes (4): IptvLoadErrorPolicy, DefaultLoadErrorHandlingPolicy, LoadErrorHandlingPolicy, LoadErrorInfo

### Community 140 - "Insets.kt"
Cohesion: 0.19
Nodes (4): WindowInsets, WindowInsetsCompat, Type, WindowInsetsControllerCompat

### Community 141 - "DefaultLoadControl"
Cohesion: 0.24
Nodes (3): Builder, DefaultLoadControl, Builder

### Community 148 - "QrCode.kt"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 151 - "AvSyncLogic"
Cohesion: 0.14
Nodes (5): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test

### Community 153 - "XtreamExpiryLogic"
Cohesion: 0.21
Nodes (8): XtreamExpiryLogic, Cache, Expiry, State, ACTIVE, EXPIRED, UNKNOWN, UNLIMITED

### Community 154 - "ConnectivityManager"
Cohesion: 0.20
Nodes (5): NetworkCallback, unusedIntentRef(), ConnectivityManager, NetworkCallback, Network

### Community 156 - "Item"
Cohesion: 0.06
Nodes (53): AppIcon(), BillboardBackdrop(), BillboardInfo(), Kicker(), PersonScreen(), Badge(), cardPoster(), colorFor() (+45 more)

### Community 157 - ".setSel"
Cohesion: 0.33
Nodes (3): LiveHold, LiveMemory, LiveRecCache

### Community 159 - "JsonToken"
Cohesion: 0.10
Nodes (12): TempCounter, JsonToken, BEGIN_ARRAY, BEGIN_OBJECT, BOOLEAN, END_ARRAY, END_DOCUMENT, END_OBJECT (+4 more)

### Community 169 - "filterAndSort"
Cohesion: 0.23
Nodes (10): BrowseKey, countryName(), Facets, facetsOf(), filterAndSort(), sortedByCached(), yearMatches(), yearOf() (+2 more)

### Community 174 - "Misc.kt"
Cohesion: 0.31
Nodes (5): SoftAudio, AudioRendererEventListener, AudioSink, DefaultAudioSink, Builder

### Community 175 - "Res.kt"
Cohesion: 0.15
Nodes (4): Configuration, DisplayMetrics, getSystem(), LocaleList

### Community 177 - ".handle"
Cohesion: 0.18
Nodes (3): RemoteHub, Play, RemoteLogic

### Community 178 - "buildRows"
Cohesion: 0.31
Nodes (5): BoomerLogic, BRow, BTile, buildRows(), vodRow()

### Community 181 - "FIcon"
Cohesion: 0.22
Nodes (9): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+1 more)

### Community 183 - "ComponentActivity"
Cohesion: 0.31
Nodes (3): findActivity(), MainActivity, ComponentActivity

### Community 186 - "LiteStream macOS v9 candidate — 2026-12-26"
Cohesion: 0.40
Nodes (4): Build and validation on an unrestricted Mac, LiteStream macOS v9 candidate — 2026-12-26, Scope and evidence, Verification

### Community 188 - "Live.kt"
Cohesion: 0.08
Nodes (11): BootReceiver, ReminderReceiver, AlarmManager, Notification, Builder, NotificationChannel, NotificationManager, PendingIntent (+3 more)

### Community 189 - "Build"
Cohesion: 0.25
Nodes (4): Build, VERSION, VERSION_CODES, BuildConfig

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
Cohesion: 0.18
Nodes (9): EngineError, Kind, CONTAINER, DECODER, FORMAT, HTTP, NETWORK, TIMEOUT (+1 more)

### Community 197 - "ScreenAwake.kt"
Cohesion: 0.16
Nodes (5): AwakeLogic, AwakeTags, KeepScreenOn(), ScreenAwake, AwakeLogicTest

### Community 204 - "SignIn"
Cohesion: 0.40
Nodes (5): SignIn, CONNECTED, DENIED, EXPIRED, FAILED

### Community 205 - "VoiceSearch.kt"
Cohesion: 0.32
Nodes (3): VoiceSearch, RecognizerIntent, SpeechRecognizer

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
Cohesion: 0.17
Nodes (9): DesignPreview, FitCalibration(), fillMaxWidth(), HeaderFocus, HomeEdit, BackdropFade, RemoteUi, ViewLive (+1 more)

### Community 350 - "LiteStream macOS finalization status"
Cohesion: 0.50
Nodes (3): Implemented, LiteStream macOS finalization status, Required verification on macOS

## Knowledge Gaps
- **183 isolated node(s):** `FAILED`, `NONE`, `OK`, `CONNECTION`, `DNS` (+178 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 858 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **197 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Context` connect `PlayerScreen` to `PlaylistStore`, `getvalue`, `General`, `HomeParts.kt`, `PillButton`, `Xmltv`, `Meta.kt`, `Player`, `.loadControl`, `AppContent`, `main`, `PlayerScreen.kt`, `Intent`, `.init`, `Log`, `.run`, `Uri`, `ExoPlayer`, `Catchup`, `BlockLayoutPage`, `AvSyncLogic`, `ConnectivityManager`, `.exclude`, `AppDns`, `SportTab`, `.sp`, `SportUi.kt`, `Item`, `DefaultHttpDataSource`, `.currentName`, `MediaProbe.kt`, `.init`, `PlaylistExpiry.kt`, `StalkerMore`, `PlaylistExpiry`, `StalkerApi`, `Misc.kt`, `DriveSync`, `Activity`, `ProviderLogic`, `FavReorder.kt`, `.handle`, `.onPlayerError`, `Sport24Logic`, `ComponentActivity`, `AppVpn`, `DesktopContext`, `.schedule`, `Live.kt`, `MetaRepo`, `TrackGroup`, `AppUpdate`, `Backup`, `.getExternalFilesDir`, `.page`, `urlencoder`, `Credits.kt`, `VoiceSearch.kt`, `TlsFallback`, `Recorder`, `Handler`, `PackageManager`, `PrivateCats`, `SubSearch`, `BoomerPage`, `PlayerControls.kt`, `Text`, `IdAlias`, `ViewSettings.kt`, `LiveTab`, `IgnoredGroups`, `CategoriesScreen`, `PlayerButtonsLogic`, `Config`, `.getSharedPreferences`, `.parse`?**
  _High betweenness centrality (0.453) - this node is a cross-community bridge._
- **Are the 11 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 11 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FAILED`, `NONE`, `OK` to the rest of the system?**
  _183 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `PlaylistStore` be split into smaller, more focused modules?**
  _Cohesion score 0.05031080031080031 - nodes in this community are weakly interconnected._
- **Why does `Item` connect `LiveTab` to `PlaylistStore`, `Xmltv`, `AppContent`, `PlayerScreen`, `PlayerScreen.kt`, `.bundle`, `CoreLogicTest`, `.run`, `.isLazy`, `Catchup`, `BlockLayoutPage`, `SportTab`, `Item`, `.setSel`, `.sp`, `SearchScreen`, `Acct`, `StalkerMore`, `SportLogic`, `filterAndSort`, `StalkerApi`, `Episode`, `BrowseScreen`, `.parseLines`, `buildRows`, `ProviderLogic`, `Sport24Logic`, `.filter`, `CountryBrowseScreen`, `Kind`, `MetaRepo`, `SportHub`, `PlaylistCacheIO`, `ListImportLogic`, `.page`, `Ref`, `Recorder`, `PrivateCats`, `SportLogic`, `PlayerControls.kt`, `CountryFilterScreen`, `.isAdult`, `Text`, `.merge`, `.project`, `LiveTab`, `IgnoredGroups`, `CategoriesScreen`, `.getSharedPreferences`, `Round25Test`, `.parse`, `AsyncImage`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **Are the 203 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 203 INFERRED edges - model-reasoned connections that need verification._
- **Should `getvalue` be split into smaller, more focused modules?**
  _Cohesion score 0.04943934760448522 - nodes in this community are weakly interconnected._