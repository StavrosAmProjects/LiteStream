# Graph Report - LiteStream-Mac-Checkout  (2026-12-23)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 5840 nodes · 18411 edges · 356 communities (155 shown, 201 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 1358 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- PlaylistStore
- PlaylistStore.kt
- Billboard.kt
- Context
- Text
- Boomer.kt
- PhoneImport
- SubSearch
- VlcEngine.kt
- stream/Components.kt
- Player
- SportData
- Item
- PlayerScreen
- main
- PlayerScreen.kt
- Intent
- CoreLogicTest
- Log
- MediaItem
- ExoPlayer
- CatchupInfo
- BlockLayoutPage
- AIcon
- .doWork
- EpgCacheLogicTest
- SportTab
- SubSearch.kt
- .load
- .sp
- LiveTab
- CastRow
- SearchScreen
- MediaProbe.kt
- PlayerLogic.kt
- PlaylistExpiry.kt
- XtreamLogic
- .greekChannelNamesEnterSmartPlaylists
- Guide
- LiveSync
- StalkerApi
- StalkerLogic
- Episode
- Test
- Uri
- Composable
- DriveSync
- .parseLines
- Activity
- ProviderLogic
- EpgEntry
- .withTimeouts
- .onPlayerError
- Sport24Logic
- DesktopContext
- AppVpn
- SportUi.kt
- .schedule
- .handle
- SharedPreferences
- .ensure
- JsonReader
- MetaRepo
- TrackGroup
- StalkerLink
- SportHub
- DriveLogic
- EpisodeLogic
- UpdateCardHost
- Backup
- SyncLogic
- Live.kt
- PlaylistCacheIO
- ListImportLogic
- ListImportPage
- LoadLogic
- .page
- PlaylistExpiry
- UpdateLogicTest
- PlayerFacadeChecks
- Ed
- Credits.kt
- TlsFallback
- AddPlaylistScreen
- Recorder
- DataSource
- AvSyncLogic
- PackageManager
- PrivateCats
- HomeParts.kt
- HostFailoverLogicTest
- Color
- AwakeLogicTest
- BoomerPage
- CountryBrowseScreen
- Parental
- Sidebar
- IdAlias
- PlayerIcons.kt
- Config
- Test
- .fromFile
- LangTagLogic
- ChannelMenu
- ChList
- LiveTap
- Nav.kt
- ViewSettings.kt
- BrandMark
- CatOrderLogicTest
- Main.kt
- SportMatch
- .handle
- SubSearchLogic
- PlayerButtonsSection
- StalkerCategoryTest
- Test
- Mem
- .translate
- Test
- MatchLogic
- stream/Secrets.kt
- UpdateCardLogicTest.kt
- buildRows
- .keyOf
- .move
- HostFailover
- Panel
- EngineListener
- Window
- .start
- PillButton
- Xmltv
- CountingOut
- .detect
- desktop-src/Secrets.kt
- .getRetryDelayMsFor
- LiveGenre
- JvmStatic
- JvmStatic
- .isAdult
- GroupSearchTest
- Round18Test
- ForwardingRenderer
- MultiLogicTest
- .merge
- QrCode.kt
- Test
- XtreamApi
- .init
- SportTableDialog
- XtreamExpiryLogic
- ConnectivityManager
- PendingIntent
- AsyncImage
- .normalizeUrl
- SoftAudio.kt
- JsonToken
- IOException
- MainActivity
- Phase
- .move
- General.kt
- .shouldReloadAfterAddClosed
- BrowseScreen
- ListMode
- Test
- Catchup
- KeyCompat
- .box
- PPanelRow
- DefaultLoadControl
- .exclude
- .target
- Field
- .search
- .getSharedPreferences
- FavReorder.kt
- FIcon
- XtreamApi.kt
- ComponentActivity
- TimeIndex
- .shouldShow
- PlayerSync
- Test
- Service
- file
- HomeCountryShortcut
- Keys.kt
- LinePump
- Misc.kt
- .buildOnce
- .check
- Kind
- ScreenAwake.kt
- buildDisplayVersion
- .uptimeMillis
- ResumeLogic
- TapLogic
- NewEpisodes
- .secondaryIndices
- Round22Test
- VoiceSearch.kt
- BgWorkLogicTest.kt
- .inSource
- Test
- PlayerGuide.kt
- St
- doctor.sh
- env.sh
- .makeText
- BackdropTint
- PlayerFacadeTest.kt
- check.sh
- Runnable
- getvalue
- Kind
- Trending
- DialogWindowProvider
- Kind
- R
- .decode
- HomeLayoutDefaults.kt
- exitTo
- .resolve
- graphify-update.sh
- Local
- ProviderEditLogicTest.kt
- LiteStream macOS finalization status
- install-app.sh
- MultiLogic
- .byteLimit
- HomeLayoutDefaultsTest.kt
- Media3ContractTest.kt

