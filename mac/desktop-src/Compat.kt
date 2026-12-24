package com.ipvio.stream

import android.content.Context

/**
 * CountryBrowseScreen calls HomeCountryShortcuts.remove(...), which the source snapshot does not define
 * (it does not compile on Android either). This implements it from the object's own storage format.
 */
fun HomeCountryShortcuts.remove(ctx: Context, code: String, group: String?) {
    val p = Profiles.sp(ctx, "ipvio_homelayout")
    val key = "country_shortcuts"
    val kept = HomeCountryShortcutLogic.decode(p.getString(key, "").orEmpty()).filterNot { it.code == code && it.group == group }
    p.edit().putString(key, HomeCountryShortcutLogic.encode(kept)).apply()
    init(ctx)
}

/** SettingsHub uses DS.Error, which the source snapshot does not define (DS.Danger is the red). Same upstream-snapshot problem as above. */
val DS.Error: androidx.compose.ui.graphics.Color get() = DS.Danger
