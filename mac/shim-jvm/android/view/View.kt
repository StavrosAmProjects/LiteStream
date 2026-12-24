package android.view

import android.graphics.Point

/** Window size in pixels; the desktop main() keeps it current. */
object WindowSize { @Volatile @JvmField var width: Int = 1280; @Volatile @JvmField var height: Int = 720 }

class WindowInsets

open class View {
    val width: Int get() = WindowSize.width
    val height: Int get() = WindowSize.height
    val parent: Any? get() = null
    var tag: Any? = null
    @Suppress("DEPRECATION") var systemUiVisibility: Int = 0
    val rootWindowInsets: WindowInsets? get() = null

    companion object {
        const val SYSTEM_UI_FLAG_FULLSCREEN = 4
        const val SYSTEM_UI_FLAG_HIDE_NAVIGATION = 2
        const val SYSTEM_UI_FLAG_IMMERSIVE_STICKY = 0x1000
        const val SYSTEM_UI_FLAG_LAYOUT_STABLE = 0x100
        const val SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN = 0x400
        const val SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION = 0x200
    }
}

class Window {
    private var f = 0
    fun setDimAmount(@Suppress("UNUSED_PARAMETER") amount: Float) {}
    val decorView: View = View()
    val attributes: WindowManager.LayoutParams get() = WindowManager.LayoutParams().also { it.flags = f }
    fun addFlags(flags: Int) { f = f or flags }
    fun clearFlags(flags: Int) { f = f and flags.inv() }
}

class Display {
    class Mode(val physicalWidth: Int, val physicalHeight: Int, val refreshRate: Float)
    val mode: Mode
    val supportedModes: Array<Mode>

    init {
        val dm = runCatching { java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.displayMode }.getOrNull()
        val w = dm?.width ?: 1920; val h = dm?.height ?: 1080
        // Retina: the logical size is half of the real panel size
        val scale = runCatching { java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.defaultConfiguration.defaultTransform.scaleX }.getOrDefault(1.0)
        mode = Mode((w * scale).toInt(), (h * scale).toInt(), (dm?.refreshRate?.takeIf { it > 0 } ?: 60).toFloat())
        supportedModes = arrayOf(mode)
    }
}

class WindowManager {
    val defaultDisplay: Display by lazy { Display() }
    class LayoutParams { @JvmField var flags: Int = 0
        companion object { const val FLAG_KEEP_SCREEN_ON = 0x80 } }
}

/** Android's KeyEvent as the app reads it: action, key code (Android numbering), repeat count, long press. */
class KeyEvent(@JvmField val action: Int, @JvmField val keyCode: Int, @JvmField val repeatCount: Int = 0, @JvmField val isLongPress: Boolean = false) {
    companion object {
        const val ACTION_DOWN = 0; const val ACTION_UP = 1
        const val KEYCODE_BACK = 4; const val KEYCODE_0 = 7; const val KEYCODE_9 = 16
        const val KEYCODE_DPAD_UP = 19; const val KEYCODE_DPAD_DOWN = 20; const val KEYCODE_DPAD_LEFT = 21; const val KEYCODE_DPAD_RIGHT = 22
        const val KEYCODE_DPAD_CENTER = 23; const val KEYCODE_ENTER = 66; const val KEYCODE_MENU = 82
        const val KEYCODE_NUMPAD_0 = 144; const val KEYCODE_NUMPAD_9 = 153
    }
}
