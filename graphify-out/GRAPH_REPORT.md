# Graph Report - v9-work  (2026-12-26)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 5876 nodes · 18531 edges · 361 communities (152 shown, 209 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 1360 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d36f340c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- PlaylistStore
- getvalue
- AsyncImage
- Context
- Item
- HomeParts.kt
- PhoneImport
- SubSearch
- VlcEngine.kt
- SportHub
- Player
- SportData
- AppContent
- .prefs
- main
- SecondStream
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
- .load
- .sp
- Boomer.kt
- SportUi.kt
- SearchIndex
- SubSearchLogic
- PlayerLogic.kt
- PlaylistExpiry.kt
- Acct
- LiveTab
- .start
- PlaylistExpiry
- StalkerApi
- StalkerLogic
- Episode
- UpdateCardHost
- hhmm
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
- DetailScreenFull
- SharedPreferences
- ForwardingRenderer
- JsonReader
- MetaRepo
- TrackGroup
- StalkerLink
- .handle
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
- Toast
- ChList
- PackageManager
- StreamProbeLogic
- Parental
- HostFailoverLogicTest
- AppIcons.kt
- Window
- BoomerPage
- CountryBrowseScreen
- IdAliasLogicTest
- Text
- MacWireGuard
- PIcon
- Color
- Test
- DataSource
- LangTagLogic
- Test
- Build
- Test
- stream/Ui.kt
- ViewSettings.kt
- urlencoder
- CatOrderLogicTest
- Main.kt
- .secondaryIndices
- IgnoredGroups
- CategoriesScreen
- PlayerButtonsLogic
- StalkerCategoryTest
- MainActivity
- .keyOf
- Service
- SportMatch
- LibMatch
- MatchLogic
- stream/Secrets.kt
- .objs
- Round25Test
- MediaItem
- .move
- HostFailover
- Panel
- EngineListener
- .parseStream
- .run
- PillButton
- .start
- LiveSyncLogic
- .detect
- Parameters
- HttpDataSource
- Test
- stream/Secrets.kt
- DefaultLoadControl
- AppVpn
- GroupSearchTest
- ListImportPage
- .init
- .translate
- .isLazy
- QrCode.kt
- Test
- .write
- AvSyncLogic
- BrowseScreen
- XtreamExpiryLogic
- ConnectivityManager
- VideoFrameView.kt
- Item
- Test
- .canReplace
- JsonToken
- DefaultHttpDataSource
- Plan
- SportTableDialog
- Config
- .shouldReloadAfterAddClosed
- StalkerMore
- .greekChannelNamesEnterSmartPlaylists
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
- Round18Test
- .shouldShow
- LiteStream macOS v9 candidate — 2026-12-26
- Test
- Live.kt
- Live.kt
- Test
- Keys.kt
- LinePump
- Reason
- Phase
- Test
- Kind
- BrandMark
- buildDisplayVersion
- HomeLayoutDefaultsTest.kt
- ResumeLogic
- Pulse
- .remove
- R
- VoiceSearch.kt
- PrivateCats
- BgWorkLogicTest.kt
- .search
- MultiLogicTest
- doctor.sh
- env.sh
- .inSource
- LruCache
- .setSel
- PlayerFacadeTest.kt
- check.sh
- PlayerControls.kt
- Parameters
- Trending
- DialogWindowProvider
- NOTICE.md
- R
- HomeLayoutDefaults.kt
- KeyCheck
- .resolve
- graphify-update.sh
- MultiLogic
- .code
- .withTimeouts
- LiteStream Mac v9.1 — integrated WireGuard controls (2026-12-26)
- .line
- LiteStream macOS finalization status
- install-app.sh
- .fromFile
- .report
- androidx_size
- Media3ContractTest.kt
- DesignPreview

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

## Communities (361 total, 209 thin omitted)

### Community 0 - "PlaylistStore"
Cohesion: 0.07
Nodes (12): AddPlaylistScreen(), LivePlaylistActions(), PL, PlaylistStore, AskAgain, Built, Extra, IncompletePlaylist (+4 more)

