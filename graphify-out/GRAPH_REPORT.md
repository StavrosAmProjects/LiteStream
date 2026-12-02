# Graph Report - litestream-graphify-locked  (2026-12-02)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 4502 nodes · 14623 edges · 198 communities (117 shown, 81 thin omitted)
- Extraction: 92% EXTRACTED · 8% INFERRED · 0% AMBIGUOUS · INFERRED: 1147 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `38d07314`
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
- Community 70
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

## God Nodes (most connected - your core abstractions)
1. `Item` - 245 edges
2. `Text()` - 216 edges
3. `SportData` - 121 edges
4. `PlaylistStore` - 116 edges
5. `PlayerScreen()` - 111 edges
6. `dpx()` - 106 edges
7. `spx()` - 84 edges
8. `LiveTab()` - 76 edges
9. `AIcon` - 69 edges
10. `AppContent()` - 61 edges

## Surprising Connections (you probably didn't know these)
- `PlayerScreen()` --calls--> `speedLabel()`  [INFERRED]
  app/src/main/java/com/ipvio/stream/PlayerScreen.kt → app/src/main/java/com/ipvio/stream/PlayerLogic.kt
- `AddPlaylistScreen()` --calls--> `CountryFilterScreen()`  [INFERRED]
  app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt → app/src/main/java/com/ipvio/stream/CountryFilterScreen.kt
- `AddPlaylistScreen()` --calls--> `Text()`  [INFERRED]
  app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt → app/src/main/java/com/ipvio/stream/Lang.kt
- `AddPlaylistScreen()` --calls--> `rememberLocalNetworkAccess()`  [INFERRED]
  app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt → app/src/main/java/com/ipvio/stream/LocalNetworkPermission.kt
- `AddPlaylistScreen()` --calls--> `PhoneImport`  [INFERRED]
  app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt → app/src/main/java/com/ipvio/stream/PhoneImport.kt

## Import Cycles
- None detected.

## Communities (198 total, 81 thin omitted)

### Community 0 - "Community 0"
Cohesion: 0.05
Nodes (11): Config, KeyCheck, SubSearch, Result, Sub, SubSearchLogic, Hit, Query (+3 more)

### Community 1 - "Community 1"
Cohesion: 0.06
Nodes (12): LiveSync, Channel, Kind, FILE, RECENT, SET, WATCH, Plan (+4 more)

### Community 2 - "Community 2"
Cohesion: 0.05
Nodes (12): DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, DeadLinkLogic, QualityLogic, SegLogic, StallLogic (+4 more)

### Community 3 - "Community 3"
Cohesion: 0.10
Nodes (11): DetailFocus, HeroCache, HomeReturn, HomeVer, SearchState, ChannelLogo(), LiveSource, RowDims (+3 more)

### Community 4 - "Community 4"
Cohesion: 0.05
Nodes (14): BrowsePrefs, CatPrefs, General, Area, LanguageDefaultLogic, Updater, UpdateWorker, CardPreview() (+6 more)

### Community 5 - "Community 5"
Cohesion: 0.07
Nodes (8): PlaylistError, TempCounter, XtreamApi, XtreamLogic, Acct, Series, Round21Test, XtreamLogicTest

### Community 6 - "Community 6"
Cohesion: 0.06
Nodes (12): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+4 more)

### Community 7 - "Community 7"
Cohesion: 0.07
Nodes (8): PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, PhoneImportTest, PhoneTransferTest

### Community 8 - "Community 8"
Cohesion: 0.08
Nodes (31): dayLabel(), fmt(), hhmm(), SportData, Entrant, Game, League, Sport (+23 more)

### Community 9 - "Community 9"
Cohesion: 0.08
Nodes (9): ChannelLists, ReminderReceiver, Reminders, ChannelListLogic, ChList, Reminder, ReminderLogic, ChannelMenu() (+1 more)

### Community 10 - "Community 10"
Cohesion: 0.14
Nodes (6): Donate, fillMaxWidth(), HomeEdit, RemoteUi, androidx_size(), ViewLive

