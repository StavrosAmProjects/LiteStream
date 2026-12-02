# Graph Report - litestream-graphify-future  (2026-12-02)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 4839 nodes · 15460 edges · 209 communities (120 shown, 89 thin omitted)
- Extraction: 92% EXTRACTED · 8% INFERRED · 0% AMBIGUOUS · INFERRED: 1181 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8e9e9cb6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Community 0
- Community 1
- Community 2
- Community 3
- Community 4
- Community 5
- Community 6
- Community 7
- Community 8
- Community 9
- Community 10
- Community 11
- Community 12
- Community 13
- Community 14
- Community 15
- Community 16
- Community 17
- Community 18
- Community 19
- Community 20
- Community 21
- Community 22
- Community 23
- Community 24
- Community 25
- Community 26
- Community 27
- Community 28
- Community 29
- Community 30
- Community 31
- Community 32
- Community 33
- Community 34
- Community 35
- Community 36
- Community 37
- Community 38
- Community 39
- Community 40
- Community 42
- Community 43
- Community 44
- Community 45
- Community 46
- Community 47
- Community 48
- Community 49
- Community 50
- Community 51
- Community 52
- Community 53
- Community 54
- Community 55
- Community 56
- Community 57
- Community 58
- Community 59
- Community 60
- Community 61
- Community 62
- Community 63
- Community 64
- Community 65
- Community 66
- Community 67
- Community 68
- Community 69
- Community 71
- Community 72
- Community 73
- Community 74
- Community 75
- Community 76
- Community 77
- Community 78
- Community 79
- Community 80
- Community 81
- Community 82
- Community 83
- Community 84
- Community 85
- Community 86
- Community 87
- Community 88
- Community 89
- Community 90
- Community 91
- Community 92
- Community 93
- Community 94
- Community 95
- Community 96
- Community 97
- Community 98
- Community 99
- Community 100
- Community 101
- Community 102
- Community 103
- Community 104
- Community 105
- Community 106
- Community 107
- Community 108
- Community 109
- Community 110
- Community 111
- Community 112
- Community 113
- Community 114
- Community 115
- Community 116
- Community 117
- Community 118
- Community 119
- Community 120
- Community 121
- Community 122
- Community 123
- Community 124
- Community 125
- Community 126
- Community 127
- Community 128
- Community 129
- Community 130
- Community 131
- Community 132
- Community 133
- Community 134
- Community 135
- Community 136
- Community 137
- Community 138
- Community 139
- Community 140
- Community 141
- Community 142
- Community 143
- Community 144
- Community 145
- Community 146
- Community 147
- Community 148
- Community 149
- Community 150
- Community 151
- Community 152
- Community 153
- Community 154
- Community 155
- Community 156
- Community 157
- Community 158
- Community 159
- Community 160
- Community 161
- Community 162
- Community 163
- Community 164
- Community 165
- Community 166
- Community 168
- Community 169
- Community 170
- Community 171
- Community 172
- Community 173
- Community 174
- Community 198
- Community 199
- Community 200
- Community 201
- Community 202
- Community 203
- Community 204
- Community 205
- Community 206
- Community 207
- Community 208

## God Nodes (most connected - your core abstractions)
1. `Item` - 254 edges
2. `Text()` - 219 edges
3. `SportData` - 121 edges
4. `PlaylistStore` - 116 edges
5. `PlayerScreen()` - 111 edges
6. `dpx()` - 106 edges
7. `spx()` - 85 edges
8. `LiveTab()` - 76 edges
9. `AIcon` - 69 edges
10. `AppContent()` - 61 edges

## Surprising Connections (you probably didn't know these)
- `PlayerScreen()` --calls--> `speedLabel()`  [INFERRED]
  app/src/main/java/com/ipvio/stream/PlayerScreen.kt → app/src/main/java/com/ipvio/stream/PlayerLogic.kt
- `ScreenAwake` --calls--> `AwakeTags`  [INFERRED]
  app/src/main/java/com/ipvio/stream/ScreenAwake.kt → app/src/main/java/com/ipvio/stream/AwakeLogic.kt
- `PlayerScreen()` --calls--> `IptvLoadErrorPolicy`  [INFERRED]
  app/src/main/java/com/ipvio/stream/PlayerScreen.kt → app/src/main/java/com/ipvio/stream/PlayerNet.kt
- `ZapContext` --references--> `Item`  [EXTRACTED]
  app/src/main/java/com/ipvio/stream/LiveTab.kt → app/src/main/java/com/ipvio/stream/Models.kt