## God Nodes (most connected - your core abstractions)
1. `Context` - 783 edges
2. `Item` - 251 edges
3. `Text()` - 219 edges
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
- `AppContent()` --calls--> `CategoriesScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/CategoriesScreen.kt
- `AppContent()` --calls--> `AddPlaylistScreen()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt
- `AppContent()` --calls--> `BoomerHome()`  [INFERRED]
  mac/desktop-src/DesktopRoot.kt → app/src/main/java/com/ipvio/stream/Boomer.kt

## Import Cycles
- None detected.

## Communities (356 total, 201 thin omitted)

### Community 1 - "PlaylistStore.kt"
Cohesion: 0.06
Nodes (4): PlaylistSelectionTransfer, FastGzip, Langs, SubStyle

### Community 2 - "Billboard.kt"
Cohesion: 0.10
Nodes (4): Billboard, PivotSpec, fitScreenInset(), fitScreenInset()

### Community 3 - "Context"
Cohesion: 0.06
Nodes (10): ExistingInstalls, General, Area, LiteStyles, appVersion(), VariantPref, AppVpn, Context (+2 more)

### Community 4 - "Text"
Cohesion: 0.08
Nodes (48): BillboardInfo(), Kicker(), BoomerHome(), BoomerPicker(), BoomerPlayerOverlay(), BoomerPreview(), BoomerTile(), PickRow() (+40 more)

### Community 5 - "Boomer.kt"
Cohesion: 0.11
Nodes (12): DetailFocus, FitCalibration(), HeroCache, HomeReturn, HomeVer, SearchState, PT, RemoteUi (+4 more)

### Community 6 - "PhoneImport"
Cohesion: 0.05
Nodes (12): ProviderConfirmDialog(), PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImport (+4 more)

### Community 7 - "SubSearch"
Cohesion: 0.18
Nodes (4): SubSearch, Result, Sub, SubSearchPanel()

### Community 8 - "VlcEngine.kt"
Cohesion: 0.04
Nodes (11): VlcEngine, MediaEventAdapter, EngineFactory, EngineTrack, OpenOptions, PlayerEngine, TrackKind, AUDIO (+3 more)

### Community 9 - "stream/Components.kt"
Cohesion: 0.14
Nodes (18): Badge(), colorFor(), kindLabel(), LiveCard(), MetaState, PosterCard(), QualityBadge(), qualityOf() (+10 more)

### Community 10 - "Player"
Cohesion: 0.05
Nodes (23): Listener, secondStreamTip(), Listener, collectTracks(), httpStatusOf(), TrackOpt, C, ColorInfo (+15 more)

### Community 11 - "SportData"
Cohesion: 0.12
Nodes (14): SportData, Entrant, Game, League, Sport, Team, HubMemory, HubOverviewModel (+6 more)

### Community 12 - "Item"
Cohesion: 0.08
Nodes (22): billboardFocus(), BrowseReq, PersonScreen(), CatMemory, PersonRef, DetailScreen(), DetailScreenFull(), loadWishboxTexts() (+14 more)

### Community 13 - "PlayerScreen"
Cohesion: 0.06
Nodes (12): favMoveActions(), MenuEntry, MiniSeekDock(), PlayerScreen(), ScrubCard(), SoftAudio, AppSettings, Entry (+4 more)

### Community 14 - "main"
Cohesion: 0.13
Nodes (8): CountryBrowseOrder, HomeCountryShortcuts, App(), Profile, ProfilePicker(), Profiles, App(), main()

### Community 15 - "PlayerScreen.kt"
Cohesion: 0.06
Nodes (15): pipModifier(), SecondStream(), MetaBadge(), applyStyle(), digitOf(), FrameEngine, VideoFrameView(), LocalView (+7 more)

### Community 16 - "Intent"
Cohesion: 0.07
Nodes (7): openExternal(), openTrailer(), ActivityResult, StartActivityForResult, ComponentName, Intent, PingReceiver

### Community 17 - "CoreLogicTest"
Cohesion: 0.06
Nodes (12): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+4 more)