### Community 11 - "Community 11"
Cohesion: 0.05
Nodes (4): FilterIcon(), MetaBadge(), PT, DS

### Community 12 - "Community 12"
Cohesion: 0.07
Nodes (10): SettingsLogic, Zone, UpdatePlan, Sport24Guide, State, Sport24Logic, Pool, Row (+2 more)

### Community 13 - "Community 13"
Cohesion: 0.06
Nodes (9): backupsValid(), HostFailover, DataSourceWrapper, Factory, Health, Interceptor, HostFailoverLogic, IptvLoadErrorPolicy (+1 more)

### Community 14 - "Community 14"
Cohesion: 0.11
Nodes (5): DesignPreview, BootReceiver, HeaderFocus, featuredBrush(), teamColor()

### Community 15 - "Community 15"
Cohesion: 0.11
Nodes (43): BoomerHome(), BoomerPicker(), BoomerPlayerOverlay(), BoomerPreview(), BoomerTile(), PickRow(), Design, dpx() (+35 more)

### Community 16 - "Community 16"
Cohesion: 0.07
Nodes (27): AreaSource, billboardFocus(), BoomerData, BoomerLogic, BRow, BTile, buildRows(), vodRow() (+19 more)

### Community 17 - "Community 17"
Cohesion: 0.09
Nodes (8): MatchLogic, Candidate, ProviderInfo, ProviderLogic, Acct, Info, MatchLogicTest, ProviderLogicTest

### Community 18 - "Community 18"
Cohesion: 0.08
Nodes (19): EpgEntry, Epg, LruCache, EpgFull, GuideSearchDialog(), ChannelLine(), ChannelLineContent(), holdJump() (+11 more)

### Community 19 - "Community 19"
Cohesion: 0.08
Nodes (10): ListImportLogic, Row, Status, WATCHED, WATCHLIST, ImportedLists, ListImportApply, LiveBundleLogic (+2 more)

### Community 20 - "Community 20"
Cohesion: 0.14
Nodes (29): epgZone(), Sport24Tab(), FeaturedPanel(), groupedGames(), HubCtx, HubLive(), HubOverview(), HubSchedule() (+21 more)

### Community 21 - "Community 21"
Cohesion: 0.07
Nodes (24): EpgNet, Net, columns(), SportMatch, Block, Detail, Ev, Form (+16 more)

### Community 22 - "Community 22"
Cohesion: 0.04
Nodes (49): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+41 more)

### Community 23 - "Community 23"
Cohesion: 0.07
Nodes (13): SearchIndex, WordSuggest, KbKey(), MiniChip(), SearchAllTile(), SearchCache, SearchKeyboard(), SearchRow() (+5 more)

### Community 24 - "Community 24"
Cohesion: 0.12
Nodes (3): AppSettings, History, Library

### Community 25 - "Community 25"
Cohesion: 0.13
Nodes (8): MetaState, rememberMetaState(), rememberFullMeta(), Lang, dbl(), EpMeta, Meta, MetaRepo

### Community 26 - "Community 26"
Cohesion: 0.09
Nodes (6): loadWishboxTexts(), I18nCore, Pat, DictConsistencyTest, I18nCoreTest, Round18Test

### Community 27 - "Community 27"
Cohesion: 0.08
Nodes (23): BoomerChips(), FitCalibration(), HeaderBar(), HeaderTab, NavTab(), RoundHeaderButton(), SearchPill(), TextHeaderButton() (+15 more)

### Community 28 - "Community 28"
Cohesion: 0.09
Nodes (6): LoadFun, LoadLogic, PartInfo, Pending, ParseStop, LoadLogicTest

### Community 29 - "Community 29"
Cohesion: 0.11
Nodes (28): IntroDb, Seg, ClockSample(), ClockText(), PChip(), PClock(), PColumnHeader(), PLiveChip() (+20 more)

