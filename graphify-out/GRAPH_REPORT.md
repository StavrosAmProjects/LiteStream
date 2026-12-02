# Graph Report - litestream-graphify-future  (2026-12-02)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 4843 nodes · 15470 edges · 223 communities (121 shown, 102 thin omitted)
- Extraction: 92% EXTRACTED · 8% INFERRED · 0% AMBIGUOUS · INFERRED: 1183 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8d241797`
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
- Community 209
- Community 210
- Community 211
- Community 212
- Community 213
- Community 214
- Community 216
- Community 217
- Community 218
- Community 219
- Community 220
- Community 221
- Community 222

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
- `EpgFull` --calls--> `LruCache`  [INFERRED]
  app/src/main/java/com/ipvio/stream/EpgFull.kt → app/src/main/java/com/ipvio/stream/Epg.kt
- `PlayerScreen()` --calls--> `IptvLoadErrorPolicy`  [INFERRED]
  app/src/main/java/com/ipvio/stream/PlayerScreen.kt → app/src/main/java/com/ipvio/stream/PlayerNet.kt
- `AddPlaylistScreen()` --calls--> `PhoneImport`  [INFERRED]
  app/src/main/java/com/ipvio/stream/AddPlaylistScreen.kt → app/src/main/java/com/ipvio/stream/PhoneImport.kt
- `ListImportPage()` --calls--> `PhoneImport`  [INFERRED]
  app/src/main/java/com/ipvio/stream/ListImportUi.kt → app/src/main/java/com/ipvio/stream/PhoneImport.kt

## Import Cycles
- None detected.

## Communities (223 total, 102 thin omitted)

### Community 0 - "Community 0"
Cohesion: 0.05
Nodes (11): Config, KeyCheck, SubSearch, Result, Sub, SubSearchLogic, Hit, Query (+3 more)

### Community 1 - "Community 1"
Cohesion: 0.07
Nodes (12): LiveSync, Channel, Kind, FILE, RECENT, SET, WATCH, Plan (+4 more)

### Community 2 - "Community 2"
Cohesion: 0.05
Nodes (12): DeadLinks, DeviceCaps, PlaybackPrefs, TrackMemory, DeadLinkLogic, QualityLogic, SegLogic, StallLogic (+4 more)

### Community 3 - "Community 3"
Cohesion: 0.12
Nodes (9): DetailFocus, HeroCache, HomeReturn, HomeVer, SearchState, LiveSource, GuideBack, catColors() (+1 more)

### Community 5 - "Community 5"
Cohesion: 0.06
Nodes (17): AppNav, ContentFocus, ContentMemory, DetailReturn, HomeFlags, LastFocus, NavState, restoreFocus() (+9 more)

### Community 6 - "Community 6"
Cohesion: 0.06
Nodes (12): DesignPreviewPanel(), AccentPreset, BgPreset, focusScale(), Look, ReadyDesign, LookPalette, MenuLogic (+4 more)

### Community 7 - "Community 7"
Cohesion: 0.06
Nodes (10): PhoneImport, Head, Reply, PhoneImportLogic, Features, PhoneInput, ProviderImportLogic, PhoneImportTest (+2 more)

### Community 8 - "Community 8"
Cohesion: 0.12
Nodes (31): dayLabel(), hhmm(), GuideSearchDialog(), MultiViewScreen(), TeamCenterPage(), CompetitionHeader(), DateSelector(), dayTime() (+23 more)

### Community 9 - "Community 9"
Cohesion: 0.06
Nodes (14): AddFlowLogic, CatMemory, ChannelLists, ReminderReceiver, Reminders, ChannelListLogic, ChList, Reminder (+6 more)

### Community 10 - "Community 10"
Cohesion: 0.13
Nodes (13): SportData, Entrant, Game, League, Sport, Team, HubMemory, HubPage (+5 more)

### Community 11 - "Community 11"
Cohesion: 0.05
Nodes (4): FilterIcon(), MetaBadge(), PT, DS

### Community 12 - "Community 12"
Cohesion: 0.14
Nodes (6): Sport24Guide, State, Sport24Logic, Pool, Row, Sport24LogicTest

### Community 13 - "Community 13"
Cohesion: 0.21
Nodes (3): backupsValid(), HostFailoverLogic, HostFailoverLogicTest

### Community 15 - "Community 15"
Cohesion: 0.07
Nodes (5): pipModifier(), applyStyle(), digitOf(), findActivity(), appVersion()

### Community 16 - "Community 16"
Cohesion: 0.06
Nodes (26): AreaSource, Billboard, billboardFocus(), BoomerLogic, facetsOf(), filterAndSort(), ofSource(), sortedByCached() (+18 more)

### Community 17 - "Community 17"
Cohesion: 0.14
Nodes (5): ProviderInfo, ProviderLogic, Acct, Info, ProviderLogicTest

### Community 18 - "Community 18"
Cohesion: 0.16
Nodes (11): EpgEntry, Epg, EpgFull, holdJump(), ChannelOverlay(), ChannelRow(), LiveBanner(), LiveInfoBlock() (+3 more)

### Community 19 - "Community 19"
Cohesion: 0.26
Nodes (5): ListImportLogic, Row, Status, WATCHED, WATCHLIST

### Community 20 - "Community 20"
Cohesion: 0.12
Nodes (29): buildOverview(), current(), featured(), FeaturedPanel(), groupedGames(), HubCtx, HubLive(), HubOverview() (+21 more)

### Community 21 - "Community 21"
Cohesion: 0.10
Nodes (12): StreamProbeLogic, Kind, CONNECTION, DNS, HLS, HTTP, INVALID_ADDRESS, RESPONDS (+4 more)

### Community 22 - "Community 22"
Cohesion: 0.04
Nodes (49): AIcon, Backspace, Bell, BellOff, Caret, Catchup, Categories, Check (+41 more)

### Community 23 - "Community 23"
Cohesion: 0.07
Nodes (13): SearchIndex, WordSuggest, KbKey(), MiniChip(), SearchAllTile(), SearchCache, SearchKeyboard(), SearchRow() (+5 more)

### Community 25 - "Community 25"
Cohesion: 0.12
Nodes (6): rememberFullMeta(), Lang, dbl(), Meta, MetaRepo, Classifier

### Community 26 - "Community 26"
Cohesion: 0.08
Nodes (6): loadWishboxTexts(), I18nCore, Pat, DictConsistencyTest, I18nCoreTest, Round18Test

### Community 27 - "Community 27"
Cohesion: 0.07
Nodes (58): HostHealthLine(), BillboardInfo(), Kicker(), BoomerChips(), BoomerHome(), BoomerPicker(), BoomerPlayerOverlay(), BoomerPreview() (+50 more)

### Community 28 - "Community 28"
Cohesion: 0.10
Nodes (5): LoadLogic, PartInfo, Pending, ParseStop, LoadLogicTest

### Community 29 - "Community 29"
Cohesion: 0.11
Nodes (27): exitTo(), ClockSample(), ClockText(), PChip(), PClock(), PColumnHeader(), PLiveChip(), PMiniSeek() (+19 more)

### Community 30 - "Community 30"
Cohesion: 0.13
Nodes (10): BrandMark(), LangIntro(), LangPicker(), LangSelect(), mb(), PlaylistLoadingOverlay(), SlowHint(), LoadFun (+2 more)

### Community 31 - "Community 31"
Cohesion: 0.06
Nodes (42): AppIcon(), BillboardBackdrop(), BrowseScreen(), CinemaView(), FocusCounter(), cardPoster(), DropdownPill(), FilterPill() (+34 more)

### Community 33 - "Community 33"
Cohesion: 0.09
Nodes (24): CastRow(), PersonCard(), PersonScreen(), SimilarRow(), Badge(), colorFor(), LiveCard(), MetaState (+16 more)

### Community 34 - "Community 34"
Cohesion: 0.16
Nodes (7): StalkerApi, Chunk, Emitter, LinkAnswer, Paged, Session, StalkerLogic

### Community 35 - "Community 35"
Cohesion: 0.05
Nodes (13): ArtImage(), epgZone(), fmt(), IntroDb, Seg, favKeys(), LongOk, longOkKeys() (+5 more)

### Community 36 - "Community 36"
Cohesion: 0.11
Nodes (17): Cand, Credits, credits(), dedupe(), dir(), fromJson(), httpGet(), Person (+9 more)

### Community 37 - "Community 37"
Cohesion: 0.10
Nodes (16): PEndsAt(), cleanEpg(), endClockSec(), epgSane(), fmtDelta(), fmtShort(), fmtTime(), PlaybackErrorCodes (+8 more)

### Community 38 - "Community 38"
Cohesion: 0.11
Nodes (13): UpdateCardLogic, Action, NONE, RETRY, SHOW_UPDATE, Phase, AVAILABLE, CHECKING (+5 more)

### Community 39 - "Community 39"
Cohesion: 0.14
Nodes (5): CatchupInfo, CatchupLogic, XtreamLive, ParsedPlaylist, CatchupLogicTest

### Community 42 - "Community 42"
Cohesion: 0.16
Nodes (9): DriveSync, DeviceCode, DriveException, Remote, SignIn, CONNECTED, DENIED, EXPIRED (+1 more)

### Community 43 - "Community 43"
Cohesion: 0.10
Nodes (8): PlaylistRefresh, PlaylistRefreshLogic, Spec, SettingsLogic, Zone, UpdatePlan, PlaylistRefreshLogicTest, SettingsLogicTest

### Community 44 - "Community 44"
Cohesion: 0.20
Nodes (10): CatRow(), ChannelLine(), CountryFlagButton(), FocusedBackdrop(), FocusedNowPanel(), LiveHome(), LiveMemory, LiveTab() (+2 more)

### Community 46 - "Community 46"
Cohesion: 0.06
Nodes (9): Backup, Summary, SyncLogic, Category, FAVORITES, HISTORY, SETTINGS, Sealed (+1 more)

### Community 47 - "Community 47"
Cohesion: 0.15
Nodes (9): BrowseCountry, CountryFilterLogic, CountryFilterScreen(), filterCountryLabel(), FilterHint(), FilterPane(), FilterPreviewRow(), FilterRow() (+1 more)

### Community 49 - "Community 49"
Cohesion: 0.08
Nodes (9): LiveGenre, Genre, SportLogic, Cat, Slot, SportWatch, Hit, SportLogicTest (+1 more)

### Community 50 - "Community 50"
Cohesion: 0.10
Nodes (4): LiveTap, LiveTaps, isPermanentHttp(), TapLogic

### Community 51 - "Community 51"
Cohesion: 0.12
Nodes (6): MediaProbe, ProbeLine(), MediaProbeLogic, Audio, Info, Track

### Community 52 - "Community 52"
Cohesion: 0.12
Nodes (10): ArchiveRef, Episode, EpisodeTable, EpTitles, pickVariant(), seasonCount(), StringPool, Variant (+2 more)

### Community 53 - "Community 53"
Cohesion: 0.22
Nodes (3): Entry, ResumeLog, WatchStore

### Community 55 - "Community 55"
Cohesion: 0.20
Nodes (4): AppUpdate, UpdateInfo, UpdateCardHost(), UpdatePromptHost()

### Community 57 - "Community 57"
Cohesion: 0.15
Nodes (8): DriveLogic, Poll, DENIED, EXPIRED, FAILED, SLOWER, WAIT, DriveLogicTest

### Community 58 - "Community 58"
Cohesion: 0.20
Nodes (4): EpisodeLogic, Group, TmdbSeason, EpisodeLogicTest

### Community 59 - "Community 59"
Cohesion: 0.12
Nodes (12): Kind, LIVE, MOVIE, SERIES, M3uParser, Entry, EpRaw, Kinded (+4 more)

### Community 60 - "Community 60"
Cohesion: 0.14
Nodes (3): StalkerLink, Play, StalkerLinkTest

### Community 61 - "Community 61"
Cohesion: 0.16
Nodes (8): AppVpn, St, CONNECTING, ERROR, OFF, ON, Secrets, VpnSection()

### Community 62 - "Community 62"
Cohesion: 0.12
Nodes (10): UpdateLogic, Manifest, SignerVerdict, MATCH, MISMATCH, UNKNOWN, VersionProblem, CODE_MISMATCH (+2 more)

### Community 63 - "Community 63"
Cohesion: 0.21
Nodes (5): SportFavs, SportFix, SportLeagues, SportTab(), WatchPage()

### Community 64 - "Community 64"
Cohesion: 0.08
Nodes (4): CountingOut, CountingStream, FastGzip, TeeReader

### Community 65 - "Community 65"
Cohesion: 0.12
Nodes (5): AvSyncLogic, PlayerSync, ShiftedText, ShiftedVideo, WishboxRound2Test

### Community 66 - "Community 66"
Cohesion: 0.14
Nodes (12): J, SportLeaders, Category, Leader, SportPlayer, Detail, SportStandings, Group (+4 more)

### Community 68 - "Community 68"
Cohesion: 0.50
Nodes (4): Local, FAILED, NONE, OK

### Community 69 - "Community 69"
Cohesion: 0.08
Nodes (25): concurrency, cancel-in-progress, group, GH_TOKEN, OWNER, REPOSITORY, jobs, sync (+17 more)

### Community 71 - "Community 71"
Cohesion: 0.18
Nodes (5): BrowseKey, BrowseReq, BrowseState, Facets, StalkerMore

### Community 72 - "Community 72"
Cohesion: 0.20
Nodes (10): AutoGenresOff(), CategoriesScreen(), CatListRow(), CatReq, CatTile(), isTopEntry(), ListMode(), sortFor() (+2 more)

### Community 74 - "Community 74"
Cohesion: 0.39
Nodes (3): LiveBufferSection(), RecordingsList(), LiveSettings

### Community 75 - "Community 75"
Cohesion: 0.29
Nodes (3): Boomer, BoomerBuilder(), BoomerPage()

### Community 76 - "Community 76"
Cohesion: 0.20
Nodes (6): NewEpisodeLogic, Notice, Result, Show, NewEpisodes, NewEpisodeLogicTest

### Community 77 - "Community 77"
Cohesion: 0.15
Nodes (4): HomeCountryShortcuts, App(), GuidePrefs, SidebarPrefs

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
Cohesion: 0.16
Nodes (5): PlaylistCacheIO, Cached, Head, PlaylistCacheTest, PlaylistCacheTmdbTest

### Community 82 - "Community 82"
Cohesion: 0.17
Nodes (3): PlaylistLogic, AskAgain, PlaylistLogicTest

### Community 83 - "Community 83"
Cohesion: 0.23
Nodes (3): Recorder, Rec, RecFile

### Community 84 - "Community 84"
Cohesion: 0.26
Nodes (11): arc(), bell(), clockBack(), drawAIcon(), eye(), fillPoly(), IconLabel(), l() (+3 more)

### Community 87 - "Community 87"
Cohesion: 0.23
Nodes (3): Parental, PinGuard, ProfilePicker()

### Community 88 - "Community 88"
Cohesion: 0.10
Nodes (19): BASE_SHA, HEAD_SHA, jobs, test-change-warning, name, on, pull_request, permissions (+11 more)

### Community 89 - "Community 89"
Cohesion: 0.08
Nodes (24): PillButton(), DriveConnect(), driveError(), DriveRestore(), DriveSection(), UndoRestoreRow(), ListImportPage(), NameDialog() (+16 more)

### Community 90 - "Community 90"
Cohesion: 0.14
Nodes (3): Calm, CalmLogic, CalmLogicTest

### Community 92 - "Community 92"
Cohesion: 0.14
Nodes (4): DemoMode, LivePlaylistActions(), PlaylistStore, Extra

### Community 93 - "Community 93"
Cohesion: 0.16
Nodes (4): PrivateCats, Snap, privateToggle(), PrivateLogic

### Community 96 - "Community 96"
Cohesion: 0.32
Nodes (11): DonateSection(), CatchupSection(), ChannelListsSection(), DeadLinksSection(), ReminderSettingsSection(), SourceSettingsSection(), TrackSettingsSection(), Hint() (+3 more)

### Community 100 - "Community 100"
Cohesion: 0.29
Nodes (3): ResumeLogic, EpPos, EpProgress

### Community 101 - "Community 101"
Cohesion: 0.11
Nodes (7): EpgCacheLogic, Data, Use, CACHE_THEN_NETWORK, NETWORK, ONLY_CACHE, EpgCacheLogicTest

### Community 102 - "Community 102"
Cohesion: 0.16
Nodes (12): BrowseGroup, CountryBrowseOrder, BrowseRow(), countryAction(), countryActions(), CountryBrowseScreen(), countryLabel(), CountryPane() (+4 more)

### Community 105 - "Community 105"
Cohesion: 0.12
Nodes (16): Panel, ARCHIVE, ASPECT, AVDELAY, CLOCK, EPISODES, MENU, NONE (+8 more)

### Community 107 - "Community 107"
Cohesion: 0.26
Nodes (7): BlockLayout, BlockLayoutPage(), BoomerLayout, HomeEditBar(), HomeLayout, HomeLayoutPage(), LayoutBlock

### Community 108 - "Community 108"
Cohesion: 0.21
Nodes (8): androidx_size(), MiniGame(), MiniTeam(), ScoreOverlayDialog(), SportAlertHost(), SportAlerts, Alert, Snap

### Community 109 - "Community 109"
Cohesion: 0.20
Nodes (3): EpgNet, Xmltv, Net

### Community 111 - "Community 111"
Cohesion: 0.09
Nodes (6): AwakeLogic, AwakeTags, MainActivity, KeepScreenOn(), ScreenAwake, AwakeLogicTest

### Community 112 - "Community 112"
Cohesion: 0.29
Nodes (6): drawPIcon(), fillShape(), ln(), PlayerIcon(), starPath(), strokeShape()

### Community 114 - "Community 114"
Cohesion: 0.30
Nodes (9): build(), dataCodewords(), encode(), gfMul(), interleave(), maxBytes(), rawModules(), rsDivisor() (+1 more)

### Community 116 - "Community 116"
Cohesion: 0.19
Nodes (4): RemoteMore, SportHubFavs, PlayerFav, TeamFav

### Community 117 - "Community 117"
Cohesion: 0.26
Nodes (10): columns(), SportMatch, Block, Detail, Ev, Form, H2H, Player (+2 more)

### Community 118 - "Community 118"
Cohesion: 0.28
Nodes (4): runs-on, jobs, build, name

### Community 119 - "Community 119"
Cohesion: 0.21
Nodes (3): HomeCountryShortcut, HomeCountryShortcutLogic, HomeCountryShortcutLogicTest

### Community 122 - "Community 122"
Cohesion: 0.20
Nodes (4): PlayerButtonPrefs, PlayerButtonsSection(), PlayerButtonsLogic, PlayerButtonsLogicTest

### Community 124 - "Community 124"
Cohesion: 0.16
Nodes (5): FavFocus, favMoveActions(), FavReorderMenu(), followFav(), Library

### Community 127 - "Community 127"
Cohesion: 0.24
Nodes (5): SportTable, Row, SportTableDialog(), TableClose(), TRow()

### Community 129 - "Community 129"
Cohesion: 0.18
Nodes (14): steps, continue-on-error, id, if, name, run, uses, with (+6 more)

### Community 131 - "Community 131"
Cohesion: 0.14
Nodes (9): AddPlaylistScreen(), BackupFields(), backupList(), PhoneCard(), ProviderChoiceDialog(), ProviderConfirmDialog(), Step(), ImportFiles (+1 more)

### Community 132 - "Community 132"
Cohesion: 0.29
Nodes (6): channelLabel(), langLabel(), collectTracks(), httpStatusOf(), trackLabel(), TrackOpt

### Community 133 - "Community 133"
Cohesion: 0.22
Nodes (3): HostFailover, Health, Interceptor

### Community 134 - "Community 134"
Cohesion: 0.22
Nodes (7): BoomerData, BRow, BTile, buildRows(), vodRow(), LiveBundleLogic, Result

### Community 135 - "Community 135"
Cohesion: 0.24
Nodes (3): MatchLogic, Candidate, MatchLogicTest

### Community 138 - "Community 138"
Cohesion: 0.22
Nodes (9): FIcon, Country, Genre, Grid, Rating, Reset, Sort, View (+1 more)

### Community 140 - "Community 140"
Cohesion: 0.12
Nodes (5): codecName(), PTechOverlay(), BufferLogic, TechText, Round17Test

### Community 144 - "Community 144"
Cohesion: 0.22
Nodes (9): steps, name, run, uses, with, distribution, java-version, name (+1 more)

### Community 146 - "Community 146"
Cohesion: 0.39
Nodes (3): ChannelSearch, GuideSearchLogic, Hit

### Community 148 - "Community 148"
Cohesion: 0.10
Nodes (4): AppDns, DnsLogic, Answer, DnsLogicTest

### Community 152 - "Community 152"
Cohesion: 0.22
Nodes (4): LiveQuality, ChannelLineContent(), ChannelLogo(), RowDims

### Community 153 - "Community 153"
Cohesion: 0.18
Nodes (3): ImportUrlTest, MultiLogicTest, TapLogicTest

### Community 155 - "Community 155"
Cohesion: 0.33
Nodes (6): Reason, GOOGLE, NETWORK, NOT_CONNECTED, NOT_FOUND, TOO_BIG

### Community 160 - "Community 160"
Cohesion: 0.27
Nodes (5): TlsFallbackLogic, Decision, ASK_CONSENT, USE_AS_IS, USE_HTTP

### Community 161 - "Community 161"
Cohesion: 0.33
Nodes (3): LiveChannelOrderLogic, Move, LiveChannelOrderLogicTest

### Community 162 - "Community 162"
Cohesion: 0.18
Nodes (10): concurrency, cancel-in-progress, group, name, on, push, permissions, contents (+2 more)

### Community 170 - "Community 170"
Cohesion: 0.25
Nodes (3): SecondStream(), Listener, secondStreamTip()

### Community 172 - "Community 172"
Cohesion: 0.27
Nodes (3): BgWork, LowPriorityDispatcher, Runnable

### Community 202 - "Community 202"
Cohesion: 0.53
Nodes (3): ArchiveColumn(), ArchivePanel(), ArchiveRow()

### Community 203 - "Community 203"
Cohesion: 0.25
Nodes (8): GH_TOKEN, jobs, release, test, env, needs, runs-on, runs-on

### Community 204 - "Community 204"
Cohesion: 0.17
Nodes (8): BrowsePrefs, CatPrefs, CardPreview(), LChip(), LiveControls(), LRow(), LStep(), ViewLivePanel()

### Community 208 - "Community 208"
Cohesion: 0.18
Nodes (7): Donate, fillMaxWidth(), HeaderFocus, HomeEdit, RemoteUi, TlsConsentDialog(), ViewLive

### Community 213 - "Community 213"
Cohesion: 0.29
Nodes (7): GOOGLE_CLIENT_ID, GOOGLE_CLIENT_SECRET, KEY_ALIAS, KEY_PASSWORD, KEYSTORE_BASE64, STORE_PASSWORD, env

### Community 214 - "Community 214"
Cohesion: 0.33
Nodes (6): on, pull_request, push, workflow_dispatch, types, branches

## Knowledge Gaps
- **149 isolated node(s):** `FILE`, `RECENT`, `SET`, `WATCH`, `CACHE_THEN_NETWORK` (+144 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 600 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **102 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Item` connect `Community 16` to `Community 2`, `Community 5`, `Community 134`, `Community 6`, `Community 8`, `Community 9`, `Community 10`, `Community 12`, `Community 143`, `Community 145`, `Community 146`, `Community 18`, `Community 19`, `Community 17`, `Community 20`, `Community 23`, `Community 152`, `Community 25`, `Community 153`, `Community 27`, `Community 156`, `Community 29`, `Community 31`, `Community 33`, `Community 161`, `Community 34`, `Community 36`, `Community 39`, `Community 170`, `Community 44`, `Community 47`, `Community 48`, `Community 49`, `Community 52`, `Community 53`, `Community 56`, `Community 59`, `Community 63`, `Community 71`, `Community 72`, `Community 202`, `Community 76`, `Community 81`, `Community 82`, `Community 83`, `Community 86`, `Community 220`, `Community 92`, `Community 93`, `Community 102`, `Community 109`, `Community 113`, `Community 116`, `Community 119`, `Community 120`, `Community 124`?**
  _High betweenness centrality (0.185) - this node is a cross-community bridge._
