package com.ipvio.stream

import androidx.activity.compose.DesktopBack
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.isMetaPressed
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.type
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import kotlinx.coroutines.delay
import androidx.lifecycle.Lifecycle
import litestream.desktop.DesktopApp
import litestream.desktop.KeyCompat
import litestream.desktop.VlcEngine
import litestream.player.EngineFactory

private var toastText by mutableStateOf<String?>(null)

/** Desktop entry point. The start-up order mirrors MainActivity.onCreate on Android. */
fun main() {
    System.setProperty("apple.awt.application.name", "LiteStream")
    // Video playback runs on the installed VLC.
    EngineFactory.create = { VlcEngine() }
    if (!VlcEngine.available) {
        javax.swing.JOptionPane.showMessageDialog(
            null,
            "LiteStream plays video through VLC, which was not found.\n\nInstall it with:  brew install --cask vlc\nor from videolan.org, then start LiteStream again.\n\nYou can still browse, but nothing will play.",
            "VLC not found", javax.swing.JOptionPane.WARNING_MESSAGE,
        )
    }
    val ctx = DesktopApp.context
    val activity = MainActivity().also { it.attach(ctx) }
    DesktopApp.uiContext = activity   // LocalContext.current is this, like the Activity on Android

    Profiles.init(ctx)
    Profiles.prewarm(ctx)
    TlsFallback.init(ctx)
    val pick = Profiles.needsPicker(ctx)
    if (!pick) AppSettings.init(ctx)
    General.init(ctx)
    AppDns.init(ctx)
    Boomer.init(ctx)
    HomeLayout.init(ctx); HomeCountryShortcuts.init(ctx); CountryBrowseOrder.init(ctx); BoomerLayout.init(ctx)
    SidebarPrefs.init(ctx)
    Config.init(ctx)
    Config.initSubs(ctx)
    LiveSettings.init(ctx)
    Recorder.attach(ctx)
    MobilePrefs.apply(activity)
    General.startupHandled = false
    Thread({ runCatching { Updater.apply(ctx); PlaylistExpiry.apply(ctx) } }, "updater-apply").start()
    CrashLog.install(ctx)
    ScreenAwake.attach(activity)

    // Reminder notifications and similar intents bring the app to the right channel.
    ctx.onOpenApp = { i -> i.getStringExtra(Reminders.EXTRA_CH)?.let { AppNav.openChannel = it } }
    android.widget.Toast.listener = { toastText = it }

    application {
        val state = rememberWindowState(size = DpSize(1280.dp, 800.dp))
        var created by remember { mutableStateOf(false) }
        LaunchedEffect(AppNav.desktopFullscreen) {
            if (AppNav.desktopFullscreen) state.placement = WindowPlacement.Fullscreen
            else if (state.placement == WindowPlacement.Fullscreen) state.placement = WindowPlacement.Floating
        }
        LaunchedEffect(state.placement) {
            AppNav.desktopFullscreen = state.placement == WindowPlacement.Fullscreen
        }
        LaunchedEffect(state.isMinimized) {
            if (!created) { activity.dispatch(Lifecycle.Event.ON_CREATE); created = true }
            if (state.isMinimized) { activity.dispatch(Lifecycle.Event.ON_PAUSE); activity.dispatch(Lifecycle.Event.ON_STOP) }
            else { activity.dispatch(Lifecycle.Event.ON_START); activity.dispatch(Lifecycle.Event.ON_RESUME) }
        }
        LaunchedEffect(Unit) { Reminders.foreground = true; LiveSync.onForeground() }
        Window(
            onCloseRequest = {
                if (AppVpn.busy) return@Window
                Reminders.foreground = false
                LiveSync.onBackground()
                exitApplication()
            },
            state = state,
            title = "LiteStream",
            icon = painterResource(R.drawable.ic_brand_mark),
            onPreviewKeyEvent = { e ->
                KeyCompat.onEvent(e)
                if (e.type == KeyEventType.KeyDown) {
                    Calm.onKey()
                    if (e.key == Key.F11 || (e.key == Key.F && e.isMetaPressed && e.isCtrlPressed)) {
                        if (KeyCompat.repeatCountFor(e.key) == 0) AppNav.desktopFullscreen = state.placement != WindowPlacement.Fullscreen
                        return@Window true
                    }
                    if (e.key == Key.Escape && state.placement == WindowPlacement.Fullscreen) {
                        AppNav.desktopFullscreen = false
                        return@Window true
                    }
                    // Esc is "Back" (the remote's Back key on Android TV)
                    if (e.key == Key.Escape && DesktopBack.dispatch()) return@Window true
                }
                false
            },
        ) {
            TrackWindowSize()
            Box(Modifier.fillMaxSize()) {
                App(pick)
                ToastHost()
            }
        }
    }
}

@Composable
private fun TrackWindowSize() {
    val info = LocalWindowInfo.current
    LaunchedEffect(info.isWindowFocused) { if (!info.isWindowFocused) KeyCompat.reset() }
    val size = info.containerSize
    android.view.WindowSize.width = size.width
    android.view.WindowSize.height = size.height
}

@Composable
private fun ToastHost() {
    val t = toastText ?: return
    LaunchedEffect(t) { delay(3_000); if (toastText == t) toastText = null }
    Box(Modifier.fillMaxSize().padding(bottom = 40.dp), contentAlignment = Alignment.BottomCenter) {
        BasicText(
            t,
            modifier = Modifier.background(Color(0xE6202020)).padding(horizontal = 18.dp, vertical = 10.dp),
            style = TextStyle(color = Color.White, fontSize = 16.sp),
        )
    }
}