### Community 1 - "getvalue"
Cohesion: 0.05
Nodes (11): epgZone(), fmt(), IntroDb, Seg, PlaylistSelectionTransfer, FastGzip, Langs, SubStyle (+3 more)

### Community 2 - "AsyncImage"
Cohesion: 0.07
Nodes (7): Billboard, billboardFocus(), PivotSpec, ArtImage(), fitScreenInset(), fitScreenInset(), AsyncImage()

### Community 3 - "Context"
Cohesion: 0.05
Nodes (13): CatFavs, ExistingInstalls, General, Area, ImportFiles, LiteStyles, NewEpisodes, appVersion() (+5 more)

### Community 4 - "Item"
Cohesion: 0.09
Nodes (22): EpgEntry, Epg, EpgFull, ChannelLineContent(), holdJump(), ZapContext, Item, Merged (+14 more)

### Community 5 - "HomeParts.kt"
Cohesion: 0.07
Nodes (5): FilterIcon(), CardGrid, cardGrid(), MetaBadge(), digitOf()

### Community 6 - "PhoneImport"
Cohesion: 0.05
Nodes (11): PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImport, ProviderImportLogic (+3 more)

### Community 7 - "SubSearch"
Cohesion: 0.15
Nodes (4): SubSearch, Result, Sub, SubSearchPanel()

### Community 8 - "VlcEngine.kt"
Cohesion: 0.04
Nodes (11): VlcEngine, MediaEventAdapter, EngineFactory, EngineTrack, OpenOptions, PlayerEngine, TrackKind, AUDIO (+3 more)

### Community 9 - "SportHub"
Cohesion: 0.13
Nodes (27): backupList(), Sport24Tab(), current(), groupedGames(), HubCtx, HubLive(), HubOverview(), HubSchedule() (+19 more)

### Community 10 - "Player"
Cohesion: 0.07
Nodes (18): Listener, secondStreamTip(), channelLabel(), langLabel(), collectTracks(), httpStatusOf(), trackLabel(), TrackOpt (+10 more)

### Community 11 - "SportData"
Cohesion: 0.10
Nodes (19): SportData, Entrant, Game, League, Sport, Team, buildOverview(), featured() (+11 more)

### Community 12 - "AppContent"
Cohesion: 0.10
Nodes (10): BrowseReq, CatMemory, DetailScreen(), LazySeries, Hit, ReminderCard(), AppContent(), PlaylistRefresh (+2 more)

### Community 13 - ".prefs"
Cohesion: 0.09
Nodes (3): AppSettings, History, ResumeLog

### Community 14 - "main"
Cohesion: 0.07
Nodes (11): CountryBrowseOrder, HomeCountryShortcuts, App(), CrashLog, Mem, MobilePrefs, Profile, Profiles (+3 more)

### Community 15 - "SecondStream"
Cohesion: 0.12
Nodes (8): pipModifier(), SecondStream(), applyStyle(), PlayerView, DefaultMediaSourceFactory, AspectRatioFrameLayout, CaptionStyleCompat, SubtitleView

### Community 16 - "Intent"
Cohesion: 0.05
Nodes (9): ActivityResult, StartActivityForResult, ComponentName, Intent, VpnService, DemoService, JsonChecks, PingReceiver (+1 more)

### Community 17 - "CoreLogicTest"
Cohesion: 0.05
Nodes (13): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+5 more)

### Community 18 - "Log"
Cohesion: 0.18
Nodes (3): Log, LiveSyncLogicTest, Rec

### Community 19 - "Uri"
Cohesion: 0.09
Nodes (5): TapDataSource, TapDataSource, Uri, BaseDataSource, DataSpec

### Community 21 - "ExoPlayer"
Cohesion: 0.08
Nodes (4): LiveTimeshift, openStream(), LiveTimeshift, ExoPlayer

### Community 22 - "Catchup"
Cohesion: 0.05
Nodes (12): BgWork, LowPriorityDispatcher, Calm, Catchup, Saved, CatchupInfo, CatchupLogic, XtreamLive (+4 more)

### Community 23 - "BlockLayoutPage"
Cohesion: 0.21
Nodes (7): BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, HomeLayoutPage(), LayoutBlock

