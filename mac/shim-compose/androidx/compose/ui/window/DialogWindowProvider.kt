package androidx.compose.ui.window

/** Android-only in Compose; the desktop never has a dialog window to dim, so LocalView.parent is never one. */
interface DialogWindowProvider {
    val window: android.view.Window
}