### Community 30 - "Community 30"
Cohesion: 0.09
Nodes (20): AddPlaylistScreen(), BackupFields(), backupList(), HostHealthLine(), PhoneCard(), ProviderChoiceDialog(), ProviderConfirmDialog(), Step() (+12 more)

### Community 31 - "Community 31"
Cohesion: 0.10
Nodes (29): AppIcon(), Badge(), cardPoster(), colorFor(), RatingBadge(), EpisodeRow(), SeasonEntry(), cardBackdrop() (+21 more)

### Community 33 - "Community 33"
Cohesion: 0.09
Nodes (22): BillboardBackdrop(), BillboardInfo(), Kicker(), CastRow(), PersonCard(), PersonScreen(), SimilarRow(), kindLabel() (+14 more)

### Community 34 - "Community 34"
Cohesion: 0.13
Nodes (6): StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session

### Community 36 - "Community 36"
Cohesion: 0.11
Nodes (17): Cand, Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person (+9 more)

### Community 37 - "Community 37"
Cohesion: 0.12
Nodes (13): cleanEpg(), endClockSec(), fmtDelta(), fmtShort(), fmtTime(), PlaybackErrorCodes, PlayerLogic, qualityName() (+5 more)

### Community 38 - "Community 38"
Cohesion: 0.11
Nodes (14): UpdateCardHost(), UpdateCardLogic, Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE (+6 more)

### Community 39 - "Community 39"
Cohesion: 0.14
Nodes (4): CatchupInfo, CatchupLogic, XtreamLive, CatchupLogicTest

### Community 40 - "Community 40"
Cohesion: 0.12
Nodes (5): StalkerLogic, ItemRef, SeriesRef, Source, StalkerLogicTest

### Community 42 - "Community 42"
Cohesion: 0.18
Nodes (5): DriveSync, DeviceCode, DriveException, Remote, Secrets

### Community 43 - "Community 43"
Cohesion: 0.13
Nodes (11): ArchiveRef, Episode, EpisodeTable, EpTitles, ParsedPlaylist, pickVariant(), PlaylistScan, StringPool (+3 more)

### Community 44 - "Community 44"
Cohesion: 0.11
Nodes (13): LiveChannelOrderLogic, Move, LiveGenre, Genre, CatRow(), CountryFlagButton(), FocusedBackdrop(), FocusedNowPanel() (+5 more)

### Community 45 - "Community 45"
Cohesion: 0.12
Nodes (4): RemoteHub, Play, RemoteLogic, RemoteLogicTest

### Community 46 - "Community 46"
Cohesion: 0.13
Nodes (8): Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed, SyncLogicTest

### Community 47 - "Community 47"
Cohesion: 0.15
Nodes (9): BrowseCountry, CountryFilterLogic, CountryFilterScreen(), filterCountryLabel(), FilterHint(), FilterPane(), FilterPreviewRow(), FilterRow() (+1 more)

### Community 48 - "Community 48"
Cohesion: 0.14
Nodes (3): IgnoredGroups, Index, RemoteMore

### Community 49 - "Community 49"
Cohesion: 0.10
Nodes (7): SportLogic, Cat, Slot, SportWatch, Hit, SportLogicTest, Round22Test

### Community 50 - "Community 50"
Cohesion: 0.10
Nodes (3): LiveTap, LiveTaps, isPermanentHttp()

### Community 51 - "Community 51"
Cohesion: 0.09
Nodes (4): pipModifier(), applyStyle(), digitOf(), findActivity()

### Community 53 - "Community 53"
Cohesion: 0.09
Nodes (10): CatMemory, AppContent(), Classifier, Entry, Genres, Langs, QualityStore, ResumeLog (+2 more)

### Community 54 - "Community 54"
Cohesion: 0.11
Nodes (5): MultiLogic, TapLogic, ImportUrlTest, MultiLogicTest, TapLogicTest

### Community 55 - "Community 55"
Cohesion: 0.24
Nodes (3): AppUpdate, UpdateInfo, UpdatePromptHost()

### Community 56 - "Community 56"
Cohesion: 0.14
Nodes (5): Catchup, Saved, ArchiveColumn(), ArchivePanel(), ArchiveRow()