### Community 24 - "AIcon"
Cohesion: 0.04
Nodes (48): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+40 more)

### Community 25 - "Spec"
Cohesion: 0.11
Nodes (7): PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, PlaylistRefreshLogicTest, SettingsLogicTest

### Community 26 - "EpgCacheLogicTest"
Cohesion: 0.08
Nodes (11): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE, EpgCacheLogicTest, Configuration (+3 more)

### Community 27 - "SportTab"
Cohesion: 0.07
Nodes (18): SportFavs, SportFix, SportLeagues, SportLogic, Cat, Slot, FixRow(), GameCard() (+10 more)

### Community 28 - "AppDns"
Cohesion: 0.09
Nodes (4): AppDns, DnsLogic, Answer, DnsLogicTest

### Community 29 - ".load"
Cohesion: 0.16
Nodes (4): loadWishboxTexts(), I18nCore, Pat, DictConsistencyTest

### Community 30 - ".sp"
Cohesion: 0.09
Nodes (13): BrowsePrefs, CatPrefs, CountryFilterStore, DualPrefs, LiveQuality, GuidePrefs, SidebarPrefs, CardPreview() (+5 more)

### Community 31 - "Boomer.kt"
Cohesion: 0.13
Nodes (9): DetailFocus, ChannelLogo(), LiveSource, RowDims, SettingsNav, BackHandler(), LocalConfiguration, LocalContext (+1 more)

### Community 32 - "SportUi.kt"
Cohesion: 0.12
Nodes (6): BackdropFade, GuideBack, GuideCatRow(), featuredBrush(), teamColor(), DialogProperties()

### Community 33 - "SearchIndex"
Cohesion: 0.11
Nodes (6): SearchIndex, WordSuggest, SearchCache, SearchScreen(), SearchSport, SearchLogicTest

### Community 34 - "SubSearchLogic"
Cohesion: 0.20
Nodes (4): SubSearchLogic, Hit, Query, SdParse

### Community 35 - "PlayerLogic.kt"
Cohesion: 0.06
Nodes (23): MediaProbe, MediaProbeLogic, Audio, Info, Track, cleanEpg(), endClockSec(), epgSane() (+15 more)

### Community 36 - "PlaylistExpiry.kt"
Cohesion: 0.09
Nodes (24): PlaylistExpiryWorker, Updater, UpdateWorker, Constraints, Builder, CoroutineWorker, ExistingPeriodicWorkPolicy, CANCEL_AND_REENQUEUE (+16 more)

### Community 37 - "Acct"
Cohesion: 0.20
Nodes (4): XtreamLogic, Acct, Series, XtreamLogicTest

### Community 38 - "LiveTab"
Cohesion: 0.10
Nodes (12): ChannelLists, LiveGenre, Genre, CatRow(), ChannelLine(), ChannelMenu(), CountryFlagButton(), FocusedBackdrop() (+4 more)

### Community 40 - "PlaylistExpiry"
Cohesion: 0.14
Nodes (4): PlaylistExpiry, PlaylistExpiryLogic, ContextCompat, FileProvider

### Community 41 - "StalkerApi"
Cohesion: 0.15
Nodes (7): PlaylistError, StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session

### Community 42 - "StalkerLogic"
Cohesion: 0.13
Nodes (5): StalkerLogic, ItemRef, SeriesRef, Source, StalkerLogicTest

### Community 43 - "Episode"
Cohesion: 0.13
Nodes (11): ArchiveRef, seasonsText(), Episode, EpisodeTable, EpTitles, pickVariant(), seasonCount(), StringPool (+3 more)

### Community 44 - "UpdateCardHost"
Cohesion: 0.13
Nodes (6): UpdateCardLogic, State, UpdateCardLogicTest, CreateDocument, OpenDocument, RequestPermission

### Community 45 - "hhmm"
Cohesion: 0.11
Nodes (17): dayLabel(), hhmm(), enterTo(), GuideSearchDialog(), BackdropTint(), LiveBackdrop(), LiveBadge(), LiveNowPanel() (+9 more)

