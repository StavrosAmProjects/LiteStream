package com.ipvio.stream

import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

internal const val dedicatedVpnSettings = true

@Composable
private fun WatchVpnStatus() {
    LaunchedEffect(Unit) { while (true) { AppVpn.refresh(); delay(3000) } }
}

@Composable
internal fun VpnSettingsSummary(): String {
    WatchVpnStatus()
    return when {
        AppVpn.busy -> "VPN operation in progress"
        !AppVpn.checked -> "Checking tunnel status…"
        AppVpn.status == MacWireGuard.Status.ACTIVE -> "Interface active · Manage connection"
        AppVpn.status == MacWireGuard.Status.CLEANUP -> "Needs attention · Manage connection"
        !AppVpn.toolsReady -> "Setup required · Configure WireGuard"
        else -> "Off · Connect or manage profiles"
    }
}

@Composable
internal fun VpnSection(ctx: Context) {
    val scope = rememberCoroutineScope()
    var info by remember { mutableStateOf<String?>(null) }
    val profiles = remember(AppVpn.configVersion) { AppVpn.profiles(ctx) }
    val selected = remember(AppVpn.configVersion) { AppVpn.selected(ctx) }
    val index = profiles.indexOfFirst { it.first == selected }
    val editable = AppVpn.checked && !AppVpn.busy && AppVpn.status == MacWireGuard.Status.OFF
    WatchVpnStatus()

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val imported = withContext(Dispatchers.IO) {
                runCatching {
                    ctx.contentResolver.openInputStream(uri)?.use { input ->
                        val bytes = input.readNBytes(VpnLogic.MAX_BYTES + 1)
                        if (bytes.size > VpnLogic.MAX_BYTES) null else String(bytes, Charsets.UTF_8)
                    }
                }.getOrNull()
            }
            info = if (imported == null) "Could not read the profile or the file is too large."
            else AppVpn.save(ctx, uri.lastPathSegment.orEmpty().removeSuffix(".conf"), imported)
                ?: "WireGuard profile saved encrypted."
        }
    }

    SectionTitle("Connection")
    StatusLine(when {
        AppVpn.busy -> AppVpn.message
        !AppVpn.checked -> "Checking tunnel status…"
        AppVpn.status == MacWireGuard.Status.ACTIVE -> "VPN interface active — peer connectivity not verified"
        AppVpn.status == MacWireGuard.Status.CLEANUP -> "Tunnel needs attention"
        else -> "VPN off"
    })
    if (AppVpn.checked && !AppVpn.toolsReady) Hint("One-time setup in Terminal: brew install wireguard-tools bash")
    if (profiles.isNotEmpty()) {
        if (editable) SelectRow("VPN profile", profiles.getOrNull(index)?.second ?: "Select profile",
            profiles.map { it.second }, index) { AppVpn.select(ctx, profiles[it].first) }
        else Hint("Disconnect before switching profiles.")
    }
    if (AppVpn.checked && !AppVpn.busy) {
        if (AppVpn.status != MacWireGuard.Status.OFF) {
            PillButton("Disconnect VPN") { info = null; AppVpn.change(ctx, false) }
        } else {
            if (selected != null && AppVpn.toolsReady) {
                PillButton("Connect VPN", light = true) { info = null; AppVpn.change(ctx, true) }
            }
            PillButton("Import WireGuard profile", light = selected == null) {
                try { picker.launch(arrayOf("*/*")) } catch (_: Exception) { info = "File picker unavailable." }
            }
            if (selected != null) ConfirmPill("Delete selected profile") { AppVpn.remove(ctx); info = null }
        }
        StatusLine(AppVpn.message)
    }
    StatusLine(info)
    Hint("macOS administrator approval is required to start or stop the tunnel. Routes apply to device traffic, including VLC. No kill switch. VPN may stay active after quitting; reopen LiteStream to disconnect.")
}