### Community 57 - "Community 57"
Cohesion: 0.14
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 58 - "Community 58"
Cohesion: 0.18
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 59 - "Community 59"
Cohesion: 0.17
Nodes (6): M3uParser, Entry, EpRaw, LangOf, SeriesAcc, Stats

### Community 60 - "Community 60"
Cohesion: 0.14
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 61 - "Community 61"
Cohesion: 0.14
Nodes (18): PillButton(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), NameDialog(), ConfirmPill() (+10 more)

### Community 62 - "Community 62"
Cohesion: 0.09
Nodes (11): UpdateLogic, Manifest, SignerVerdict, MATCH, MISMATCH, UNKNOWN, VersionProblem, CODE_MISMATCH (+3 more)

### Community 63 - "Community 63"
Cohesion: 0.18
Nodes (9): SportFavs, SportFix, SportLeagues, FixRow(), HubSportRow(), SportCard(), SportChannelTile(), SportRow() (+1 more)

### Community 64 - "Community 64"
Cohesion: 0.09
Nodes (3): CountingStream, FastGzip, TeeReader

### Community 65 - "Community 65"
Cohesion: 0.12
Nodes (5): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test

### Community 66 - "Community 66"
Cohesion: 0.15
Nodes (12): J, SportLeaders, Category, Leader, SportPlayer, Detail, SportStandings, Group (+4 more)

### Community 67 - "Community 67"
Cohesion: 0.10
Nodes (3): Billboard, PivotSpec, fitScreenInset()

### Community 68 - "Community 68"
Cohesion: 0.21
Nodes (5): Extra, Local, FAILED, NONE, OK

### Community 69 - "Community 69"
Cohesion: 0.08
Nodes (25): concurrency, cancel-in-progress, group, GH_TOKEN, OWNER, REPOSITORY, jobs, sync (+17 more)

### Community 71 - "Community 71"
Cohesion: 0.17
Nodes (5): BrowseKey, BrowseReq, BrowseState, Facets, StalkerMore

### Community 72 - "Community 72"
Cohesion: 0.20
Nodes (10): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+2 more)

### Community 74 - "Community 74"
Cohesion: 0.18
Nodes (5): DualPrefs, LiveBufferSection(), RecordingsList(), LiveSettings, SettingsReset

### Community 75 - "Community 75"
Cohesion: 0.29
Nodes (3): Boomer, BoomerBuilder(), BoomerPage()

### Community 76 - "Community 76"
Cohesion: 0.20
Nodes (6): NewEpisodeLogic, Notice, Result, Show, NewEpisodes, NewEpisodeLogicTest

### Community 77 - "Community 77"
Cohesion: 0.14
Nodes (4): LangFilter, LiveMemory, GuidePrefs, SidebarPrefs

### Community 78 - "Community 78"
Cohesion: 0.14
Nodes (4): fileUrl(), TapAwareDataSource, Factory, TapDataSource

### Community 79 - "Community 79"
Cohesion: 0.37
Nodes (15): ViewChip(), Bar(), CardsTab(), CategoriesTab(), Chips(), GridTab(), HomeTab(), Img() (+7 more)

### Community 80 - "Community 80"
Cohesion: 0.10
Nodes (21): PIcon, Aspect, AudioSubs, Channels, Check, Chevron, Close, Episodes (+13 more)

### Community 81 - "Community 81"
Cohesion: 0.19
Nodes (4): PlaylistCacheIO, Cached, Head, PlaylistCacheTest

### Community 82 - "Community 82"
Cohesion: 0.16
Nodes (3): PlaylistLogic, AskAgain, PlaylistLogicTest

### Community 83 - "Community 83"
Cohesion: 0.25
Nodes (3): Recorder, Rec, RecFile

### Community 84 - "Community 84"
Cohesion: 0.26
Nodes (11): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+3 more)

