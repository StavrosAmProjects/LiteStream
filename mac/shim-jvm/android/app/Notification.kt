package android.app

import android.content.Context

class Notification internal constructor(
    val title: String, val text: String, val ongoing: Boolean, val contentIntent: PendingIntent?,
) {
    class Builder(@Suppress("UNUSED_PARAMETER") c: Context, @Suppress("UNUSED_PARAMETER") channelId: String? = null) {
        private var title = ""; private var text = ""; private var ongoing = false; private var pi: PendingIntent? = null
        fun setPriority(p: Int) = this
        fun setSmallIcon(@Suppress("UNUSED_PARAMETER") id: Int) = this
        fun setContentTitle(t: CharSequence?) = apply { title = t?.toString().orEmpty() }
        fun setContentText(t: CharSequence?) = apply { text = t?.toString().orEmpty() }
        fun setContentIntent(p: PendingIntent?) = apply { pi = p }
        fun setAutoCancel(@Suppress("UNUSED_PARAMETER") b: Boolean) = this
        fun setCategory(@Suppress("UNUSED_PARAMETER") c: String?) = this
        fun setOngoing(b: Boolean) = apply { ongoing = b }
        fun build(): Notification = Notification(title, text, ongoing, pi)
    }

    companion object {
        const val PRIORITY_HIGH = 1
        const val CATEGORY_REMINDER = "reminder"
    }
}

class NotificationChannel(val id: String, val name: CharSequence, val importance: Int)

/** Shows a macOS notification through osascript; elsewhere it logs. Ongoing notifications (recording) are not popped up. */
class NotificationManager {
    fun createNotificationChannel(@Suppress("UNUSED_PARAMETER") c: NotificationChannel) {}
    fun areNotificationsEnabled(): Boolean = true
    fun cancel(@Suppress("UNUSED_PARAMETER") id: Int) {}

    fun notify(@Suppress("UNUSED_PARAMETER") id: Int, n: Notification) {
        if (n.ongoing) return
        Thread {
            try {
                if (System.getProperty("os.name").orEmpty().lowercase().contains("mac")) {
                    fun q(s: String) = "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\""
                    ProcessBuilder("osascript", "-e", "display notification ${q(n.text)} with title ${q(n.title)}")
                        .redirectErrorStream(true).start().waitFor()
                } else System.err.println("NOTIFY: ${n.title} - ${n.text}")
            } catch (e: Exception) { System.err.println("NOTIFY failed: $e") }
        }.apply { isDaemon = true }.start()
    }

    companion object {
        const val IMPORTANCE_LOW = 2
        const val IMPORTANCE_DEFAULT = 3
        const val IMPORTANCE_HIGH = 4
    }
}