- `FilterPill()` --calls--> `ButtonColors`  [INFERRED]
  app/src/main/java/com/ipvio/stream/Dropdown.kt → app/src/main/java/com/ipvio/stream/Ui.kt

## Import Cycles
- None detected.

## Communities (209 total, 89 thin omitted)

### Community 0 - "Community 0"
Cohesion: 0.05
Nodes (11): Config, KeyCheck, SubSearch, Result, Sub, SubSearchLogic, Hit, Query (+3 more)

### Community 1 - "Community 1"
Cohesion: 0.06
Nodes (12): LiveSync, Channel, Kind, FILE, RECENT, SET, WATCH, Plan (+4 more)

### Community 2 - "Community 2"
Cohesion: 0.16
Nodes (4): DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory

### Community 3 - "Community 3"
Cohesion: 0.07
Nodes (13): BrowseKey, DetailFocus, HeaderFocus, HeroCache, HomeReturn, HomeVer, SearchState, GuideBack (+5 more)

### Community 4 - "Community 4"
Cohesion: 0.06
Nodes (13): BootReceiver, General, Area, LanguageDefaultLogic, Updater, UpdateWorker, CardPreview(), LChip() (+5 more)

### Community 5 - "Community 5"
Cohesion: 0.06
Nodes (17): AppNav, ContentFocus, ContentMemory, DetailReturn, HomeFlags, LastFocus, NavState, restoreFocus() (+9 more)

### Community 6 - "Community 6"
Cohesion: 0.16
Nodes (3): MenuLogic, playbackErrorText(), CoreLogicTest

### Community 7 - "Community 7"
Cohesion: 0.05
Nodes (12): ProviderConfirmDialog(), PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImport (+4 more)

### Community 8 - "Community 8"
Cohesion: 0.11
Nodes (15): hhmm(), fillMaxWidth(), GuideSearchDialog(), MultiViewLogic, MultiViewScreen(), Guide(), GuideCat, guideCategories() (+7 more)

### Community 9 - "Community 9"
Cohesion: 0.13
Nodes (4): ChannelLists, ReminderReceiver, Reminders, ChannelMenu()

### Community 10 - "Community 10"
Cohesion: 0.38
Nodes (4): androidx_size(), MiniGame(), MiniTeam(), SportAlertHost()

### Community 11 - "Community 11"
Cohesion: 0.04
Nodes (12): DropdownPill(), enterTo(), MetaBadge(), PT, MenuIcon(), PhoneSearchItem(), Sidebar(), sidebarPad() (+4 more)

### Community 12 - "Community 12"
Cohesion: 0.13
Nodes (6): Sport24Guide, State, Sport24Logic, Pool, Row, Sport24LogicTest

### Community 13 - "Community 13"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 14 - "Community 14"
Cohesion: 0.18
Nodes (5): buildOverview(), current(), featured(), HubOverviewModel, popularity()

### Community 16 - "Community 16"
Cohesion: 0.07
Nodes (24): AreaSource, countryName(), Facets, facetsOf(), filterAndSort(), ofSource(), sortedByCached(), yearMatches() (+16 more)

### Community 17 - "Community 17"
Cohesion: 0.14
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 18 - "Community 18"
Cohesion: 0.17
Nodes (6): ArchiveRef, EpgEntry, Epg, LruCache, EpgFull, PlayReq

### Community 19 - "Community 19"
Cohesion: 0.08
Nodes (10): ListImportLogic, Row, Status, WATCHED, WATCHLIST, ImportedLists, ListImportApply, LiveBundleLogic (+2 more)

### Community 20 - "Community 20"
Cohesion: 0.06
Nodes (111): HostHealthLine(), AppIcon(), BillboardInfo(), Kicker(), BoomerPlayerOverlay(), PickRow(), BrowseScreen(), CinemaView() (+103 more)

### Community 21 - "Community 21"
Cohesion: 0.10
Nodes (12): StreamProbeLogic, Kind, CONNECTION, DNS, HLS, HTTP, INVALID_ADDRESS, RESPONDS (+4 more)

### Community 22 - "Community 22"
Cohesion: 0.04
Nodes (48): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+40 more)

### Community 23 - "Community 23"
Cohesion: 0.14
Nodes (4): SearchIndex, WordSuggest, SearchCache, SearchLogicTest

