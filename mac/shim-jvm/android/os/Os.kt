package android.os

import javax.swing.SwingUtilities

object Build {
    @JvmField val MODEL: String = "Mac"
    @JvmField val MANUFACTURER: String = "Apple"
    object VERSION {
        /** Desktop behaves like a current Android release so version checks take the modern path. */
        @JvmField val SDK_INT: Int = 36
        @JvmField val RELEASE: String = System.getProperty("os.version") ?: ""
    }
    object VERSION_CODES {
        const val M = 23; const val N = 24; const val O = 26; const val P = 28; const val Q = 29; const val R = 30
        const val S = 31; const val TIRAMISU = 33; const val UPSIDE_DOWN_CAKE = 34
    }
}

class Looper private constructor() {
    companion object {
        private val main = Looper()
        @JvmStatic fun getMainLooper(): Looper = main
        @JvmStatic fun myLooper(): Looper? = if (SwingUtilities.isEventDispatchThread()) main else null
    }
}

/** Posts onto the UI thread (Swing event thread, which Compose Desktop uses). */
open class Handler(@Suppress("UNUSED_PARAMETER") looper: Looper? = null) {
    constructor() : this(null)
    private val pending = mutableMapOf<Runnable, MutableSet<javax.swing.Timer>>()

    fun post(r: Runnable): Boolean { SwingUtilities.invokeLater(r); return true }
    fun post(block: () -> Unit): Boolean { SwingUtilities.invokeLater { block() }; return true }
    fun postDelayed(r: Runnable, delayMs: Long): Boolean {
        val timer = javax.swing.Timer(delayMs.coerceIn(0, Int.MAX_VALUE.toLong()).toInt(), null)
        timer.isRepeats = false
        timer.addActionListener {
            val run = synchronized(pending) {
                val set = pending[r]
                val removed = set?.remove(timer) == true
                if (set?.isEmpty() == true) pending.remove(r)
                removed
            }
            if (run) r.run()
        }
        synchronized(pending) { pending.getOrPut(r) { mutableSetOf() }.add(timer); timer.start() }
        return true
    }
    fun postDelayed(block: () -> Unit, delayMs: Long): Boolean = postDelayed(Runnable { block() }, delayMs)
    fun removeCallbacks(r: Runnable) { synchronized(pending) { pending.remove(r)?.forEach { it.stop() } } }
    fun removeCallbacksAndMessages(@Suppress("UNUSED_PARAMETER") token: Any?) {
        synchronized(pending) { pending.values.flatten().forEach { it.stop() }; pending.clear() }
    }
}

object SystemClock {
    private val t0 = System.nanoTime()
    @JvmStatic fun uptimeMillis(): Long = (System.nanoTime() - t0) / 1_000_000
    @JvmStatic fun elapsedRealtime(): Long = uptimeMillis()
}

object Process {
    const val THREAD_PRIORITY_BACKGROUND = 10
    const val THREAD_PRIORITY_DEFAULT = 0
    @JvmStatic fun myPid(): Int = ProcessHandle.current().pid().toInt()
    @JvmStatic fun myTid(): Int = Thread.currentThread().id.toInt()
    @JvmStatic fun setThreadPriority(@Suppress("UNUSED_PARAMETER") priority: Int) {}
    @JvmStatic fun setThreadPriority(@Suppress("UNUSED_PARAMETER") tid: Int, @Suppress("UNUSED_PARAMETER") priority: Int) {}
    @JvmStatic fun getThreadPriority(@Suppress("UNUSED_PARAMETER") tid: Int): Int = 0
    @JvmStatic fun killProcess(@Suppress("UNUSED_PARAMETER") pid: Int) { Runtime.getRuntime().halt(0) }
}

class Bundle
