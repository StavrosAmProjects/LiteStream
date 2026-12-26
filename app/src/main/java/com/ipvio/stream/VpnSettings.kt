package com.ipvio.stream

import android.app.Activity
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// Android keeps its existing General settings placement.
internal const val dedicatedVpnSettings = false
@Composable internal fun VpnSettingsSummary(): String = "WireGuard"

/** Optional WireGuard controls. Config is stored only through Secrets and the tunnel starts only on user action. */
@Composable
internal fun VpnSection(ctx: Context) {
    val scope = rememberCoroutineScope()
    var info by remember { mutableStateOf<String?>(null) }
    val hasConfig = remember(AppVpn.configVersion) { AppVpn.hasConfig(ctx) }
    val profiles = remember { AppVpn.bundledProfiles(ctx) }
    val selected = remember(AppVpn.configVersion) { AppVpn.selectedBundled(ctx) }
    var pickerUnavailable by remember { mutableStateOf(false) }

    val consent = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) scope.launch { AppVpn.connect(ctx) }
        else info = "VPN permission was not granted."
    }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val contents = withContext(Dispatchers.IO) {
                runCatching {
                    ctx.contentResolver.openInputStream(uri)?.use { input ->
                        val out = java.io.ByteArrayOutputStream()
                        val buffer = ByteArray(2048)
                        while (out.size() <= VpnLogic.MAX_BYTES) {
                            val n = input.read(buffer)
                            if (n < 0) break
                            out.write(buffer, 0, n)
                        }
                        String(out.toByteArray(), Charsets.UTF_8)
                    }
                }.getOrNull()
            }
            info = AppVpn.save(ctx, contents.orEmpty()) ?: "WireGuard configuration saved securely."
        }
    }

    SectionTitle("VPN")
    Hint("Import a WireGuard configuration from your VPN provider. It is encrypted on this device and is never displayed. VPN remains off until you connect it here and approve Android's VPN prompt. If the tunnel drops, there is no kill switch.")
    if (profiles.isNotEmpty()) {
        val selectedIndex = profiles.indexOfFirst { it.first == selected }
        SelectRow("VPN country", profiles.getOrNull(selectedIndex)?.second ?: "Choose country",
            profiles.map { it.second }, selectedIndex) { index ->
            scope.launch {
                if (AppVpn.state != AppVpn.St.OFF) AppVpn.disconnect(ctx)
                info = AppVpn.selectBundled(ctx, profiles[index].first)
                    ?: "${profiles[index].second} saved. Press Connect VPN to start."
            }
        }
    }
    if (!hasConfig) {
        PillButton("Choose WireGuard file", light = true) {
            try { picker.launch(arrayOf("*/*")) } catch (_: Exception) { pickerUnavailable = true }
        }
    } else {
        AppVpn.server(ctx)?.let { Text("Server: $it", color = Muted, fontSize = 15.sp, raw = true) }
        StatusLine(when (AppVpn.state) {
            AppVpn.St.ON -> "VPN connected"
            AppVpn.St.CONNECTING -> "Connecting…"
            AppVpn.St.ERROR -> AppVpn.message ?: "Connection failed"
            AppVpn.St.OFF -> "VPN off"
        })
        if (AppVpn.state == AppVpn.St.ON || AppVpn.state == AppVpn.St.CONNECTING) {
            PillButton("Disconnect VPN") { scope.launch { AppVpn.disconnect(ctx) } }
        } else {
            PillButton("Connect VPN", light = true) {
                val intent = AppVpn.consentIntent(ctx)
                if (intent == null) scope.launch { AppVpn.connect(ctx) } else consent.launch(intent)
            }
        }
        PillButton("Choose another file") {
            try { picker.launch(arrayOf("*/*")) } catch (_: Exception) { pickerUnavailable = true }
        }
        ConfirmPill("Delete VPN configuration") {
            scope.launch { AppVpn.disconnect(ctx); AppVpn.remove(ctx); info = null }
        }
    }
    if (pickerUnavailable) Hint("File picker is unavailable on this device.")
    StatusLine(info)
}