### Community 25 - "Community 25"
Cohesion: 0.12
Nodes (7): rememberFullMeta(), Lang, dbl(), EpMeta, Meta, MetaRepo, Classifier

### Community 26 - "Community 26"
Cohesion: 0.08
Nodes (6): loadWishboxTexts(), I18nCore, Pat, DictConsistencyTest, I18nCoreTest, Round18Test

### Community 27 - "Community 27"
Cohesion: 0.13
Nodes (15): HeaderBar(), HeaderTab, NavTab(), RoundHeaderButton(), SearchPill(), TextHeaderButton(), ViewButton(), appVersion() (+7 more)

### Community 28 - "Community 28"
Cohesion: 0.15
Nodes (3): LoadLogic, PartInfo, Pending

### Community 29 - "Community 29"
Cohesion: 0.12
Nodes (27): ClockSample(), ClockText(), PChip(), PClock(), PColumnHeader(), PEndsAt(), PLiveChip(), PMiniSeek() (+19 more)

### Community 30 - "Community 30"
Cohesion: 0.14
Nodes (10): BrandMark(), LangIntro(), LangPicker(), LangSelect(), LangTile(), mb(), PlaylistLoadingOverlay(), SlowHint() (+2 more)

### Community 31 - "Community 31"
Cohesion: 0.19
Nodes (12): cardBackdrop(), CardGrid, cardGrid(), CardRow(), CenterFollow(), ChannelNowRow(), QuickTile, QuickTileCard() (+4 more)

### Community 32 - "Community 32"
Cohesion: 0.19
Nodes (3): PL, PlaylistStore, Extra

### Community 33 - "Community 33"
Cohesion: 0.10
Nodes (28): BillboardBackdrop(), BrowseReq, PersonScreen(), Badge(), cardPoster(), colorFor(), kindLabel(), LiveCard() (+20 more)

### Community 34 - "Community 34"
Cohesion: 0.15
Nodes (6): StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session

### Community 35 - "Community 35"
Cohesion: 0.14
Nodes (3): PlaylistSelectionTransfer, StreamProbe, Trending

### Community 36 - "Community 36"
Cohesion: 0.11
Nodes (17): Cand, Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person (+9 more)

### Community 37 - "Community 37"
Cohesion: 0.11
Nodes (14): cleanEpg(), endClockSec(), fmtDelta(), fmtShort(), fmtTime(), PlaybackErrorCodes, PlayerLocale, PlayerLogic (+6 more)

### Community 38 - "Community 38"
Cohesion: 0.11
Nodes (13): UpdateCardLogic, Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE, CHECKING (+5 more)

### Community 39 - "Community 39"
Cohesion: 0.13
Nodes (5): CatchupInfo, CatchupLogic, XtreamLive, ParsedPlaylist, CatchupLogicTest

### Community 40 - "Community 40"
Cohesion: 0.10
Nodes (5): StalkerLogic, ItemRef, SeriesRef, Source, StalkerLogicTest

### Community 42 - "Community 42"
Cohesion: 0.20
Nodes (4): DriveSync, DeviceCode, DriveException, Remote

### Community 43 - "Community 43"
Cohesion: 0.10
Nodes (8): PlaylistRefresh, PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, PlaylistRefreshLogicTest, SettingsLogicTest

### Community 44 - "Community 44"
Cohesion: 0.12
Nodes (23): PillButton(), CatRow(), ChannelLine(), ChannelLineContent(), ChannelLogo(), CountryFlagButton(), FocusedBackdrop(), FocusedNowPanel() (+15 more)

### Community 45 - "Community 45"
Cohesion: 0.11
Nodes (4): RemoteHub, Play, RemoteLogic, RemoteLogicTest

### Community 46 - "Community 46"
Cohesion: 0.13
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 47 - "Community 47"
Cohesion: 0.06
Nodes (25): BrowseCountry, BrowseGroup, CountryBrowseLogic, CountryBrowseOrder, CountryBrowseOrderLogic, BrowseRow(), countryAction(), countryActions() (+17 more)

### Community 49 - "Community 49"
Cohesion: 0.15
Nodes (4): SportLogic, Cat, Slot, Round22Test

### Community 50 - "Community 50"
Cohesion: 0.11
Nodes (3): LiveTap, LiveTaps, TapLogic

### Community 51 - "Community 51"
Cohesion: 0.11
Nodes (7): MediaProbe, ProbeLine(), MediaProbeLogic, Audio, Info, Track, langLabel()

