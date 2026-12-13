# Optional fixed Live TV start channel

Status: implemented on the development work branch; Android build and device checks pending.

The channel menu can set or clear a start channel. The saved ID is used at startup only when "Play last channel at start" is enabled. If the channel is absent from the loaded Live TV catalogue, startup falls back to the existing last-channel behavior. Settings > General shows the choice and lets the user clear it. Existing preferences and playlist data are unchanged; `start_channel` is an additive general preference.

Source: `General.kt`, `LiveTab.kt`, `MainActivity.kt`, `SettingsHub.kt`, `StartChannelLogic.kt`. The pure logic has three JVM tests in `StartChannelLogicTest.kt`. These have not run because no Java runtime is available in this environment. Verify on a TV with three subscriptions, including a removed channel and an unavailable provider.