### Community 18 - "Log"
Cohesion: 0.13
Nodes (3): Log, LiveSyncLogicTest, Rec

### Community 19 - "MediaItem"
Cohesion: 0.10
Nodes (7): openStream(), MediaItem, Builder, LocalConfiguration, SubtitleConfiguration, Builder, Builder

### Community 21 - "ExoPlayer"
Cohesion: 0.10
Nodes (3): LiveTimeshift, LiveTimeshift, ExoPlayer

### Community 22 - "CatchupInfo"
Cohesion: 0.13
Nodes (5): CatchupInfo, CatchupLogic, XtreamLive, RestartActivity, CatchupLogicTest

### Community 23 - "BlockLayoutPage"
Cohesion: 0.23
Nodes (7): BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, HomeLayoutPage(), LayoutBlock

### Community 24 - "AIcon"
Cohesion: 0.04
Nodes (48): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+40 more)

### Community 25 - ".doWork"
Cohesion: 0.06
Nodes (10): CalmLogic, PlaylistRefresh, PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, CalmLogicTest (+2 more)

### Community 26 - "EpgCacheLogicTest"
Cohesion: 0.08
Nodes (11): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE, EpgCacheLogicTest, Configuration (+3 more)

### Community 27 - "SportTab"
Cohesion: 0.08
Nodes (14): ScoreOverlayDialog(), SportAlerts, Alert, Snap, SportFavs, SportFix, SportLeagues, SportLogic (+6 more)

### Community 28 - "SubSearch.kt"
Cohesion: 0.08
Nodes (4): AppDns, DnsLogic, Answer, DnsLogicTest

### Community 29 - ".load"
Cohesion: 0.18
Nodes (3): I18nCore, Pat, DictConsistencyTest

### Community 30 - ".sp"
Cohesion: 0.06
Nodes (16): BrowseLangPrefs, BrowsePrefs, CatPrefs, CountryFilterStore, DualPrefs, LiveQuality, GuidePrefs, SidebarPrefs (+8 more)

### Community 31 - "LiveTab"
Cohesion: 0.12
Nodes (21): CatRow(), ChannelLine(), ChannelLineContent(), ChannelLogo(), CountryFlagButton(), FocusedBackdrop(), FocusedNowPanel(), holdJump() (+13 more)

### Community 32 - "CastRow"
Cohesion: 0.39
Nodes (3): CastRow(), PersonCard(), SimilarRow()

### Community 33 - "SearchScreen"
Cohesion: 0.09
Nodes (12): SearchIndex, WordSuggest, KbKey(), MiniChip(), SearchAllTile(), SearchCache, SearchKeyboard(), SearchRow() (+4 more)

### Community 34 - "MediaProbe.kt"
Cohesion: 0.11
Nodes (7): MediaProbe, ProbeLine(), MediaProbeLogic, Audio, Info, Track, Log

### Community 35 - "PlayerLogic.kt"
Cohesion: 0.10
Nodes (17): channelLabel(), cleanEpg(), endClockSec(), fmtDelta(), fmtShort(), fmtTime(), langLabel(), PlaybackErrorCodes (+9 more)

### Community 36 - "PlaylistExpiry.kt"
Cohesion: 0.09
Nodes (24): PlaylistExpiryWorker, Updater, UpdateWorker, Constraints, Builder, CoroutineWorker, ExistingPeriodicWorkPolicy, CANCEL_AND_REENQUEUE (+16 more)

### Community 37 - "XtreamLogic"
Cohesion: 0.19
Nodes (4): XtreamLogic, Acct, Series, XtreamLogicTest

### Community 38 - ".greekChannelNamesEnterSmartPlaylists"
Cohesion: 0.29
Nodes (3): LiveChannelOrderLogic, Move, LiveChannelOrderLogicTest

### Community 39 - "Guide"
Cohesion: 0.15
Nodes (9): epgZone(), fmt(), IntroDb, Seg, GuideSearchDialog(), Guide(), GuideCat, guideCategories() (+1 more)

### Community 40 - "LiveSync"
Cohesion: 0.10
Nodes (5): LiveSync, Channel, Plan, LiveSyncLogic, Rec

### Community 41 - "StalkerApi"
Cohesion: 0.14
Nodes (6): StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session

### Community 42 - "StalkerLogic"
Cohesion: 0.11
Nodes (5): StalkerLogic, ItemRef, SeriesRef, Source, StalkerLogicTest

### Community 43 - "Episode"
Cohesion: 0.16
Nodes (4): Episode, EpisodeTable, StringPool, EpisodeTableTest