### Community 53 - "Community 53"
Cohesion: 0.13
Nodes (6): Entry, Langs, QualityStore, ResumeLog, SubStyle, WatchStore

### Community 54 - "Community 54"
Cohesion: 0.15
Nodes (3): MultiLogic, MultiLogicTest, Round21Test

### Community 55 - "Community 55"
Cohesion: 0.20
Nodes (4): AppUpdate, UpdateInfo, UpdateCardHost(), UpdatePromptHost()

### Community 57 - "Community 57"
Cohesion: 0.14
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 58 - "Community 58"
Cohesion: 0.13
Nodes (7): PersonRef, DetailScreenFull(), EpisodeLogic, Group, TmdbSeason, Sources, EpisodeLogicTest

### Community 59 - "Community 59"
Cohesion: 0.08
Nodes (19): Episode, EpisodeTable, EpTitles, Kind, LIVE, MOVIE, SERIES, M3uParser (+11 more)

### Community 60 - "Community 60"
Cohesion: 0.15
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 61 - "Community 61"
Cohesion: 0.08
Nodes (15): AppVpn, St, CONNECTING, ERROR, OFF, ON, focusGlow(), shimmerColor() (+7 more)

### Community 62 - "Community 62"
Cohesion: 0.12
Nodes (10): UpdateLogic, Manifest, SignerVerdict, MATCH, MISMATCH, UNKNOWN, VersionProblem, CODE_MISMATCH (+2 more)

### Community 63 - "Community 63"
Cohesion: 0.13
Nodes (9): SportFavs, SportFix, SportLeagues, FixRow(), HubSportRow(), SportCard(), SportChannelTile(), SportRow() (+1 more)

### Community 64 - "Community 64"
Cohesion: 0.09
Nodes (4): CountingOut, CountingStream, FastGzip, TeeReader

### Community 65 - "Community 65"
Cohesion: 0.11
Nodes (5): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test

### Community 66 - "Community 66"
Cohesion: 0.06
Nodes (29): EpgNet, Net, Entrant, Game, League, Team, J, SportLeaders (+21 more)

### Community 67 - "Community 67"
Cohesion: 0.07
Nodes (8): PivotSpec, fitScreenInset(), ArtPlaceholder(), iconOf(), initialsOf(), Pulse, rememberPulse(), screenEnter()

### Community 68 - "Community 68"
Cohesion: 0.50
Nodes (4): Local, FAILED, NONE, OK

### Community 69 - "Community 69"
Cohesion: 0.08
Nodes (25): concurrency, cancel-in-progress, group, GH_TOKEN, OWNER, REPOSITORY, jobs, sync (+17 more)

### Community 72 - "Community 72"
Cohesion: 0.19
Nodes (10): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+2 more)

### Community 74 - "Community 74"
Cohesion: 0.15
Nodes (5): LiveBufferSection(), RecordingsList(), LiveSettings, MobilePrefs, SettingsReset

### Community 75 - "Community 75"
Cohesion: 0.28
Nodes (4): Boomer, BoomerBuilder(), BoomerPage(), BoomerPicker()

### Community 76 - "Community 76"
Cohesion: 0.20
Nodes (6): NewEpisodeLogic, Notice, Result, Show, NewEpisodes, NewEpisodeLogicTest

### Community 78 - "Community 78"
Cohesion: 0.14
Nodes (4): fileUrl(), TapAwareDataSource, Factory, TapDataSource

### Community 79 - "Community 79"
Cohesion: 0.28
Nodes (16): CatPrefs, ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab() (+8 more)

### Community 80 - "Community 80"
Cohesion: 0.10
Nodes (21): PIcon, Aspect, AudioSubs, Channels, Check, Chevron, Close, Episodes (+13 more)

### Community 81 - "Community 81"
Cohesion: 0.15
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 82 - "Community 82"
Cohesion: 0.12
Nodes (4): PlaylistLogic, AskAgain, Built, PlaylistLogicTest

### Community 83 - "Community 83"
Cohesion: 0.25
Nodes (3): Recorder, Rec, RecFile

### Community 84 - "Community 84"
Cohesion: 0.26
Nodes (11): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+3 more)

### Community 86 - "Community 86"
Cohesion: 0.12
Nodes (6): QualityLogic, SegLogic, StallLogic, TrackLogic, PlaybackLogicTest, SegLogicTest

### Community 87 - "Community 87"
Cohesion: 0.18
Nodes (4): App(), Parental, PinGuard, ProfilePicker()