- **Are the 15 inferred relationships involving `Item` (e.g. with `.item()` and `.item()`) actually correct?**
  _`Item` has 15 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FILE`, `RECENT`, `SET` to the rest of the system?**
  _149 weakly-connected nodes found - possible missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.05124685426675818 - nodes in this community are weakly interconnected._
- **Why does `PlayerScreen()` connect `Community 29` to `Community 128`, `Community 0`, `Community 130`, `Community 2`, `Community 132`, `Community 5`, `Community 134`, `Community 8`, `Community 9`, `Community 140`, `Community 15`, `Community 16`, `Community 18`, `Community 21`, `Community 151`, `Community 152`, `Community 25`, `Community 24`, `Community 27`, `Community 31`, `Community 33`, `Community 35`, `Community 37`, `Community 39`, `Community 170`, `Community 171`, `Community 172`, `Community 52`, `Community 56`, `Community 60`, `Community 65`, `Community 201`, `Community 202`, `Community 205`, `Community 80`, `Community 83`, `Community 89`, `Community 98`, `Community 99`, `Community 104`, `Community 108`, `Community 111`, `Community 112`, `Community 124`?**
  _High betweenness centrality (0.099) - this node is a cross-community bridge._
- **Are the 204 inferred relationships involving `Text()` (e.g. with `AddPlaylistScreen()` and `HostHealthLine()`) actually correct?**
  _`Text()` has 204 INFERRED edges - model-reasoned connections that need verification._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.0661729574773053 - nodes in this community are weakly interconnected._