package androidx.core.view

import android.view.View
import android.view.Window
import android.view.WindowInsets

/** Window insets and immersive mode: a desktop window has no system bars the app has to hide. */
class WindowInsetsCompat private constructor() {
    object Type {
        @JvmStatic fun statusBars() = 1
        @JvmStatic fun navigationBars() = 2
        @JvmStatic fun captionBar() = 4
        @JvmStatic fun systemBars() = 7
        @JvmStatic fun displayCutout() = 128
    }

    fun isVisible(@Suppress("UNUSED_PARAMETER") typeMask: Int): Boolean = false

    companion object {
        @JvmStatic fun toWindowInsetsCompat(@Suppress("UNUSED_PARAMETER") insets: WindowInsets): WindowInsetsCompat = WindowInsetsCompat()
    }
}

class WindowInsetsControllerCompat(@Suppress("UNUSED_PARAMETER") window: Window, @Suppress("UNUSED_PARAMETER") view: View) {
    var systemBarsBehavior: Int = 0
    fun hide(@Suppress("UNUSED_PARAMETER") typeMask: Int) {}
    fun show(@Suppress("UNUSED_PARAMETER") typeMask: Int) {}

    companion object {
        const val BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE = 2
        const val BEHAVIOR_DEFAULT = 0
    }
}