### Community 46 - "Composable"
Cohesion: 0.12
Nodes (27): exitTo(), ClockSample(), ClockText(), PChip(), PClock(), PColumnHeader(), PLiveChip(), PMiniSeek() (+19 more)

### Community 47 - "DriveSync"
Cohesion: 0.17
Nodes (9): DriveSync, DeviceCode, DriveException, Remote, SignIn, CONNECTED, DENIED, EXPIRED (+1 more)

### Community 48 - ".parseLines"
Cohesion: 0.12
Nodes (13): Kind, LIVE, MOVIE, SERIES, M3uParser, Entry, EpRaw, Kinded (+5 more)

### Community 49 - "Activity"
Cohesion: 0.10
Nodes (5): Activity, ContentResolver, ContextWrapper, AssetManager, Bundle

### Community 50 - "ProviderLogic"
Cohesion: 0.14
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 51 - "LiveTap"
Cohesion: 0.11
Nodes (3): LiveTap, LiveTaps, isPermanentHttp()

### Community 53 - ".onPlayerError"
Cohesion: 0.17
Nodes (3): LiveRecoverLogic, Runnable, LiveRecoverLogicTest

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
Cohesion: 0.10
Nodes (6): codecName(), PTechOverlay(), BufferLogic, TechText, PlayerBufferTest, Round17Test

### Community 58 - ".schedule"
Cohesion: 0.19
Nodes (3): Reminders, Reminder, ReminderLogic

### Community 59 - "DetailScreenFull"
Cohesion: 0.09
Nodes (16): CastRow(), PersonCard(), SimilarRow(), DetailScreenFull(), EpisodeRow(), openExternal(), openTrailer(), SeasonEntry() (+8 more)

### Community 60 - "SharedPreferences"
Cohesion: 0.13
Nodes (3): FileSharedPreferences, SharedPreferences, OnSharedPreferenceChangeListener

### Community 63 - "MetaRepo"
Cohesion: 0.12
Nodes (6): rememberFullMeta(), dbl(), EpMeta, Meta, MetaRepo, Classifier

### Community 64 - "TrackGroup"
Cohesion: 0.09
Nodes (10): ColorInfo, Format, TrackGroup, Group, MediaSource, Factory, TrackGroupArray, MetadataRetriever (+2 more)

### Community 65 - "StalkerLink"
Cohesion: 0.15
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 66 - ".handle"
Cohesion: 0.21
Nodes (4): RemoteMore, SportHubFavs, PlayerFav, TeamFav

### Community 67 - "DriveLogic"
Cohesion: 0.15
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 68 - "Test"
Cohesion: 0.18
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 69 - "AppUpdate"
Cohesion: 0.16
Nodes (5): AppUpdate, UpdateInfo, UpdateCardHost(), UpdatePromptHost(), WhatsNew

### Community 71 - "SyncLogic"
Cohesion: 0.16
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 73 - "PlaylistCacheIO"
Cohesion: 0.15
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 74 - "ListImportLogic"
Cohesion: 0.26
Nodes (5): ListImportLogic, Row, Status, WATCHED, WATCHLIST

### Community 76 - "LoadLogic"
Cohesion: 0.12
Nodes (3): LoadLogic, PartInfo, Pending

### Community 77 - ".page"
Cohesion: 0.12
Nodes (5): DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, DeadLinkLogic

### Community 78 - "Credits.kt"
Cohesion: 0.33
Nodes (11): Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person, PersonRef (+3 more)

### Community 79 - "UpdateLogicTest"
Cohesion: 0.08
Nodes (11): UpdateLogic, Manifest, SignerVerdict, MATCH, MISMATCH, UNKNOWN, VersionProblem, CODE_MISMATCH (+3 more)

### Community 82 - "Ref"
Cohesion: 0.23
Nodes (5): Cand, PersonInfo, CastLogic, Ref, CreditsLogicTest

### Community 83 - "TlsFallback"
Cohesion: 0.14
Nodes (7): TlsConsentDialog(), TlsFallback, TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 84 - "LangSelect"
Cohesion: 0.23
Nodes (8): LangIntro(), LangPicker(), LangSelect(), LangTile(), mb(), PlaylistLoadingOverlay(), SlowHint(), LangAsk

