package androidx.activity.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState

/** Esc / Cmd+[ on the Mac. The most recently composed enabled handler wins, like Android's back dispatcher. */
object DesktopBack {
    private class Entry(val enabled: () -> Boolean, val onBack: () -> Unit)
    private val entries = ArrayList<Entry>()

    internal fun add(enabled: () -> Boolean, onBack: () -> Unit): Any = Entry(enabled, onBack).also { synchronized(entries) { entries.add(it) } }
    internal fun remove(token: Any) { synchronized(entries) { entries.remove(token) } }

    /** Returns true if a handler consumed the back press. */
    fun dispatch(): Boolean {
        val e = synchronized(entries) { entries.lastOrNull { it.enabled() } } ?: return false
        e.onBack(); return true
    }
}

@Composable
fun BackHandler(enabled: Boolean = true, onBack: () -> Unit) {
    val currentEnabled by rememberUpdatedState(enabled)
    val currentOnBack by rememberUpdatedState(onBack)
    DisposableEffect(Unit) {
        val token = DesktopBack.add({ currentEnabled }, { currentOnBack() })
        onDispose { DesktopBack.remove(token) }
    }
}