### Community 44 - "Test"
Cohesion: 0.16
Nodes (3): UpdateCardLogic, State, UpdateCardLogicTest

### Community 45 - "Uri"
Cohesion: 0.10
Nodes (6): Diag, TapDataSource, TapDataSource, Uri, BaseDataSource, DataSpec

### Community 46 - "Composable"
Cohesion: 0.25
Nodes (13): ClockSample(), ClockText(), PChip(), PClock(), PLiveChip(), PMiniSeek(), PPanelFrame(), PRoundButton() (+5 more)

### Community 47 - "DriveSync"
Cohesion: 0.13
Nodes (15): DriveSync, DeviceCode, DriveException, Reason, GOOGLE, NETWORK, NOT_CONNECTED, NOT_FOUND (+7 more)

### Community 48 - ".parseLines"
Cohesion: 0.15
Nodes (8): M3uParser, Entry, EpRaw, Kinded, LangOf, SeriesAcc, Stats, PlaylistScan

### Community 49 - "Activity"
Cohesion: 0.12
Nodes (5): Activity, ContentResolver, ContextWrapper, AssetManager, Bundle

### Community 50 - "ProviderLogic"
Cohesion: 0.13
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 51 - "EpgEntry"
Cohesion: 0.16
Nodes (7): ArchiveRef, EpgEntry, Epg, EpgNet, LruCache, EpgFull, PlayReq

### Community 52 - ".withTimeouts"
Cohesion: 0.11
Nodes (16): Net, MiniGame(), MiniTeam(), SportAlertHost(), J, SportLeaders, Category, Leader (+8 more)

### Community 53 - ".onPlayerError"
Cohesion: 0.07
Nodes (10): LiveRecoverLogic, DeadLinkLogic, QualityLogic, SegLogic, StallLogic, TrackLogic, isPermanentHttp(), LiveRecoverLogicTest (+2 more)

### Community 54 - "Sport24Logic"
Cohesion: 0.14
Nodes (6): Sport24Guide, State, Sport24Logic, Pool, Row, Sport24LogicTest

### Community 55 - "DesktopContext"
Cohesion: 0.09
Nodes (8): ClipboardManager, ClipData, Item, AudioManager, VideoCapabilities, BuildConfig, DesktopApp, DesktopContext

### Community 56 - "AppVpn"
Cohesion: 0.14
Nodes (7): AppVpn, St, CONNECTING, ERROR, OFF, ON, VpnService

### Community 57 - "SportUi.kt"
Cohesion: 0.12
Nodes (29): DropdownPill(), FilterPill(), featured(), MatchCenterPage(), CompetitionHeader(), DateSelector(), dayTime(), FavoriteButton() (+21 more)

### Community 58 - ".schedule"
Cohesion: 0.19
Nodes (3): Reminders, Reminder, ReminderLogic

### Community 59 - ".handle"
Cohesion: 0.12
Nodes (4): RemoteHub, Play, RemoteLogic, RemoteLogicTest

### Community 60 - "SharedPreferences"
Cohesion: 0.12
Nodes (3): FileSharedPreferences, SharedPreferences, OnSharedPreferenceChangeListener

### Community 63 - "MetaRepo"
Cohesion: 0.11
Nodes (6): rememberFullMeta(), Lang, dbl(), Meta, MetaRepo, Classifier

### Community 64 - "TrackGroup"
Cohesion: 0.10
Nodes (10): Format, TrackGroup, Group, MediaSource, Factory, DefaultMediaSourceFactory, TrackGroupArray, MetadataRetriever (+2 more)

### Community 65 - "StalkerLink"
Cohesion: 0.14
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 66 - "SportHub"
Cohesion: 0.14
Nodes (29): Sport24Tab(), buildOverview(), current(), FeaturedPanel(), groupedGames(), HubCtx, HubLive(), HubOverview() (+21 more)

### Community 67 - "DriveLogic"
Cohesion: 0.12
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 68 - "EpisodeLogic"
Cohesion: 0.19
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 69 - "UpdateCardHost"
Cohesion: 0.16
Nodes (5): AppUpdate, UpdateInfo, UpdateCardHost(), UpdatePromptHost(), WhatsNew

### Community 71 - "SyncLogic"
Cohesion: 0.14
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 72 - "Live.kt"
Cohesion: 0.10
Nodes (8): ReminderReceiver, Notification, Builder, NotificationChannel, NotificationManager, BroadcastReceiver, Manifest, permission