### Community 85 - "Recorder"
Cohesion: 0.17
Nodes (6): LiveBufferSection(), RecordingsList(), fileUrl(), Recorder, Rec, RecFile

### Community 87 - "ChList"
Cohesion: 0.26
Nodes (3): ChannelListLogic, ChList, LiveLogicTest

### Community 88 - "PackageManager"
Cohesion: 0.12
Nodes (9): UpdateVerify, Signers, ActivityInfo, PackageInfo, PackageManager, NameNotFoundException, ServiceInfo, Signature (+1 more)

### Community 89 - "StreamProbeLogic"
Cohesion: 0.14
Nodes (13): StreamProbe, StreamProbeLogic, Kind, CONNECTION, DNS, HLS, HTTP, INVALID_ADDRESS (+5 more)

### Community 90 - "Parental"
Cohesion: 0.20
Nodes (3): Parental, PinGuard, ProfilePicker()

### Community 91 - "HostFailoverLogicTest"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 92 - "AppIcons.kt"
Cohesion: 0.26
Nodes (14): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+6 more)

### Community 93 - "Window"
Cohesion: 0.06
Nodes (18): AwakeLogic, AwakeTags, KeepScreenOn(), ScreenAwake, AwakeLogicTest, Point, Display, Mode (+10 more)

### Community 94 - "BoomerPage"
Cohesion: 0.17
Nodes (9): Boomer, BoomerBuilder(), BoomerChips(), BoomerPage(), BoomerPicker(), BoomerPreview(), BoomerTile(), PickRow() (+1 more)

### Community 95 - "CountryBrowseScreen"
Cohesion: 0.06
Nodes (25): BrowseCountry, BrowseGroup, CountryBrowseLogic, CountryBrowseOrderLogic, BrowseHint(), BrowseRow(), countryAction(), countryActions() (+17 more)

### Community 96 - "IdAliasLogicTest"
Cohesion: 0.15
Nodes (4): IdAlias, IdAliasLogic, Alias, IdAliasLogicTest

### Community 97 - "Text"
Cohesion: 0.07
Nodes (75): BackupFields(), HostHealthLine(), PhoneCard(), ProviderChoiceDialog(), ProviderConfirmDialog(), Step(), AppIcon(), BoomerHome() (+67 more)

### Community 99 - "PIcon"
Cohesion: 0.10
Nodes (21): PIcon, Aspect, AudioSubs, Channels, Check, Chevron, Close, Episodes (+13 more)

### Community 100 - "Color"
Cohesion: 0.21
Nodes (6): drawPIcon(), fillShape(), ln(), PlayerIcon(), starPath(), strokeShape()

### Community 101 - "Test"
Cohesion: 0.13
Nodes (5): PlaylistLogic, TitleText, PlaylistLogicTest, Runde14ListTest, TitleTextTest

### Community 102 - "DataSource"
Cohesion: 0.14
Nodes (8): TapAwareDataSource, Factory, TapAwareDataSource, Factory, DataSource, Factory, Factory, TransferListener

### Community 104 - "Test"
Cohesion: 0.14
Nodes (4): TapLogic, ImportUrlTest, SportLogicTest, TapLogicTest

### Community 105 - "Build"
Cohesion: 0.25
Nodes (4): Build, VERSION, VERSION_CODES, BuildConfig

### Community 106 - "Test"
Cohesion: 0.14
Nodes (5): QualityLogic, SegLogic, StallLogic, PlaybackLogicTest, SegLogicTest

### Community 107 - "stream/Ui.kt"
Cohesion: 0.05
Nodes (14): HeroCache, HomeReturn, HomeVer, SearchState, AppNav, ContentFocus, ContentMemory, HomeFlags (+6 more)

### Community 108 - "ViewSettings.kt"
Cohesion: 0.40
Nodes (15): ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab(), Img() (+7 more)

### Community 109 - "urlencoder"
Cohesion: 0.07
Nodes (6): HomeCountryShortcut, HomeCountryShortcutLogic, ParentalLogic, HomeCountryShortcutLogicTest, ParentalLogicTest, remove()