### Community 88 - "Community 88"
Cohesion: 0.10
Nodes (19): BASE_SHA, HEAD_SHA, jobs, test-change-warning, name, on, pull_request, permissions (+11 more)

### Community 89 - "Community 89"
Cohesion: 0.14
Nodes (6): ListImportPage(), rememberLocalNetworkAccess(), RemoteOverlay(), QrImage(), QrWithLabel(), TransferSection()

### Community 90 - "Community 90"
Cohesion: 0.14
Nodes (3): Calm, CalmLogic, CalmLogicTest

### Community 93 - "Community 93"
Cohesion: 0.06
Nodes (17): HomeCountryShortcut, HomeCountryShortcutLogic, BlockLayout, BlockLayoutPage(), BoomerLayout, ClockWidget(), HomeCountryShortcuts, HomeEdit (+9 more)

### Community 96 - "Community 96"
Cohesion: 0.18
Nodes (20): Donate, DonateSection(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), dayLabel() (+12 more)

### Community 99 - "Community 99"
Cohesion: 0.13
Nodes (5): pipModifier(), SecondStream(), Listener, secondStreamTip(), SoftAudio

### Community 100 - "Community 100"
Cohesion: 0.26
Nodes (3): ResumeLogic, EpPos, EpProgress

### Community 101 - "Community 101"
Cohesion: 0.11
Nodes (7): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE, EpgCacheLogicTest

### Community 102 - "Community 102"
Cohesion: 0.23
Nodes (4): ChannelListLogic, ChList, ChannelOverlay(), LiveLogicTest

### Community 105 - "Community 105"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 107 - "Community 107"
Cohesion: 0.18
Nodes (3): LoadFun, ParseStop, LoadLogicTest

### Community 108 - "Community 108"
Cohesion: 0.37
Nodes (4): ScoreOverlayDialog(), SportAlerts, Alert, Snap

### Community 112 - "Community 112"
Cohesion: 0.29
Nodes (6): drawPIcon(), fillShape(), ln(), PlayerIcon(), starPath(), strokeShape()

### Community 114 - "Community 114"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 116 - "Community 116"
Cohesion: 0.44
Nodes (3): SportHubFavs, PlayerFav, TeamFav

### Community 117 - "Community 117"
Cohesion: 0.13
Nodes (3): DeadLinkLogic, isPermanentHttp(), Listener

### Community 118 - "Community 118"
Cohesion: 0.05
Nodes (39): concurrency, cancel-in-progress, group, GH_TOKEN, GOOGLE_CLIENT_ID, GOOGLE_CLIENT_SECRET, KEY_ALIAS, KEY_PASSWORD (+31 more)

### Community 119 - "Community 119"
Cohesion: 0.26
Nodes (3): AwakeLogic, AwakeTags, AwakeLogicTest

### Community 122 - "Community 122"
Cohesion: 0.20
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 124 - "Community 124"
Cohesion: 0.18
Nodes (5): FavFocus, favMoveActions(), FavReorderMenu(), followFav(), Library

### Community 131 - "Community 131"
Cohesion: 0.11
Nodes (8): AddPlaylistScreen(), BackupFields(), backupList(), PhoneCard(), ProviderChoiceDialog(), Step(), CountryFilterStore, ImportFiles

### Community 132 - "Community 132"
Cohesion: 0.33
Nodes (5): channelLabel(), collectTracks(), httpStatusOf(), trackLabel(), TrackOpt

### Community 133 - "Community 133"
Cohesion: 0.20
Nodes (3): HostFailover, Health, Interceptor

### Community 134 - "Community 134"
Cohesion: 0.17
Nodes (10): BoomerChips(), BoomerData, BoomerHome(), BoomerLogic, BoomerPreview(), BoomerTile(), BRow, BTile (+2 more)

### Community 135 - "Community 135"
Cohesion: 0.24
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 136 - "Community 136"
Cohesion: 0.22
Nodes (3): TitleText, Runde14ListTest, TitleTextTest

### Community 138 - "Community 138"
Cohesion: 0.16
Nodes (10): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+2 more)

### Community 140 - "Community 140"
Cohesion: 0.13
Nodes (5): codecName(), PTechOverlay(), BufferLogic, TechText, Round17Test

### Community 143 - "Community 143"
Cohesion: 0.21
Nodes (6): AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette

### Community 144 - "Community 144"
Cohesion: 0.10
Nodes (19): runs-on, steps, jobs, build, name, on, pull_request, push (+11 more)