### Community 73 - "PlaylistCacheIO"
Cohesion: 0.15
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 74 - "ListImportLogic"
Cohesion: 0.08
Nodes (10): ListImportLogic, Row, Status, WATCHED, WATCHLIST, ImportedLists, ListImportApply, LiveBundleLogic (+2 more)

### Community 75 - "ListImportPage"
Cohesion: 0.15
Nodes (8): ListImportPage(), rememberLocalNetworkAccess(), RemoteOverlay(), QrImage(), QrWithLabel(), ManagedActivityResultLauncher, rememberLauncherForActivityResult(), ActivityResultContract

### Community 76 - "LoadLogic"
Cohesion: 0.09
Nodes (4): LoadLogic, PartInfo, Pending, LoadLogicTest

### Community 77 - ".page"
Cohesion: 0.11
Nodes (6): MobilePrefs, DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, SettingsReset

### Community 79 - "UpdateLogicTest"
Cohesion: 0.05
Nodes (16): codecName(), PTechOverlay(), BufferLogic, TechText, UpdateLogic, Manifest, SignerVerdict, MATCH (+8 more)

### Community 82 - "Credits.kt"
Cohesion: 0.12
Nodes (17): Cand, Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person (+9 more)

### Community 83 - "TlsFallback"
Cohesion: 0.14
Nodes (7): TlsConsentDialog(), TlsFallback, TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 84 - "AddPlaylistScreen"
Cohesion: 0.11
Nodes (17): AddPlaylistScreen(), BackupFields(), backupList(), PhoneCard(), ProviderChoiceDialog(), Step(), countryName(), LangIntro() (+9 more)

### Community 85 - "Recorder"
Cohesion: 0.19
Nodes (5): LiveBufferSection(), RecordingsList(), Recorder, Rec, RecFile

### Community 86 - "DataSource"
Cohesion: 0.11
Nodes (8): TapAwareDataSource, Factory, TapAwareDataSource, Factory, DataSource, Factory, Factory, TransferListener

### Community 88 - "PackageManager"
Cohesion: 0.12
Nodes (9): UpdateVerify, Signers, ActivityInfo, PackageInfo, PackageManager, NameNotFoundException, ServiceInfo, Signature (+1 more)

### Community 89 - "PrivateCats"
Cohesion: 0.15
Nodes (4): PrivateCats, Snap, privateToggle(), PrivateLogic

### Community 90 - "HomeParts.kt"
Cohesion: 0.07
Nodes (4): FilterIcon(), CardGrid, cardGrid(), DS

### Community 91 - "HostFailoverLogicTest"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 92 - "Color"
Cohesion: 0.14
Nodes (21): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+13 more)

### Community 93 - "AwakeLogicTest"
Cohesion: 0.26
Nodes (3): AwakeLogic, AwakeTags, AwakeLogicTest

### Community 94 - "BoomerPage"
Cohesion: 0.24
Nodes (3): Boomer, BoomerBuilder(), BoomerPage()

### Community 95 - "CountryBrowseScreen"
Cohesion: 0.08
Nodes (23): BrowseCountry, BrowseGroup, CountryBrowseLogic, BrowseHint(), BrowseRow(), countryAction(), countryActions(), CountryBrowseScreen() (+15 more)

### Community 97 - "Sidebar"
Cohesion: 0.39
Nodes (6): enterTo(), MenuIcon(), PhoneSearchItem(), Sidebar(), sidebarPad(), SideItem()

### Community 98 - "IdAlias"
Cohesion: 0.15
Nodes (4): IdAlias, IdAliasLogic, Alias, IdAliasLogicTest

### Community 99 - "PlayerIcons.kt"
Cohesion: 0.07
Nodes (27): drawPIcon(), fillShape(), ln(), PIcon, Aspect, AudioSubs, Channels, Check (+19 more)

### Community 101 - "Test"
Cohesion: 0.15
Nodes (4): PlaylistLogic, PlaylistLogicTest, Runde14ListTest, TitleTextTest

### Community 102 - ".fromFile"
Cohesion: 0.10
Nodes (8): fileUrl(), fileUrl(), ActivityResultContracts, CreateDocument, OpenDocument, RequestPermission, ContextCompat, FileProvider

### Community 105 - "ChList"
Cohesion: 0.26
Nodes (3): ChannelListLogic, ChList, LiveLogicTest

### Community 107 - "Nav.kt"
Cohesion: 0.14
Nodes (10): AppNav, ContentFocus, ContentMemory, DetailReturn, HomeFlags, LastFocus, NavState, restoreFocus() (+2 more)