### Community 111 - "Main.kt"
Cohesion: 0.09
Nodes (5): PT, ToastHost(), TrackWindowSize(), DesktopBack, Entry

### Community 114 - "CategoriesScreen"
Cohesion: 0.17
Nodes (10): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+2 more)

### Community 115 - "PlayerButtonsLogic"
Cohesion: 0.19
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 119 - "Service"
Cohesion: 0.16
Nodes (3): RecordService, Service, IBinder

### Community 120 - "SportMatch"
Cohesion: 0.26
Nodes (10): columns(), SportMatch, Block, Detail, Ev, Form, H2H, Player (+2 more)

### Community 122 - "MatchLogic"
Cohesion: 0.24
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 123 - "stream/Secrets.kt"
Cohesion: 0.11
Nodes (5): Status, ACTIVE, CLEANUP, OFF, Secrets

### Community 124 - ".objs"
Cohesion: 0.15
Nodes (12): J, SportLeaders, Category, Leader, SportPlayer, Detail, SportStandings, Group (+4 more)

### Community 126 - "MediaItem"
Cohesion: 0.11
Nodes (6): MediaItem, Builder, LocalConfiguration, SubtitleConfiguration, Builder, Builder

### Community 127 - ".move"
Cohesion: 0.11
Nodes (7): FavOrderLogic, FavFocus, favMoveActions(), FavReorderMenu(), followFav(), Library, FavOrderLogicTest

### Community 128 - "HostFailover"
Cohesion: 0.14
Nodes (5): HostFailover, DataSourceWrapper, Factory, Health, Interceptor

### Community 129 - "Panel"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 132 - ".run"
Cohesion: 0.24
Nodes (7): MiniGame(), MiniTeam(), ScoreOverlayDialog(), SportAlertHost(), SportAlerts, Alert, Snap

### Community 133 - "PillButton"
Cohesion: 0.13
Nodes (25): PillButton(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), DnsSection(), CatchupSection() (+17 more)

### Community 134 - ".start"
Cohesion: 0.16
Nodes (3): LiveSettings, PlaylistMode, LiveSettings

### Community 136 - ".detect"
Cohesion: 0.30
Nodes (5): NewEpisodeLogic, Notice, Result, Show, NewEpisodeLogicTest

### Community 138 - "HttpDataSource"
Cohesion: 0.11
Nodes (7): IptvLoadErrorPolicy, HttpDataSource, HttpDataSourceException, InvalidResponseCodeException, DefaultLoadErrorHandlingPolicy, LoadErrorHandlingPolicy, LoadErrorInfo

### Community 141 - "DefaultLoadControl"
Cohesion: 0.24
Nodes (3): Builder, DefaultLoadControl, Builder

### Community 144 - "ListImportPage"
Cohesion: 0.18
Nodes (8): ListImportPage(), rememberLocalNetworkAccess(), RemoteOverlay(), QrImage(), QrWithLabel(), ManagedActivityResultLauncher, rememberLauncherForActivityResult(), ActivityResultContract

### Community 148 - "QrCode.kt"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 150 - ".write"
Cohesion: 0.19
Nodes (3): CountingOut, CountingStream, TeeReader

### Community 151 - "AvSyncLogic"
Cohesion: 0.13
Nodes (5): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test

### Community 152 - "BrowseScreen"
Cohesion: 0.12
Nodes (14): BrowseLangPrefs, BrowseKey, BrowseScreen(), BrowseState, CinemaView(), Facets, facetsOf(), filterAndSort() (+6 more)

### Community 153 - "XtreamExpiryLogic"
Cohesion: 0.20
Nodes (8): XtreamExpiryLogic, Cache, Expiry, State, ACTIVE, EXPIRED, UNKNOWN, UNLIMITED

### Community 154 - "ConnectivityManager"
Cohesion: 0.24
Nodes (4): unusedIntentRef(), ConnectivityManager, NetworkCallback, Network

### Community 155 - "VideoFrameView.kt"
Cohesion: 0.20
Nodes (3): FrameEngine, VideoFrameView(), AndroidView()

