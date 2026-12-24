package com.ipvio.stream

import android.content.Context
import org.json.JSONArray

/** Display-only corrections. Original playlist entries and favourites are never changed. */
object LiveBundleExceptions {
    private fun prefs(c: Context) = c.applicationContext.getSharedPreferences("ipvio_live_bundle", Context.MODE_PRIVATE)
    private fun key(url: String) = "excluded_" + PlaylistStore.key(url)

    fun read(c: Context, url: String): Set<String> = runCatching {
        val a = JSONArray(prefs(c).getString(key(url), "[]"))
        (0 until a.length()).map { a.getString(it) }.toSet()
    }.getOrDefault(emptySet())

    fun exclude(c: Context, url: String, id: String) {
        val next = read(c, url) + id
        prefs(c).edit().putString(key(url), JSONArray(next.toList()).toString()).apply()
    }

    fun clear(c: Context, url: String) { prefs(c).edit().remove(key(url)).apply() }
}
