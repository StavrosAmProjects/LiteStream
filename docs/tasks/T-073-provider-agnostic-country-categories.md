# T-073: Provider-agnostic country category grouping

## Goal

Keep large Live TV category lists concise across providers and playlists by grouping eight or more categories under a country flag when provider labels identify the same country. Preserve the provider's original category labels and ordering inside the group. Let touch users long-press categories to favourite them for quick access.

## Affected files

- `app/src/main/java/com/ipvio/stream/CountryBrowseLogic.kt` — recognize country names, ISO-2/ISO-3 codes, and common aliases; group only country sets at the existing threshold.
- `app/src/main/java/com/ipvio/stream/LiveTab.kt` — use shared grouping and expose long-press favourite actions on touch category controls.
- `app/src/main/java/com/ipvio/stream/Components.kt` — add optional long-press support to `PillButton`.
- `app/src/test/java/com/ipvio/stream/CountryBrowseLogicTest.kt` — cover multiple countries and provider label styles.
- `README.md`, `CHANGELOG.md` — describe user-visible behavior.

## Acceptance criteria

- Grouping is driven by category labels, not provider or country-specific UI code.
- Country sets with eight or more categories group; smaller sets stay flat.
- Child category names and provider order are preserved.
- Touch category rows and the phone category picker allow long-press favourite toggling.
- Existing category ordering, hiding, channel ordering, and favourite persistence remain in use.

## Risks and documentation

Two-letter labels can be ambiguous in provider naming, so only country-code tokens in a delimited label segment are interpreted as ISO codes. Existing country aliases cover common provider spellings. No playlist format or persisted data schema changed.

## Validation and status

- `:app:testDebugUnitTest --tests com.ipvio.stream.CountryBrowseLogicTest`: passed.
- `:app:assembleDebug`: passed; Kotlin emitted existing-style Java `Locale` constructor deprecation warnings in the changed file.
- `bash ./gradlew test`: 535 tests completed, three failed in `LoadLogicTest.countrySelectionKeepsOnlyChosenLiveChannelsAndLeavesVodUntouched`, `PlayerButtonsLogicTest.toggleHidesAndRestoresAButton`, and `Round20Test.picksApk`.
- Debug APK installed over the existing tablet app with `adb install -r`; app data was preserved. The tablet restored its last channel and the second provider's refreshed grouping was not visually inspected.
- `git diff --check`: pending final pass.

Status: implementation complete; confirm the US group and long-press favorite behavior on the tablet.
