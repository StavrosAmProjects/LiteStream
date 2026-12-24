package android.provider

import android.content.Context

object Settings {
    const val ACTION_SETTINGS = "android.settings.SETTINGS"
    const val ACTION_APPLICATION_DETAILS_SETTINGS = "android.settings.APPLICATION_DETAILS_SETTINGS"
    const val ACTION_MANAGE_OVERLAY_PERMISSION = "android.settings.action.MANAGE_OVERLAY_PERMISSION"
    const val ACTION_MANAGE_UNKNOWN_APP_SOURCES = "android.settings.MANAGE_UNKNOWN_APP_SOURCES"
    @JvmStatic fun canDrawOverlays(@Suppress("UNUSED_PARAMETER") c: Context): Boolean = true
}
