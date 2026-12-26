package litestream.desktop

import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type

/**
 * `event.nativeKeyEvent` on Android is an android.view.KeyEvent with repeatCount, isLongPress and Android key codes.
 * The build rewrites it to [nativeKey], which builds the same thing from the Compose event.
 * Main.kt feeds every key event to [onEvent] first, so repeat and long-press can be derived (AWT has no repeat count).
 */
object KeyCompat {
    @Volatile private var held: Key? = null
    @Volatile private var repeats = 0
    @Volatile private var since = 0L

    fun onEvent(e: androidx.compose.ui.input.key.KeyEvent) {
        when (e.type) {
            KeyEventType.KeyDown -> if (e.key == held) repeats++ else { held = e.key; repeats = 0; since = System.currentTimeMillis() }
            KeyEventType.KeyUp -> if (e.key == held) { held = null; repeats = 0 }
            else -> {}
        }
    }

    fun reset() { held = null; repeats = 0; since = 0L }

    internal fun repeatCountFor(k: Key): Int = if (k == held) repeats else 0
    internal fun longPressFor(k: Key): Boolean = k == held && repeats > 0 && System.currentTimeMillis() - since >= 500

    /** Compose key -> Android KEYCODE_* (the ones the app looks at). */
    internal fun androidCode(k: Key): Int = when (k) {
        Key.Zero -> 7; Key.One -> 8; Key.Two -> 9; Key.Three -> 10; Key.Four -> 11
        Key.Five -> 12; Key.Six -> 13; Key.Seven -> 14; Key.Eight -> 15; Key.Nine -> 16
        Key.NumPad0 -> 144; Key.NumPad1 -> 145; Key.NumPad2 -> 146; Key.NumPad3 -> 147; Key.NumPad4 -> 148
        Key.NumPad5 -> 149; Key.NumPad6 -> 150; Key.NumPad7 -> 151; Key.NumPad8 -> 152; Key.NumPad9 -> 153
        Key.DirectionUp -> 19; Key.DirectionDown -> 20; Key.DirectionLeft -> 21; Key.DirectionRight -> 22
        Key.DirectionCenter, Key.Spacebar -> 23
        Key.Enter, Key.NumPadEnter -> 66
        Key.Back, Key.Escape, Key.Backspace -> 4
        Key.Menu, Key.M -> 82
        else -> 0
    }
}

fun nativeKey(e: androidx.compose.ui.input.key.KeyEvent): android.view.KeyEvent = android.view.KeyEvent(
    action = if (e.type == KeyEventType.KeyUp) android.view.KeyEvent.ACTION_UP else android.view.KeyEvent.ACTION_DOWN,
    keyCode = KeyCompat.androidCode(e.key),
    repeatCount = KeyCompat.repeatCountFor(e.key),
    isLongPress = KeyCompat.longPressFor(e.key),
)
