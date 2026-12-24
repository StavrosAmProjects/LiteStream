package android.app

import android.content.Context
import android.content.Intent
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit

/** In-process alarms: they fire while LiteStream is running (the Mac app stays in the Dock for that). */
class AlarmManager(private val ctx: Context, private val dispatch: (Context, PendingIntent) -> Unit) {
    private val pending = ConcurrentHashMap<Int, ScheduledFuture<*>>()

    fun canScheduleExactAlarms(): Boolean = true
    fun setExactAndAllowWhileIdle(@Suppress("UNUSED_PARAMETER") type: Int, atMs: Long, pi: PendingIntent) = schedule(atMs, pi)
    fun setAndAllowWhileIdle(@Suppress("UNUSED_PARAMETER") type: Int, atMs: Long, pi: PendingIntent) = schedule(atMs, pi)
    fun set(@Suppress("UNUSED_PARAMETER") type: Int, atMs: Long, pi: PendingIntent) = schedule(atMs, pi)
    fun cancel(pi: PendingIntent) { pending.remove(key(pi))?.cancel(false) }

    private fun key(pi: PendingIntent) = pi.requestCode * 31 + pi.kind

    private fun schedule(atMs: Long, pi: PendingIntent) {
        cancel(pi)
        val delay = (atMs - System.currentTimeMillis()).coerceAtLeast(0)
        pending[key(pi)] = TIMER.schedule({ pending.remove(key(pi)); runCatching { dispatch(ctx, pi) } }, delay, TimeUnit.MILLISECONDS)
    }

    companion object {
        const val RTC_WAKEUP = 0
        private val TIMER = Executors.newSingleThreadScheduledExecutor { r -> Thread(r, "alarms").apply { isDaemon = true } }
    }
}

@Suppress("unused") private fun unusedIntentRef(i: Intent) = i