### Community 86 - "Community 86"
Cohesion: 0.14
Nodes (10): AppNav, ContentFocus, ContentMemory, DetailReturn, HomeFlags, LastFocus, NavState, restoreFocus() (+2 more)

### Community 87 - "Community 87"
Cohesion: 0.23
Nodes (3): Parental, PinGuard, ProfilePicker()

### Community 88 - "Community 88"
Cohesion: 0.10
Nodes (19): BASE_SHA, HEAD_SHA, jobs, test-change-warning, name, on, pull_request, permissions (+11 more)

### Community 89 - "Community 89"
Cohesion: 0.13
Nodes (5): ListImportPage(), rememberLocalNetworkAccess(), RemoteOverlay(), QrImage(), QrWithLabel()

### Community 90 - "Community 90"
Cohesion: 0.16
Nodes (11): BrowseScreen(), CinemaView(), FocusCounter(), enterTo(), CardGrid, cardGrid(), MenuIcon(), PhoneSearchItem() (+3 more)

### Community 93 - "Community 93"
Cohesion: 0.26
Nodes (7): BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, HomeLayoutPage(), LayoutBlock

### Community 96 - "Community 96"
Cohesion: 0.29
Nodes (11): DonateSection(), CatchupSection(), ChannelListsSection(), DeadLinksSection(), ReminderSettingsSection(), SourceSettingsSection(), TrackSettingsSection(), Hint() (+3 more)

### Community 97 - "Community 97"
Cohesion: 0.20
Nodes (3): HomeCountryShortcut, HomeCountryShortcutLogic, HomeCountryShortcutLogicTest

### Community 99 - "Community 99"
Cohesion: 0.15
Nodes (4): SecondStream(), Listener, secondStreamTip(), SoftAudio

### Community 100 - "Community 100"
Cohesion: 0.26
Nodes (3): ResumeLogic, EpPos, EpProgress

### Community 102 - "Community 102"
Cohesion: 0.21
Nodes (12): BrowseGroup, BrowseHint(), BrowseRow(), countryAction(), countryActions(), CountryBrowseScreen(), countryLabel(), CountryPane() (+4 more)

### Community 104 - "Community 104"
Cohesion: 0.26
Nodes (3): LiveTimeshift, openStream(), Runnable

### Community 105 - "Community 105"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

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
Cohesion: 0.38
Nodes (3): SportHubFavs, PlayerFav, TeamFav

### Community 117 - "Community 117"
Cohesion: 0.24
Nodes (5): SportTable, Row, SportTableDialog(), TableClose(), TRow()

### Community 118 - "Community 118"
Cohesion: 0.18
Nodes (14): steps, continue-on-error, id, if, name, run, uses, with (+6 more)

### Community 119 - "Community 119"
Cohesion: 0.26
Nodes (3): AwakeLogic, AwakeTags, AwakeLogicTest

### Community 121 - "Community 121"
Cohesion: 0.19
Nodes (3): IptvRetryRules, BufferLogic, PlayerBufferTest

### Community 124 - "Community 124"
Cohesion: 0.29
Nodes (4): FavFocus, favMoveActions(), FavReorderMenu(), followFav()

### Community 129 - "Community 129"
Cohesion: 0.24
Nodes (3): CountryBrowseOrder, HomeCountryShortcuts, App()

### Community 132 - "Community 132"
Cohesion: 0.29
Nodes (6): channelLabel(), langLabel(), collectTracks(), httpStatusOf(), trackLabel(), TrackOpt

### Community 133 - "Community 133"
Cohesion: 0.18
Nodes (10): concurrency, cancel-in-progress, group, name, on, push, permissions, contents (+2 more)

### Community 138 - "Community 138"
Cohesion: 0.22
Nodes (9): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+1 more)

### Community 140 - "Community 140"
Cohesion: 0.31
Nodes (3): codecName(), PTechOverlay(), TechText

### Community 143 - "Community 143"
Cohesion: 0.28
Nodes (4): runs-on, jobs, build, name

### Community 144 - "Community 144"
Cohesion: 0.22
Nodes (9): steps, name, run, uses, with, distribution, java-version, name (+1 more)

