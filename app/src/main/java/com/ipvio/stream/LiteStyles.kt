package com.ipvio.stream

import android.content.Context

/** Small, reversible bundles of existing display settings; the user's accent colour is preserved. */
object LiteStyles {
    val names = listOf("LiteStream", "Minimal", "Modern dark")

    fun selected(c: Context): Int = Profiles.sp(c, "ipvio_settings").getInt("litestream_style", 0).coerceIn(0, names.lastIndex)

    fun apply(c: Context, index: Int) {
        if (index !in names.indices) return
        val background = when (index) { 1 -> 3; 2 -> 2; else -> Look.DEFAULT_BG }
        AppSettings.setLook(c, Look.accentIdx, Look.custom, background, Look.motion, Look.uiScale, Look.custom2)
        SidebarPrefs.set(c, pos = if (index == 2) SidebarPrefs.TOP else SidebarPrefs.LEFT, labels = false)
        General.setHeroSec(c, if (index == 1) 0 else 9)
        General.setCardView(c, General.cardSize, if (index == 2) 1 else 0)
        General.setPreviewStyle(c, if (index == 2) 1 else 0)
        Profiles.sp(c, "ipvio_settings").edit().putInt("litestream_style", index).apply()
    }
}
