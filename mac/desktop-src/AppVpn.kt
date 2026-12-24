package com.ipvio.stream

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** The Mac app has no built-in VPN: use the WireGuard app or your system VPN. Same API as the Android object so the settings page compiles unchanged. */
object AppVpn {
    enum class St { OFF, CONNECTING, ON, ERROR }

    var state by mutableStateOf(St.OFF)
        private set
    var message by mutableStateOf<String?>(null)
        private set
    var configVersion by mutableStateOf(0)
        private set

    private fun prefs(c: Context) = c.applicationContext.getSharedPreferences("ipvio_vpn", Context.MODE_PRIVATE)

    fun bundledProfiles(c: Context): List<Pair<String, String>> = emptyList()
    fun selectedBundled(c: Context): String? = null
    fun selectBundled(c: Context, file: String): String? = "Not available in the Mac app."
    fun hasConfig(c: Context): Boolean = prefs(c).getString("cfg", null) != null
    fun server(c: Context): String? = null
    fun save(c: Context, conf: String): String? = "The Mac app does not manage VPN tunnels. Use the WireGuard app or macOS VPN settings."
    fun remove(c: Context) { prefs(c).edit().remove("cfg").remove("selected_bundled").apply(); state = St.OFF; message = null; configVersion++ }
    fun consentIntent(c: Context): Intent? = null
    suspend fun connect(c: Context) { state = St.ERROR; message = "VPN is not built into the Mac app." }
    suspend fun disconnect(c: Context) { state = St.OFF; message = null }
}
