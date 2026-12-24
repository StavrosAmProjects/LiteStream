package android.text.format

import android.content.Context

object DateFormat {
    /** True when the system locale shows 24-hour time. */
    @JvmStatic fun is24HourFormat(@Suppress("UNUSED_PARAMETER") c: Context): Boolean = runCatching {
        val f = java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT, java.util.Locale.getDefault()) as java.text.SimpleDateFormat
        f.toPattern().contains('H')
    }.getOrDefault(true)
}