### Community 146 - "Community 146"
Cohesion: 0.39
Nodes (3): ChannelSearch, GuideSearchLogic, Hit

### Community 147 - "Community 147"
Cohesion: 0.61
Nodes (4): favKeys(), LongOk, longOkKeys(), menuKeys()

### Community 150 - "Community 150"
Cohesion: 0.25
Nodes (8): GH_TOKEN, jobs, release, test, env, needs, runs-on, runs-on

### Community 153 - "Community 153"
Cohesion: 0.29
Nodes (7): GOOGLE_CLIENT_ID, GOOGLE_CLIENT_SECRET, KEY_ALIAS, KEY_PASSWORD, KEYSTORE_BASE64, STORE_PASSWORD, env

### Community 155 - "Community 155"
Cohesion: 0.33
Nodes (6): Reason, GOOGLE, NETWORK, NOT_CONNECTED, NOT_FOUND, TOO_BIG

### Community 156 - "Community 156"
Cohesion: 0.60
Nodes (4): BackdropTint(), LiveBackdrop(), LiveBadge(), LiveNowPanel()

### Community 160 - "Community 160"
Cohesion: 0.33
Nodes (6): on, pull_request, push, workflow_dispatch, types, branches

### Community 162 - "Community 162"
Cohesion: 0.40
Nodes (5): SignIn, CONNECTED, DENIED, EXPIRED, FAILED

### Community 163 - "Community 163"
Cohesion: 0.40
Nodes (5): Kind, LIVE, MOVIE, SERIES, Kinded

## Knowledge Gaps
- **139 isolated node(s):** `Play`, `Star`, `StarOutline`, `Check`, `Close` (+134 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 557 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **81 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Item` connect `Community 16` to `Community 2`, `Community 5`, `Community 6`, `Community 8`, `Community 9`, `Community 12`, `Community 15`, `Community 145`, `Community 146`, `Community 18`, `Community 20`, `Community 19`, `Community 17`, `Community 23`, `Community 25`, `Community 154`, `Community 27`, `Community 156`, `Community 29`, `Community 31`, `Community 32`, `Community 33`, `Community 34`, `Community 163`, `Community 36`, `Community 43`, `Community 44`, `Community 47`, `Community 48`, `Community 49`, `Community 53`, `Community 54`, `Community 56`, `Community 59`, `Community 63`, `Community 68`, `Community 71`, `Community 72`, `Community 76`, `Community 81`, `Community 82`, `Community 83`, `Community 90`, `Community 92`, `Community 97`, `Community 99`, `Community 102`, `Community 107`, `Community 109`, `Community 113`, `Community 124`, `Community 125`?**
  _High betweenness centrality (0.183) - this node is a cross-community bridge._
- **Are the 14 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 14 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Play`, `Star`, `StarOutline` to the rest of the system?**
  _139 weakly-connected nodes found - possible missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.05170441546556852 - nodes in this community are weakly interconnected._
- **Why does `PlayerScreen()` connect `Community 29` to `Community 128`, `Community 0`, `Community 130`, `Community 2`, `Community 132`, `Community 8`, `Community 9`, `Community 140`, `Community 13`, `Community 15`, `Community 16`, `Community 18`, `Community 19`, `Community 21`, `Community 151`, `Community 24`, `Community 25`, `Community 27`, `Community 31`, `Community 33`, `Community 34`, `Community 37`, `Community 39`, `Community 40`, `Community 171`, `Community 43`, `Community 51`, `Community 53`, `Community 56`, `Community 61`, `Community 65`, `Community 74`, `Community 80`, `Community 83`, `Community 86`, `Community 98`, `Community 99`, `Community 104`, `Community 108`, `Community 111`, `Community 112`, `Community 119`?**
  _High betweenness centrality (0.121) - this node is a cross-community bridge._
- **Are the 201 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 201 INFERRED edges - model-reasoned connections that need verification._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.06498363721365123 - nodes in this community are weakly interconnected._