### Community 108 - "ViewSettings.kt"
Cohesion: 0.40
Nodes (15): ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab(), Img() (+7 more)

### Community 109 - "BrandMark"
Cohesion: 0.15
Nodes (6): BrandMark(), painterResource(), Font(), R, drawable, font

### Community 111 - "Main.kt"
Cohesion: 0.12
Nodes (4): ToastHost(), TrackWindowSize(), DesktopBack, Entry

### Community 112 - "SportMatch"
Cohesion: 0.22
Nodes (12): columns(), lineupItems(), PlayerLine(), SportMatch, Block, Detail, Ev, Form (+4 more)

### Community 113 - ".handle"
Cohesion: 0.08
Nodes (8): CategoriesScreen(), CatReq, CatFavs, CatOrder, HiddenCats, IgnoredGroups, Index, RemoteMore

### Community 114 - "SubSearchLogic"
Cohesion: 0.22
Nodes (4): SubSearchLogic, Hit, Query, SdParse

### Community 115 - "PlayerButtonsSection"
Cohesion: 0.19
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 118 - "Mem"
Cohesion: 0.09
Nodes (4): ImportFiles, CrashLog, Mem, Coil

### Community 121 - "Test"
Cohesion: 0.22
Nodes (3): ImportUrlTest, SportLogicTest, TapLogicTest

### Community 122 - "MatchLogic"
Cohesion: 0.29
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 124 - "UpdateCardLogicTest.kt"
Cohesion: 0.09
Nodes (13): StreamProbe, StreamProbeLogic, Kind, CONNECTION, DNS, HLS, HTTP, INVALID_ADDRESS (+5 more)

### Community 125 - "buildRows"
Cohesion: 0.31
Nodes (6): BoomerData, BoomerLogic, BRow, BTile, buildRows(), vodRow()

### Community 128 - "HostFailover"
Cohesion: 0.15
Nodes (4): HostFailover, DataSourceWrapper, Factory, Health

### Community 129 - "Panel"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 131 - "Window"
Cohesion: 0.16
Nodes (8): Point, Display, Mode, KeyEvent, Window, WindowManager, LayoutParams, WindowSize

### Community 133 - "PillButton"
Cohesion: 0.17
Nodes (24): PillButton(), DonateSection(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), dayLabel() (+16 more)

### Community 134 - "Xmltv"
Cohesion: 0.14
Nodes (3): Xmltv, epgSane(), Xml

### Community 135 - "CountingOut"
Cohesion: 0.18
Nodes (3): CountingOut, CountingStream, TeeReader

### Community 136 - ".detect"
Cohesion: 0.30
Nodes (5): NewEpisodeLogic, Notice, Result, Show, NewEpisodeLogicTest

### Community 138 - ".getRetryDelayMsFor"
Cohesion: 0.13
Nodes (4): IptvLoadErrorPolicy, DefaultLoadErrorHandlingPolicy, LoadErrorHandlingPolicy, LoadErrorInfo

### Community 140 - "JvmStatic"
Cohesion: 0.19
Nodes (4): WindowInsets, WindowInsetsCompat, Type, WindowInsetsControllerCompat

### Community 141 - "JvmStatic"
Cohesion: 0.24
Nodes (3): BgWork, LowPriorityDispatcher, Process

### Community 148 - "QrCode.kt"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 151 - ".init"
Cohesion: 0.48
Nodes (3): SportHubFavs, PlayerFav, TeamFav

### Community 152 - "SportTableDialog"
Cohesion: 0.24
Nodes (5): SportTable, Row, SportTableDialog(), TableClose(), TRow()

### Community 153 - "XtreamExpiryLogic"
Cohesion: 0.21
Nodes (8): XtreamExpiryLogic, Cache, Expiry, State, ACTIVE, EXPIRED, UNKNOWN, UNLIMITED

### Community 154 - "ConnectivityManager"
Cohesion: 0.20
Nodes (5): NetworkCallback, unusedIntentRef(), ConnectivityManager, NetworkCallback, Network

### Community 156 - "AsyncImage"
Cohesion: 0.07
Nodes (39): HostHealthLine(), AppIcon(), BillboardBackdrop(), cardPoster(), hhmm(), FavReorderMenu(), cardBackdrop(), CardRow() (+31 more)

### Community 158 - "SoftAudio.kt"
Cohesion: 0.48
Nodes (4): AudioRendererEventListener, AudioSink, DefaultAudioSink, Builder