### Community 156 - "Item"
Cohesion: 0.07
Nodes (45): BillboardBackdrop(), BillboardInfo(), Kicker(), PersonScreen(), Badge(), cardPoster(), colorFor(), kindLabel() (+37 more)

### Community 159 - "JsonToken"
Cohesion: 0.10
Nodes (12): TempCounter, JsonToken, BEGIN_ARRAY, BEGIN_OBJECT, BOOLEAN, END_ARRAY, END_DOCUMENT, END_OBJECT (+4 more)

### Community 161 - "Plan"
Cohesion: 0.22
Nodes (7): Channel, Kind, FILE, RECENT, SET, WATCH, Plan

### Community 162 - "SportTableDialog"
Cohesion: 0.24
Nodes (5): SportTable, Row, SportTableDialog(), TableClose(), TRow()

### Community 167 - ".greekChannelNamesEnterSmartPlaylists"
Cohesion: 0.29
Nodes (3): LiveChannelOrderLogic, Move, LiveChannelOrderLogicTest

### Community 174 - "Misc.kt"
Cohesion: 0.15
Nodes (9): SoftAudio, AudioRendererEventListener, AudioSink, DefaultAudioSink, Builder, DecoderCounters, DefaultRenderersFactory, ExoPlaybackException (+1 more)

### Community 177 - ".handle"
Cohesion: 0.18
Nodes (3): RemoteHub, Play, RemoteLogic

### Community 178 - "buildRows"
Cohesion: 0.27
Nodes (6): BoomerData, BoomerLogic, BRow, BTile, buildRows(), vodRow()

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

### Community 189 - "Live.kt"
Cohesion: 0.09
Nodes (9): BootReceiver, ReminderReceiver, Notification, Builder, NotificationChannel, NotificationManager, BroadcastReceiver, Manifest (+1 more)

### Community 191 - "Keys.kt"
Cohesion: 0.61
Nodes (4): favKeys(), LongOk, longOkKeys(), menuKeys()

### Community 193 - "Reason"
Cohesion: 0.33
Nodes (6): Reason, GOOGLE, NETWORK, NOT_CONNECTED, NOT_FOUND, TOO_BIG

### Community 194 - "Phase"
Cohesion: 0.18
Nodes (10): Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE, CHECKING, ERROR (+2 more)

### Community 196 - "Kind"
Cohesion: 0.25
Nodes (8): Kind, CONTAINER, DECODER, FORMAT, HTTP, NETWORK, TIMEOUT, UNKNOWN

### Community 200 - "ResumeLogic"
Cohesion: 0.26
Nodes (3): ResumeLogic, EpPos, EpProgress

### Community 204 - "R"
Cohesion: 0.25
Nodes (4): Font(), R, drawable, font

### Community 205 - "VoiceSearch.kt"
Cohesion: 0.28
Nodes (3): VoiceSearch, RecognizerIntent, SpeechRecognizer

### Community 206 - "PrivateCats"
Cohesion: 0.16
Nodes (4): PrivateCats, Snap, privateToggle(), PrivateLogic

### Community 210 - ".search"
Cohesion: 0.39
Nodes (3): ChannelSearch, GuideSearchLogic, Hit

### Community 212 - "doctor.sh"
Cohesion: 0.70
Nodes (4): fail(), ok(), doctor.sh script, warn()

### Community 213 - "env.sh"
Cohesion: 0.60
Nodes (4): find_java_home(), java_major(), env.sh script, use_java()

### Community 217 - ".setSel"
Cohesion: 0.33
Nodes (3): LiveHold, LiveMemory, LiveRecCache

### Community 220 - "check.sh"
Cohesion: 0.40
Nodes (3): check.sh script, summarize(), build-release.sh script

### Community 222 - "PlayerControls.kt"
Cohesion: 0.14
Nodes (8): fillMaxWidth(), HeaderFocus, HomeEdit, RemoteUi, ViewLive, Handler, Looper, C

### Community 348 - "LiteStream Mac v9.1 — integrated WireGuard controls (2026-12-26)"
Cohesion: 0.40
Nodes (4): Actual verification, LiteStream Mac v9.1 — integrated WireGuard controls (2026-12-26), Setup and acceptance test, What changed