### Community 146 - "Community 146"
Cohesion: 0.39
Nodes (3): ChannelSearch, GuideSearchLogic, Hit

### Community 147 - "Community 147"
Cohesion: 0.61
Nodes (4): favKeys(), LongOk, longOkKeys(), menuKeys()

### Community 148 - "Community 148"
Cohesion: 0.06
Nodes (7): AppDns, DnsLogic, Answer, LinePump, Fail, DnsSection(), DnsLogicTest

### Community 153 - "Community 153"
Cohesion: 0.20
Nodes (3): ImportUrlTest, SportLogicTest, TapLogicTest

### Community 154 - "Community 154"
Cohesion: 0.22
Nodes (4): epgZone(), fmt(), IntroDb, Seg

### Community 155 - "Community 155"
Cohesion: 0.33
Nodes (6): Reason, GOOGLE, NETWORK, NOT_CONNECTED, NOT_FOUND, TOO_BIG

### Community 156 - "Community 156"
Cohesion: 0.38
Nodes (3): BackdropFade, BackdropTint(), LiveBackdrop()

### Community 160 - "Community 160"
Cohesion: 0.27
Nodes (5): TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 161 - "Community 161"
Cohesion: 0.29
Nodes (3): LiveChannelOrderLogic, Move, LiveChannelOrderLogicTest

### Community 162 - "Community 162"
Cohesion: 0.40
Nodes (5): SignIn, CONNECTED, DENIED, EXPIRED, FAILED

### Community 172 - "Community 172"
Cohesion: 0.27
Nodes (3): BgWork, LowPriorityDispatcher, Runnable

### Community 198 - "Community 198"
Cohesion: 0.39
Nodes (3): CastRow(), PersonCard(), SimilarRow()

### Community 202 - "Community 202"
Cohesion: 0.53
Nodes (3): ArchiveColumn(), ArchivePanel(), ArchiveRow()

## Knowledge Gaps
- **149 isolated node(s):** `FILE`, `RECENT`, `SET`, `WATCH`, `ARCHIVE` (+144 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 600 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **89 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Item` connect `Community 16` to `Community 2`, `Community 5`, `Community 134`, `Community 6`, `Community 8`, `Community 9`, `Community 12`, `Community 145`, `Community 146`, `Community 18`, `Community 20`, `Community 19`, `Community 17`, `Community 23`, `Community 25`, `Community 153`, `Community 156`, `Community 29`, `Community 31`, `Community 32`, `Community 33`, `Community 161`, `Community 34`, `Community 36`, `Community 165`, `Community 39`, `Community 44`, `Community 45`, `Community 47`, `Community 48`, `Community 49`, `Community 53`, `Community 54`, `Community 56`, `Community 58`, `Community 59`, `Community 63`, `Community 67`, `Community 198`, `Community 71`, `Community 72`, `Community 70`, `Community 202`, `Community 203`, `Community 76`, `Community 81`, `Community 82`, `Community 83`, `Community 92`, `Community 93`, `Community 99`, `Community 102`, `Community 109`, `Community 113`, `Community 124`, `Community 125`?**
  _High betweenness centrality (0.191) - this node is a cross-community bridge._
- **Are the 15 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 15 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FILE`, `RECENT`, `SET` to the rest of the system?**
  _149 weakly-connected nodes found - possible missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.05087719298245614 - nodes in this community are weakly interconnected._
- **Why does `PlayerScreen()` connect `Community 29` to `Community 128`, `Community 0`, `Community 130`, `Community 3`, `Community 2`, `Community 5`, `Community 132`, `Community 8`, `Community 9`, `Community 140`, `Community 16`, `Community 18`, `Community 19`, `Community 20`, `Community 21`, `Community 151`, `Community 24`, `Community 25`, `Community 154`, `Community 34`, `Community 37`, `Community 39`, `Community 40`, `Community 171`, `Community 44`, `Community 172`, `Community 56`, `Community 61`, `Community 65`, `Community 201`, `Community 202`, `Community 205`, `Community 206`, `Community 80`, `Community 83`, `Community 96`, `Community 98`, `Community 99`, `Community 102`, `Community 104`, `Community 108`, `Community 111`, `Community 112`, `Community 117`, `Community 119`, `Community 124`?**
  _High betweenness centrality (0.130) - this node is a cross-community bridge._
- **Are the 204 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 204 INFERRED edges - model-reasoned connections that need verification._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.06498363721365123 - nodes in this community are weakly interconnected._