### Community 159 - "JsonToken"
Cohesion: 0.15
Nodes (11): JsonToken, BEGIN_ARRAY, BEGIN_OBJECT, BOOLEAN, END_ARRAY, END_DOCUMENT, END_OBJECT, NAME (+3 more)

### Community 160 - "IOException"
Cohesion: 0.11
Nodes (4): Interceptor, IncompletePlaylist, DefaultHttpDataSource, Factory

### Community 162 - "Phase"
Cohesion: 0.18
Nodes (10): Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE, CHECKING, ERROR (+2 more)

### Community 164 - "General.kt"
Cohesion: 0.24
Nodes (3): BootReceiver, DeviceFontFamilyName, Font()

### Community 166 - "BrowseScreen"
Cohesion: 0.10
Nodes (15): BrowseKey, BrowseScreen(), BrowseState, CinemaView(), Facets, facetsOf(), filterAndSort(), FocusCounter() (+7 more)

### Community 167 - "ListMode"
Cohesion: 0.33
Nodes (7): AutoGenresOff(), CatListRow(), CatTile(), isTopEntry(), ListMode(), sortFor(), TileMode()

### Community 172 - "PPanelRow"
Cohesion: 0.36
Nodes (7): PColumnHeader(), PPanelRow(), EpisodesPanel(), EpRow, PChoiceList(), SyncRows(), TracksPanel()

### Community 174 - "DefaultLoadControl"
Cohesion: 0.22
Nodes (3): Builder, DefaultLoadControl, Builder

### Community 177 - "Field"
Cohesion: 0.31
Nodes (5): Field(), focusGlow(), SkeletonBox(), Spinner(), StatusLine()

### Community 178 - ".search"
Cohesion: 0.39
Nodes (3): ChannelSearch, GuideSearchLogic, Hit

### Community 179 - ".getSharedPreferences"
Cohesion: 0.18
Nodes (3): LiveSettings, remove(), LiveSettings

### Community 181 - "FIcon"
Cohesion: 0.22
Nodes (9): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+1 more)

### Community 183 - "ComponentActivity"
Cohesion: 0.31
Nodes (3): findActivity(), MainActivity, ComponentActivity

### Community 186 - "PlayerSync"
Cohesion: 0.31
Nodes (3): PlayerSync, ShiftedText, ShiftedVideo

### Community 188 - "Service"
Cohesion: 0.17
Nodes (3): RecordService, Service, IBinder

### Community 189 - "file"
Cohesion: 0.12
Nodes (6): Build, VERSION, VERSION_CODES, DemoService, JsonChecks, PrefsChecks

### Community 190 - "HomeCountryShortcut"
Cohesion: 0.29
Nodes (3): HomeCountryShortcut, HomeCountryShortcutLogic, HomeCountryShortcutLogicTest

### Community 191 - "Keys.kt"
Cohesion: 0.61
Nodes (4): favKeys(), LongOk, longOkKeys(), menuKeys()

### Community 193 - "Misc.kt"
Cohesion: 0.28
Nodes (4): DecoderCounters, DefaultRenderersFactory, ExoPlaybackException, RenderersFactory

### Community 196 - "Kind"
Cohesion: 0.25
Nodes (8): Kind, CONTAINER, DECODER, FORMAT, HTTP, NETWORK, TIMEOUT, UNKNOWN

### Community 205 - "VoiceSearch.kt"
Cohesion: 0.28
Nodes (3): VoiceSearch, RecognizerIntent, SpeechRecognizer

### Community 210 - "PlayerGuide.kt"
Cohesion: 0.11
Nodes (4): DesignPreview, HeaderFocus, GuideBack, Pulse

### Community 211 - "St"
Cohesion: 0.40
Nodes (5): St, CONNECTING, ERROR, OFF, ON

### Community 212 - "doctor.sh"
Cohesion: 0.70
Nodes (4): fail(), ok(), doctor.sh script, warn()

### Community 213 - "env.sh"
Cohesion: 0.60
Nodes (4): find_java_home(), java_major(), env.sh script, use_java()

### Community 217 - "BackdropTint"
Cohesion: 0.38
Nodes (3): BackdropFade, BackdropTint(), LiveBackdrop()

### Community 220 - "check.sh"
Cohesion: 0.40
Nodes (3): check.sh script, summarize(), build-release.sh script