### Community 350 - "LiteStream macOS finalization status"
Cohesion: 0.50
Nodes (3): Implemented, LiteStream macOS finalization status, Required verification on macOS

## Knowledge Gaps
- **182 isolated node(s):** `FAILED`, `NONE`, `OK`, `ACTIVE`, `CLEANUP` (+177 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 863 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **209 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Context` connect `Context` to `PlaylistStore`, `getvalue`, `HomeParts.kt`, `SubSearch`, `Player`, `AppContent`, `.prefs`, `main`, `Intent`, `CoreLogicTest`, `Uri`, `ExoPlayer`, `Catchup`, `BlockLayoutPage`, `SportTab`, `AppDns`, `.sp`, `Boomer.kt`, `SportUi.kt`, `PlayerLogic.kt`, `PlaylistExpiry.kt`, `LiveTab`, `.start`, `PlaylistExpiry`, `StalkerApi`, `DriveSync`, `Activity`, `ProviderLogic`, `LiveSync`, `Sport24Logic`, `DesktopContext`, `AppVpn`, `PTechOverlay`, `.schedule`, `DetailScreenFull`, `MetaRepo`, `TrackGroup`, `.handle`, `AppUpdate`, `Backup`, `.page`, `Credits.kt`, `TlsFallback`, `Recorder`, `Toast`, `PackageManager`, `Parental`, `BoomerPage`, `CountryBrowseScreen`, `IdAliasLogicTest`, `DataSource`, `ViewSettings.kt`, `urlencoder`, `IgnoredGroups`, `CategoriesScreen`, `PlayerButtonsLogic`, `Service`, `.move`, `.run`, `PillButton`, `.start`, `Parameters`, `AppVpn`, `ListImportPage`, `.init`, `AvSyncLogic`, `BrowseScreen`, `ConnectivityManager`, `VideoFrameView.kt`, `Plan`, `Config`, `StalkerMore`, `Misc.kt`, `ImportedLists`, `.handle`, `ComponentActivity`, `Live.kt`, `Live.kt`, `ResumeLogic`, `.remove`, `VoiceSearch.kt`, `PrivateCats`, `PlayerControls.kt`, `HostFailover.kt`, `StalkerApi.kt`, `.getExternalFilesDir`?**
  _High betweenness centrality (0.418) - this node is a cross-community bridge._
- **Are the 11 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 11 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FAILED`, `NONE`, `OK` to the rest of the system?**
  _182 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `PlaylistStore` be split into smaller, more focused modules?**
  _Cohesion score 0.06675508399646331 - nodes in this community are weakly interconnected._
- **Why does `Item` connect `Item` to `PlaylistStore`, `AsyncImage`, `Context`, `.start`, `SportHub`, `AppContent`, `.prefs`, `SecondStream`, `CoreLogicTest`, `.isLazy`, `Catchup`, `BrowseScreen`, `SportTab`, `Item`, `SportUi.kt`, `SearchIndex`, `LiveTab`, `.start`, `.greekChannelNamesEnterSmartPlaylists`, `.bundle`, `StalkerMore`, `Episode`, `StalkerApi`, `hhmm`, `ImportedLists`, `.parseLines`, `buildRows`, `ProviderLogic`, `Sport24Logic`, `DetailScreenFull`, `MetaRepo`, `PlaylistCacheIO`, `ListImportLogic`, `XtreamApi`, `.page`, `PrivateCats`, `.search`, `Ref`, `Recorder`, `.inSource`, `.setSel`, `CountryBrowseScreen`, `Text`, `urlencoder`, `IgnoredGroups`, `CategoriesScreen`, `LibMatch`, `Round25Test`, `.move`?**
  _High betweenness centrality (0.085) - this node is a cross-community bridge._
- **Are the 203 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 203 INFERRED edges - model-reasoned connections that need verification._
- **Should `getvalue` be split into smaller, more focused modules?**
  _Cohesion score 0.045658263305322126 - nodes in this community are weakly interconnected._