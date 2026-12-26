package com.ipvio.stream

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

/** Mac owns only the tunnel it creates; it never changes unrelated VPNs. */
object AppVpn {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    internal var status by mutableStateOf(MacWireGuard.Status.OFF)
        private set
    var busy by mutableStateOf(false)
        private set
    var message by mutableStateOf<String?>(null)
        private set
    var configVersion by mutableStateOf(0)
        private set
    var checked by mutableStateOf(false)
        private set
    var toolsReady by mutableStateOf(false)
        private set
    private fun prefs(c: Context) = c.applicationContext.getSharedPreferences("ipvio_vpn", Context.MODE_PRIVATE)

    fun profiles(c: Context): List<Pair<String, String>> {
        val p = prefs(c)
        val items = p.all.keys.filter { it.startsWith("profile:") }.map { k ->
            val id = k.removePrefix("profile:")
            id to p.getString("label:$id", "WireGuard profile").orEmpty()
        }.sortedBy { it.second.lowercase() }
        return if (p.contains("cfg")) listOf("legacy" to "Existing profile") + items else items
    }

    fun selected(c: Context): String? {
        val ids = profiles(c).map { it.first }
        return prefs(c).getString("mac_selected", null)?.takeIf { it in ids } ?: ids.firstOrNull()
    }

    private fun config(c: Context): String? {
        val id = selected(c) ?: return null
        return prefs(c).getString(if (id == "legacy") "cfg" else "profile:$id", null)?.let(Secrets::decrypt)
    }

    private fun editable() = checked && !busy && status == MacWireGuard.Status.OFF
    fun select(c: Context, id: String) {
        if (!editable() || profiles(c).none { it.first == id }) return
        if (prefs(c).edit().putString("mac_selected", id).commit()) configVersion++
        else message = "Could not save selection."
    }

    fun save(c: Context, label: String, text: String): String? {
        if (!editable()) return "Disconnect the VPN before editing profiles."
        val config = try { MacWireGuard.normalize(text) } catch (e: Exception) {
            return e.message?.takeIf { e is IllegalArgumentException || e is IllegalStateException } ?: "Invalid configuration."
        }
        val encrypted = Secrets.encrypt(config) ?: return "Could not encrypt this profile. Nothing was saved."
        val id = UUID.randomUUID().toString()
        val name = label.filter { !it.isISOControl() }.take(80).ifBlank { "WireGuard profile" }
        if (!prefs(c).edit().putString("profile:$id", encrypted).putString("label:$id", name)
                .putString("mac_selected", id).commit()) return "Could not save this profile."
        configVersion++
        return null
    }

    fun remove(c: Context) {
        if (!editable()) return
        val id = selected(c) ?: return
        val edit = prefs(c).edit().remove("mac_selected")
        if (id == "legacy") edit.remove("cfg").remove("selected_bundled")
        else edit.remove("profile:$id").remove("label:$id")
        if (edit.commit()) configVersion++ else message = "Could not delete this profile."
    }

    suspend fun refresh() {
        if (busy) return
        val (ready, actual) = withContext(Dispatchers.IO) { MacWireGuard.available() to MacWireGuard.status() }
        if (!busy) { toolsReady = ready; status = actual; checked = true }
    }

    fun change(c: Context, up: Boolean) {
        if (!checked || busy || (up && status != MacWireGuard.Status.OFF)) return
        val conf = if (up) config(c) else null
        if (up && conf == null) { message = "Could not read the encrypted profile. Import it again."; return }
        busy = true
        message = if (up) "Connecting — approve the macOS administrator prompt." else "Disconnecting — approve the macOS administrator prompt."
        scope.launch {
            val (ok, actual) = withContext(Dispatchers.IO) {
                val ok = runCatching { MacWireGuard.change(up, conf) }.getOrDefault(false)
                ok to MacWireGuard.status()
            }
            status = actual
            message = when {
                ok && up && actual == MacWireGuard.Status.ACTIVE -> null
                ok && !up && actual == MacWireGuard.Status.OFF -> null
                actual == MacWireGuard.Status.CLEANUP -> "Tunnel state needs attention. Disconnect before trying again."
                else -> "Operation cancelled or failed. Check WireGuard tools and macOS authorization."
            }
            busy = false
        }
    }
}