### Community 222 - "getvalue"
Cohesion: 0.11
Nodes (10): Donate, fillMaxWidth(), HomeEdit, MultiViewLogic, MultiViewScreen(), androidx_size(), ViewLive, DialogProperties() (+2 more)

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, FILE, RECENT, SET, WATCH

### Community 226 - "Kind"
Cohesion: 0.50
Nodes (4): Kind, LIVE, MOVIE, SERIES

### Community 348 - "Local"
Cohesion: 0.50
Nodes (4): Local, FAILED, NONE, OK

### Community 350 - "LiteStream macOS finalization status"
Cohesion: 0.50
Nodes (3): Implemented, LiteStream macOS finalization status, Required verification on macOS

## Knowledge Gaps
- **183 isolated node(s):** `CONNECTION`, `DNS`, `HLS`, `HTTP`, `INVALID_ADDRESS` (+178 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 851 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **201 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Context` connect `Context` to `PlaylistStore`, `PlaylistStore.kt`, `Text`, `Boomer.kt`, `SubSearch`, `Player`, `Item`, `PlayerScreen`, `main`, `PlayerScreen.kt`, `Intent`, `ExoPlayer`, `BlockLayoutPage`, `.doWork`, `SportTab`, `SubSearch.kt`, `.sp`, `MediaProbe.kt`, `PlaylistExpiry.kt`, `LiveSync`, `StalkerApi`, `Uri`, `DriveSync`, `Activity`, `ProviderLogic`, `Sport24Logic`, `DesktopContext`, `AppVpn`, `.schedule`, `.handle`, `.ensure`, `MetaRepo`, `TrackGroup`, `SportHub`, `DriveLogic`, `UpdateCardHost`, `Backup`, `Live.kt`, `ListImportLogic`, `ListImportPage`, `.page`, `PlaylistExpiry`, `Credits.kt`, `TlsFallback`, `Recorder`, `PackageManager`, `PrivateCats`, `BoomerPage`, `CountryBrowseScreen`, `Parental`, `IdAlias`, `Config`, `.fromFile`, `LangTagLogic`, `ChannelMenu`, `ViewSettings.kt`, `.handle`, `PlayerButtonsSection`, `Mem`, `.loadInner`, `.start`, `PillButton`, `Xmltv`, `ConnectivityManager`, `PendingIntent`, `AsyncImage`, `.normalizeUrl`, `SoftAudio.kt`, `IOException`, `MainActivity`, `General.kt`, `BrowseScreen`, `Catchup`, `.exclude`, `.getSharedPreferences`, `FavReorder.kt`, `ComponentActivity`, `file`, `HomeCountryShortcut`, `Misc.kt`, `.buildOnce`, `NewEpisodes`, `VoiceSearch.kt`, `PlayerGuide.kt`, `.makeText`, `getvalue`?**
  _High betweenness centrality (0.451) - this node is a cross-community bridge._
- **Are the 11 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 11 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CONNECTION`, `DNS`, `HLS` to the rest of the system?**
  _183 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `PlaylistStore` be split into smaller, more focused modules?**
  _Cohesion score 0.1253968253968254 - nodes in this community are weakly interconnected._
- **Why does `Item` connect `Item` to `PlaylistStore`, `Text`, `.start`, `stream/Components.kt`, `LiveGenre`, `SportData`, `PlayerScreen`, `.isAdult`, `PlayerScreen.kt`, `CoreLogicTest`, `.merge`, `XtreamApi`, `SportTab`, `AsyncImage`, `.normalizeUrl`, `LiveTab`, `CastRow`, `SearchScreen`, `BrowseScreen`, `ListMode`, `Guide`, `Catchup`, `.greekChannelNamesEnterSmartPlaylists`, `Episode`, `StalkerApi`, `.parseLines`, `.search`, `EpgEntry`, `ProviderLogic`, `Sport24Logic`, `SportUi.kt`, `.handle`, `HomeCountryShortcut`, `MetaRepo`, `SportHub`, `.buildOnce`, `PlaylistCacheIO`, `ListImportLogic`, `NewEpisodes`, `.page`, `.inSource`, `Credits.kt`, `Recorder`, `BackdropTint`, `PrivateCats`, `getvalue`, `CountryBrowseScreen`, `Kind`, `ChannelMenu`, `.handle`, `.loadInner`, `buildRows`?**
  _High betweenness centrality (0.087) - this node is a cross-community bridge._
- **Are the 204 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 204 INFERRED edges - model-reasoned connections that need verification._
- **Should `PlaylistStore.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05924920850293985 - nodes in this community are weakly interconnected._