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

@Composable
internal fun VpnSection(ctx: Context) {
    val scope = rememberCoroutineScope()
    var info by remember { mutableStateOf<String?>(null) }
    val profiles = remember(AppVpn.configVersion) { AppVpn.profiles(ctx) }
    val selected = remember(AppVpn.configVersion) { AppVpn.selected(ctx) }
    val index = profiles.indexOfFirst { it.first == selected }
    val editable = !AppVpn.busy && AppVpn.status == MacWireGuard.Status.OFF
    LaunchedEffect(Unit) { while (true) { AppVpn.refresh(); delay(3000) } }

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
            else AppVpn.save(ctx, uri.toString().substringAfterLast('/').removeSuffix(".conf"), imported)
                ?: "WireGuard profile saved encrypted."
        }
    }

    SectionTitle("VPN")
    Hint("Connect to your WireGuard provider directly from LiteStream. macOS administrator approval is required to start or stop the tunnel.")
    Hint("The tunnel affects device traffic according to the profile's routes, including VLC. No kill switch. The VPN may stay active after quitting; reopen LiteStream to disconnect.")
    if (!AppVpn.toolsReady) Hint("One-time setup in Terminal: brew install wireguard-tools bash")
    if (profiles.isNotEmpty()) {
        if (editable) SelectRow("VPN profile", profiles.getOrNull(index)?.second ?: "Select profile",
            profiles.map { it.second }, index) { AppVpn.select(ctx, profiles[it].first) }
        else Hint("Disconnect before switching profiles.")
    }
    StatusLine(when {
        AppVpn.busy -> AppVpn.message
        AppVpn.status == MacWireGuard.Status.ACTIVE -> "VPN interface active — peer connectivity not verified"
        AppVpn.status == MacWireGuard.Status.CLEANUP -> "Tunnel needs attention"
        else -> "VPN off"
    })
    if (!AppVpn.busy) {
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
}
