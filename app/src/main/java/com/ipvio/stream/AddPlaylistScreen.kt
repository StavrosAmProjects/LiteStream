package com.ipvio.stream

import androidx.compose.ui.graphics.lerp
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.focusable
import androidx.compose.foundation.clickable
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import android.os.Handler
import android.os.Looper
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun AddPlaylistScreen(editProviderIndex: Int = -1, onDone: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val editTarget = PlaylistStore.lists.getOrNull(editProviderIndex)
    // Last entered playlist that has not finished loading (crash, power loss, abort): prefill
    val pend = remember { PlaylistStore.pending(ctx) }
    val pendX = remember { pend?.let { LoadLogic.xtreamParts(it.url) } }
    val editX = remember(editTarget?.url) { editTarget?.url?.let { XtreamLogic.fromUrl(it) } }
    var xtream by remember(editProviderIndex) { mutableStateOf(editX != null || pendX != null) }
    // Round 20: Stalker portal (portal address + MAC address)
    val pendS = remember { pend?.url?.let { StalkerLogic.parse(it) } }
    var stalker by remember { mutableStateOf(pendS != null) }
    var portal by remember { mutableStateOf(pendS?.portal ?: "") }
    var mac by remember { mutableStateOf(pendS?.mac ?: "00:1A:79:") }
    // Optional: some providers also want serial number and device IDs (as in TiviMate / STB Emu)
    var sn by remember { mutableStateOf(pendS?.sn ?: "") }
    var devId by remember { mutableStateOf(pendS?.id1 ?: "") }
    var devId2 by remember { mutableStateOf(pendS?.id2 ?: "") }
    var url by remember { mutableStateOf(if (pend != null && pendX == null && pendS == null) pend.url else "") }
    var providerName by remember { mutableStateOf("") }
    var host by remember(editProviderIndex) { mutableStateOf(editX?.base ?: pendX?.first ?: "") }
    var user by remember(editProviderIndex) { mutableStateOf(editX?.user ?: pendX?.second ?: "") }
    var pass by remember(editProviderIndex) { mutableStateOf(editX?.pass ?: pendX?.third ?: "") }
    var showPass by remember { mutableStateOf(false) }
    // Backup servers (optional): after an interrupted entry, restore the ones already saved
    val backups = remember { backupList(pend?.url?.let { PlaylistStore.backups(ctx, it) } ?: emptyList()) }
    var showBackups by remember { mutableStateOf(backups.any(String::isNotBlank)) }
    var phonePending by remember { mutableStateOf<ProviderImport?>(null) }
    var providerChoice by remember { mutableStateOf<ProviderImport?>(null) }
    var pendingBackups by remember { mutableStateOf(emptyList<String>()) }
    var pendingPlaylistUrl by remember { mutableStateOf<String?>(null) }
    var pendingPlaylistName by remember { mutableStateOf("") }
    var pendingPlaylistItems by remember { mutableStateOf<List<Item>>(emptyList()) }
    var pendingPlaylistRestore by remember { mutableIntStateOf(-1) }
    var customizeUrl by remember { mutableStateOf<String?>(null) }
    var customizeItems by remember { mutableStateOf<List<Item>?>(null) }
    var customizeName by remember { mutableStateOf("") }
    var setupPath by remember { mutableStateOf<String?>(null) }
    var serving by remember { mutableStateOf(false) }
    // The local phone server starts only when the user opens phone setup.
    val ip = remember { PhoneImport.localIp() }
    val receiver = remember {
        PhoneImport(onReceive = { inp ->
            Handler(Looper.getMainLooper()).post {
                val u = if (inp.isXtream) inp.url.takeIf { XtreamLogic.fromUrl(it) != null } ?: PlaylistStore.xtreamUrl(inp.host, inp.user, inp.pass) else inp.url
                stalker = false
                if (inp.isXtream) { xtream = true; host = inp.host; user = inp.user; pass = inp.pass } else { xtream = false; url = inp.url }
                if (u == null) PlaylistStore.error = "Angaben unvollständig: Server, Benutzername und Passwort nötig."
                else if (editTarget != null) phonePending = ProviderImport(editTarget.name, inp)
                else scope.launch { if (PlaylistStore.load(ctx, u, true)) onDone() }
            }
        }, setupOnly = true)
    }
    suspend fun addProvider(finalUrl: String, name: String = providerName) {
        pendingPlaylistRestore = PlaylistStore.active
        PlaylistStore.error = null
        val preview = runCatching { PlaylistStore.prepareCountryFilterPreview(ctx, finalUrl) }
            .getOrElse { PlaylistStore.error = PlaylistLogic.friendlyError(it); emptyList() }
        if (PlaylistStore.error != null) return
        pendingPlaylistUrl = finalUrl
        pendingPlaylistName = name.ifBlank { PlaylistStore.hostOf(finalUrl) }
        pendingPlaylistItems = preview
    }
    fun chooseProviderMode(mode: String) {
        val imported = providerChoice
        val finalUrl = imported?.let {
            it.input.url.takeIf { XtreamLogic.fromUrl(it) != null }
                ?: PlaylistStore.xtreamUrl(it.input.host, it.input.user, it.input.pass)
        } ?: pendingPlaylistUrl
        if (finalUrl == null) { PlaylistStore.error = "Angaben unvollständig oder ungültig."; return }
        if (mode == "customize") {
            if (imported == null) {
                if (pendingPlaylistItems.isEmpty()) { PlaylistStore.error = "No live TV categories were found to customize."; return }
                customizeUrl = finalUrl
                customizeItems = pendingPlaylistItems
                customizeName = pendingPlaylistName
            } else {
                val account = XtreamLogic.fromUrl(finalUrl) ?: return
                scope.launch {
                    PlaylistStore.error = null
                    val categories = runCatching {
                        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { PlaylistStore.xtreamApi().liveCategoryPreview(account) }
                    }.getOrElse {
                        PlaylistStore.error = "Could not load provider categories. Check the connection and try again."
                        emptyList()
                    }
                    if (categories.isEmpty()) {
                        if (PlaylistStore.error == null) PlaylistStore.error = "The provider returned no live TV categories."
                    } else {
                        customizeUrl = finalUrl
                        customizeItems = categories
                        customizeName = imported.name
                    }
                }
            }
            return
        }
        providerChoice = null
        val backupsForProvider = pendingBackups
        pendingBackups = emptyList()
        if (backupsForProvider.isNotEmpty()) PlaylistStore.setBackups(ctx, finalUrl, backupsForProvider)
        CountryFilterStore.write(ctx, finalUrl, if (mode == "none") emptySet() else null)
        scope.launch {
            val name = imported?.name ?: pendingPlaylistName
            val ok = if (imported == null) PlaylistStore.adoptCached(ctx, finalUrl, name)
                else PlaylistStore.load(ctx, finalUrl, true)
            if (!ok) return@launch
            if (imported != null && imported.name.isNotBlank()) PlaylistStore.rename(ctx, PlaylistStore.active, imported.name)
            pendingPlaylistUrl = null; pendingPlaylistName = ""; pendingPlaylistItems = emptyList(); pendingPlaylistRestore = -1
            onDone()
        }
    }
    fun startPhoneSetup() {
        val path = receiver.startSetup()
        if (path == null || ip == null) {
            receiver.stop()
            setupPath = null
            serving = false
            PlaylistStore.error = "Die Einrichtung vom Handy ist nicht verfügbar. Prüfe die WLAN-Verbindung des Fernsehers."
        } else {
            PlaylistStore.error = null
            setupPath = path
            serving = true
        }
    }
    val requestPhoneSetup = rememberLocalNetworkAccess(::startPhoneSetup) {
        PlaylistStore.error = "Local network access is needed to set up this provider from your phone."
    }
    LaunchedEffect(editProviderIndex) { if (editTarget != null) requestPhoneSetup() }
    LaunchedEffect(setupPath) {
        val path = setupPath ?: return@LaunchedEffect
        delay(PhoneImport.SETUP_LIFETIME_MS)
        if (setupPath == path) {
            receiver.stop()
            setupPath = null
            serving = false
            PlaylistStore.error = Lang.tr("Einrichtungssitzung abgelaufen. Starte eine neue.")
        }
    }
    DisposableEffect(Unit) {
        // Round 20: upload a playlist file from the phone, read the crash report on the phone
        receiver.uploadDir = ImportFiles.tmpDir(ctx)
        receiver.saveUpload = { name, f -> ImportFiles.save(ctx, name, f) }
        receiver.discardUpload = { url -> ImportFiles.discard(ctx, url) }
        receiver.crash = { ImportFiles.crashText(ctx) }
        // Full transfer from another device (settings, history, playlists with logins): also possible from the phone page
        receiver.restore = { t ->
            val ok = Backup.restoreText(ctx, t) >= 0
            if (ok) Handler(Looper.getMainLooper()).postDelayed({ Profiles.restart(ctx) }, 1500)
            ok
        }
        receiver.onEpg = { u ->
            Handler(Looper.getMainLooper()).post {
                Xmltv.setCustom(ctx, u)
                if (PlaylistStore.channels.isNotEmpty()) Xmltv.start(ctx, PlaylistStore.epgUrls, PlaylistStore.channels)
            }
        }
        receiver.onList = { name, bytes ->
            Handler(Looper.getMainLooper()).post { ListImportApply.run(ctx, name, bytes) }
        }
        receiver.onSetupReceive = { input ->
            Handler(Looper.getMainLooper()).post {
                val imported = ProviderImport(input.name.ifBlank { editTarget?.name ?: input.host.ifBlank { "Provider" } }, input, input.url.startsWith("file:"))
                // The token is one-use; close the setup-only listener before TV confirmation.
                receiver.stop()
                setupPath = null
                serving = false
                phonePending = imported
            }
        }
        onDispose { receiver.stop() }
    }
    val canCancel = PlaylistStore.lists.isNotEmpty() || PlaylistStore.channels.isNotEmpty()
    val pickFile = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val u = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { ImportFiles.fromUri(ctx, uri) }
            if (u == null) PlaylistStore.error = "Das ist keine gültige M3U-Datei."
            else addProvider(u)
        }
    }
    val pickProviderFile = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val imported = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                runCatching { ctx.contentResolver.openInputStream(uri)?.use(ProviderImportLogic::read)?.let(ProviderImportLogic::parse) }.getOrNull()
            }
            if (imported == null) PlaylistStore.error = "Keine gültige Anbieterdaten-Datei. Unterstützt werden TXT, JSON und vollständige Xtream- oder M3U-Adressen."
            else {
                PlaylistStore.error = null
                phonePending = imported
            }
        }
    }
    // Backup of another device (with playlists and logins): load the file, the app restarts with everything in place
    val pickBackup = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val n = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                runCatching {
                    val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: return@runCatching -1
                    if (bytes.size > 4 * 1024 * 1024) -1 else Backup.restoreText(ctx, String(bytes, Charsets.UTF_8))
                }.getOrDefault(-1)
            }
            if (n >= 0) Profiles.restart(ctx) else PlaylistStore.error = "Keine gültige Sicherung gefunden."
        }
    }
    BackHandler(enabled = customizeUrl != null || providerChoice != null || pendingPlaylistUrl != null || canCancel) {
        when {
            customizeUrl != null -> { customizeUrl = null; customizeItems = null }
            providerChoice != null -> { providerChoice = null; pendingBackups = emptyList() }
            pendingPlaylistUrl != null -> {
                val restore = pendingPlaylistRestore
                pendingPlaylistUrl = null; pendingPlaylistName = ""; pendingPlaylistItems = emptyList(); pendingPlaylistRestore = -1
                if (restore in PlaylistStore.lists.indices) scope.launch { PlaylistStore.switchTo(ctx, restore) }
                else onDone()
            }
            else -> { PlaylistStore.clearPending(ctx); onDone() }
        }
    }

    // Interrupted in the middle of loading last time: continue automatically without entering anything again
    LaunchedEffect(Unit) {
        val p = pend ?: return@LaunchedEffect
        when {
            p.autoResume && !PlaylistStore.loading -> { if (PlaylistStore.load(ctx, p.url, true, resumed = true)) onDone() }
            p.interrupted -> PlaylistStore.error = "Das Laden wurde mehrmals unterbrochen. Deine Angaben sind gespeichert – drücke „Hinzufügen“, um es erneut zu versuchen."
            p.msg != null -> PlaylistStore.error = p.msg
        }
    }

    if (PlaylistStore.loading) { PlaylistLoadingOverlay(); return }

    // Start on phone setup, the preferred TV onboarding path; never open the keyboard on first focus.
    val startFocus = remember { FocusRequester() }
    LaunchedEffect(Unit) { if (editTarget == null) { delay(120); runCatching { startFocus.requestFocus() } } }

    // Phone (narrow or portrait): single column, without the phone card, smaller margins
    val cfg = androidx.compose.ui.platform.LocalConfiguration.current
    val compact = cfg.screenWidthDp < 900 || cfg.screenHeightDp > cfg.screenWidthDp
    // Everything should be visible at a glance: the screen is drawn a little smaller (TV 15 %, phone 8 %)
    // and scrolls without animation (the app-wide soft scrolling made this screen trail behind the cursor).
    val d0 = androidx.compose.ui.platform.LocalDensity.current
    val dense = remember(d0.density, d0.fontScale, compact) { androidx.compose.ui.unit.Density(d0.density * (if (compact) 0.92f else 0.85f), d0.fontScale) }
    CompositionLocalProvider(
        androidx.compose.ui.platform.LocalDensity provides dense,
        androidx.compose.foundation.gestures.LocalBringIntoViewSpec provides InstantSpec
    ) {
    Row(
        Modifier.fillMaxSize()
            .background(Brush.radialGradient(listOf(lerp(Bg, Accent1, 0.14f), Bg), radius = 1400f))
            .padding(horizontal = if (compact) 10.dp else 28.dp, vertical = if (compact) 6.dp else 12.dp),
        horizontalArrangement = Arrangement.spacedBy(if (compact) 0.dp else 28.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left: the form
        Column(
            // Padding in the scroll area: the focused button is enlarged and must not be cut off
            Modifier.weight(1.1f).fillMaxHeight().verticalScroll(rememberScrollState()).padding(if (compact) 6.dp else 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BrandMark(Modifier.size(36.dp))
                Text("LiteStream", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                Text(if (editTarget == null) "Playlist hinzufügen" else Lang.tr("Am Handy bearbeiten"), color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 14.dp))
            }
            if (editTarget == null) {
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp, vertical = 5.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FocusButton(Lang.tr("Am Handy einrichten").uppercase(Lang.locale()), Modifier.focusRequester(startFocus), primary = true, compact = true, onClick = { requestPhoneSetup() })
                FocusButton(Lang.tr("Anbieterdaten-Datei importieren").uppercase(Lang.locale()), compact = true) {
                    try { pickProviderFile.launch(arrayOf("text/*", "application/json", "application/octet-stream")) }
                    catch (e: Exception) { PlaylistStore.error = "Auf diesem Gerät gibt es keine Dateiauswahl." }
                }
            }
            if (compact) PhoneCard(
                Modifier.fillMaxWidth().heightIn(min = 180.dp, max = 300.dp),
                if (serving && ip != null && setupPath != null) "http://$ip:${receiver.port}$setupPath" else null,
                onStart = ::startPhoneSetup
            )
            // Many new users ask which link to enter: say clearly that the app brings no content of its own
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(DS.RadiusM)).background(Color(0x14FFFFFF)).border(1.dp, Surf2, RoundedCornerShape(DS.RadiusM)).padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text("Wichtig zu wissen", color = Accent2, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(Lang.tr("LiteStream TV ist nur ein Abspielgerät. Die App liefert selbst keine Sender, Filme, Serien und keine Playlist. Den Link oder die Zugangsdaten bekommst du von deinem IPTV-Anbieter oder aus deiner eigenen Quelle. Wir können dir keinen Link nennen."),
                    color = Muted, fontSize = 12.sp, lineHeight = 16.sp)
            }
            // The padding sits inside the scrolling row: an enlarged (focused) button must not be cut off at its edge
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp, vertical = 5.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FocusButton("M3U-Link", primary = !xtream && !stalker, compact = true) { xtream = false; stalker = false }
                FocusButton("Xtream-Login", primary = xtream && !stalker, compact = true) { xtream = true; stalker = false }
                FocusButton("Stalker-Portal", primary = stalker, compact = true) { stalker = true; xtream = false }
            }
            Field(providerName, { providerName = it }, Lang.tr("Anbietername"))
            if (stalker) {
                Field(portal, { portal = it }, "Portal-Adresse (z. B. http://portal.tld:8080/c/)")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Field(mac, { mac = it }, "MAC-Adresse", Modifier.weight(1f))
                    Field(sn, { sn = it }, "Seriennummer (optional)", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Field(devId, { devId = it }, "Device ID (optional)", Modifier.weight(1f))
                    Field(devId2, { devId2 = it }, "Device ID 2 (optional)", Modifier.weight(1f))
                }
                Text("Seriennummer und Device IDs nur eintragen, wenn dein Anbieter sie verlangt (wie bei TiviMate oder STB Emu). Leer = die App erzeugt eigene Werte.", color = Muted, fontSize = 12.sp, lineHeight = 16.sp)
            } else if (!xtream) {
                Field(url, { url = it }, "http://…/playlist.m3u")
                Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp, vertical = 5.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FocusButton("Aus Zwischenablage einfügen", compact = true) {
                        val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        cm.primaryClip?.getItemAt(0)?.text?.let { url = it.toString() }
                    }
                    // Round 20: M3U file from the device (USB stick, Downloads …); on devices without a file picker via the phone page
                    FocusButton("Datei vom Gerät", compact = true) {
                        try { pickFile.launch(arrayOf("*/*")) }
                        catch (e: Exception) { PlaylistStore.error = "Auf diesem Gerät gibt es keine Dateiauswahl. Lade die Datei über die Handy-Seite rechts hoch." }
                    }
                }
            } else {
                Field(host, { host = it }, "Server (z. B. http://server.tld:8080)")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Field(user, { user = it }, "Benutzername", Modifier.weight(1f))
                    Field(pass, { pass = it }, "Passwort", Modifier.weight(1f), password = !showPass)
                }
                Row(Modifier.padding(horizontal = 8.dp, vertical = 5.dp)) {
                    FocusButton(if (showPass) "Passwort verbergen" else "Passwort anzeigen", compact = true) { showPass = !showPass }
                }
                FocusButton(Lang.tr("Backup-Server") + if (showBackups) " −" else " +", compact = true) { showBackups = !showBackups }
                if (showBackups) {
                    BackupFields(backups)
                    Row(Modifier.padding(horizontal = 8.dp, vertical = 5.dp)) {
                        FocusButton("+ Backup-Server", compact = true) { backups.add("") }
                    }
                    Text(BACKUP_HINT, color = Muted, fontSize = 15.sp)
                }
            }
            PlaylistStore.error?.let { Text(it, color = DS.Danger, fontSize = 14.sp, lineHeight = 18.sp) }
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp, vertical = 5.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FocusButton(if (PlaylistStore.loading) "Lade…" else "Hinzufügen", primary = true, compact = true) {
                    if (PlaylistStore.loading) return@FocusButton
                    val finalUrl = if (stalker) StalkerLogic.source(portal, mac, sn, devId, devId2)?.encode() else if (xtream) XtreamLogic.fromUrl(url)?.let { url } ?: PlaylistStore.xtreamUrl(host, user, pass) else url
                    if (finalUrl == null) PlaylistStore.error = if (stalker) "Angaben unvollständig: Portal-Adresse und MAC-Adresse (z. B. 00:1A:79:12:34:56) nötig." else "Angaben unvollständig: Server, Benutzername und Passwort nötig."
                    else if (xtream && !stalker && !backupsValid(backups)) PlaylistStore.error = BACKUP_INVALID
                    else {
                        if (xtream && !stalker) {
                            val input = PhoneImportLogic.toInput(mapOf("url" to finalUrl, "name" to providerName))
                            if (input == null) PlaylistStore.error = "Angaben unvollständig oder ungültig."
                            else { pendingBackups = backups.toList(); providerChoice = ProviderImport(providerName.ifBlank { input.host }, input) }
                        } else scope.launch { addProvider(finalUrl) }
                    }
                }
                if (canCancel) FocusButton("Abbrechen", compact = true) { PlaylistStore.clearPending(ctx); onDone() }
                // Nothing to add yet (first start): demo mode with sample entries and neutral placeholders, so the UI can be explored.
                // Settings then offer "Playlist hinzufügen" to leave it.
                else FocusButton("Weiter ohne Playlist", compact = true) { PlaylistStore.clearPending(ctx); PlaylistStore.error = null; DemoMode.enter(); onDone() }
            }
            // Second device? Take everything over in one step
            Text("Schon ein anderes Gerät mit IPVIO Stream? Spiele die Sicherung ein: Playlists, Zugangsdaten, Verlauf, Favoriten und Einstellungen sind danach sofort da.", color = Muted, fontSize = 12.sp, lineHeight = 16.sp)
            Row(Modifier.padding(horizontal = 8.dp, vertical = 5.dp)) {
                FocusButton("Sicherung von anderem Gerät einspielen", compact = true) {
                    try { pickBackup.launch(arrayOf("*/*")) }
                    catch (e: Exception) { PlaylistStore.error = "Auf diesem Gerät gibt es keine Dateiauswahl. Spiele die Sicherung über die Handy-Seite rechts ein." }
                }
            }
            } else {
                Text(editTarget.name, color = Accent2, fontSize = 18.sp, fontWeight = FontWeight.Bold, raw = true)
                Text(Lang.tr("Gespeicherte Zugangsdaten bleiben auf dem Fernseher. Der Anbieter ändert sich erst nach Bestätigung und erfolgreichem Laden."), color = Muted, fontSize = 15.sp, lineHeight = 19.sp)
                if (compact) PhoneCard(
                    Modifier.fillMaxWidth().heightIn(min = 180.dp, max = 300.dp),
                    if (serving && ip != null && setupPath != null) "http://$ip:${receiver.port}$setupPath" else null,
                    onStart = ::startPhoneSetup
                )
                PlaylistStore.error?.let { Text(it, color = DS.Danger, fontSize = 14.sp, lineHeight = 18.sp) }
                FocusButton("Abbrechen", compact = true) {
                    PlaylistStore.clearPending(ctx)
                    receiver.stop()
                    onDone()
                }
            }
        }
        // Right: instructions for input on the phone
        if (!compact) PhoneCard(
            Modifier.weight(1f),
            if (serving && ip != null && setupPath != null) "http://$ip:${receiver.port}$setupPath" else null,
            onStart = ::startPhoneSetup
        )
    }
    }
    phonePending?.let { imported ->
        ProviderConfirmDialog(
            imported,
            confirmText = if (editTarget == null) Lang.tr("Bestätigen und hinzufügen") else Lang.tr("Bestätigen und ersetzen"),
            error = if (editTarget == null) null else PlaylistStore.error,
            onCancel = {
                if (imported.discardOnCancel) ImportFiles.discard(ctx, imported.input.url)
                phonePending = null
                receiver.stop()
                setupPath = null
                serving = false
            },
            onConfirm = {
                if (PlaylistStore.loading) return@ProviderConfirmDialog
                val finalUrl = imported.input.url.ifBlank {
                    if (imported.input.isXtream) PlaylistStore.xtreamUrl(imported.input.host, imported.input.user, imported.input.pass).orEmpty()
                    else ""
                }
                if (finalUrl.isBlank()) PlaylistStore.error = "Angaben unvollständig oder ungültig."
                else if (editTarget != null) {
                    val newUrl = PlaylistLogic.normalizeUrl(finalUrl)
                    val oldUrl = PlaylistLogic.normalizeUrl(editTarget.url)
                    when {
                        newUrl == null -> PlaylistStore.error = "Angaben unvollständig oder ungültig."
                        newUrl == oldUrl -> {
                            if (imported.name.isNotBlank()) PlaylistStore.rename(ctx, editProviderIndex, imported.name)
                            if (imported.discardOnCancel) ImportFiles.discard(ctx, imported.input.url)
                            phonePending = null
                            receiver.stop()
                            setupPath = null
                            serving = false
                            onDone()
                        }
                        !ProviderEditLogic.canReplace(PlaylistStore.lists.map { it.url }, editProviderIndex, newUrl) -> {
                            if (imported.discardOnCancel) ImportFiles.discard(ctx, imported.input.url)
                            phonePending = null
                            PlaylistStore.error = Lang.tr("Diese Adresse ist bereits als Playlist gespeichert.")
                        }
                        else -> {
                            val previousActive = PlaylistStore.active
                            phonePending = null
                            receiver.stop()
                            setupPath = null
                            serving = false
                            scope.launch {
                                if (IdAlias.isWaiting()) {
                                    PlaylistStore.error = "Saved playlist identity is temporarily unavailable. Try again shortly."
                                    phonePending = imported
                                    return@launch
                                }
                                val previousAliases = IdAlias.list()
                                val oldLogin = XtreamLogic.fromUrl(editTarget.url)
                                val newLogin = XtreamLogic.fromUrl(newUrl)
                                if (oldLogin != null && newLogin != null)
                                    IdAlias.setMemory(IdAliasLogic.extend(previousAliases, oldLogin, newLogin))
                                val loaded = try { PlaylistStore.load(ctx, newUrl, true) }
                                catch (cancelled: kotlinx.coroutines.CancellationException) {
                                    IdAlias.setMemory(previousAliases)
                                    throw cancelled
                                } catch (failure: Exception) {
                                    IdAlias.setMemory(previousAliases)
                                    PlaylistStore.error = PlaylistLogic.friendlyError(failure)
                                    phonePending = imported
                                    return@launch
                                }
                                if (!loaded) {
                                    IdAlias.setMemory(previousAliases)
                                    phonePending = imported
                                    return@launch
                                }
                                if (!PlaylistStore.replaceSavedProvider(ctx, editProviderIndex, newUrl, imported.name, previousActive)) {
                                    IdAlias.setMemory(previousAliases)
                                    PlaylistStore.lists.indexOfFirst { it.url == newUrl }.takeIf { it >= 0 && it != editProviderIndex }?.let { PlaylistStore.remove(ctx, it) }
                                    if (previousActive in PlaylistStore.lists.indices) PlaylistStore.switchTo(ctx, previousActive)
                                    PlaylistStore.error = Lang.tr("Diese Adresse ist bereits als Playlist gespeichert.")
                                    phonePending = imported
                                    return@launch
                                }
                                if (oldLogin != null && newLogin != null) IdAlias.save(ctx)
                                if (previousActive != editProviderIndex && previousActive in PlaylistStore.lists.indices) PlaylistStore.switchTo(ctx, previousActive)
                                phonePending = null
                                onDone()
                            }
                        }
                    }
                }
                else {
                    phonePending = null
                    receiver.stop()
                    setupPath = null
                    serving = false
                    if (imported.input.isXtream) {
                        pendingBackups = emptyList()
                        providerChoice = imported
                    } else scope.launch { addProvider(finalUrl, imported.name) }
                }
            }
        )
    }
    (providerChoice?.name ?: pendingPlaylistName.takeIf { pendingPlaylistUrl != null })?.let { name ->
        ProviderChoiceDialog(
            name,
            canCustomize = providerChoice != null || pendingPlaylistItems.isNotEmpty(),
            onCancel = {
                if (providerChoice != null) { providerChoice = null; pendingBackups = emptyList() }
                else {
                    val restore = pendingPlaylistRestore
                    pendingPlaylistUrl = null; pendingPlaylistName = ""; pendingPlaylistItems = emptyList(); pendingPlaylistRestore = -1
                    if (restore in PlaylistStore.lists.indices) scope.launch { PlaylistStore.switchTo(ctx, restore) }
                    else onDone()
                }
            },
            onChoose = ::chooseProviderMode
        )
    }
    val providerPreview = customizeItems
    customizeUrl?.let { providerUrl ->
        Dialog(onDismissRequest = { customizeUrl = null; customizeItems = null }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
            CountryFilterScreen(
                providerPreview.orEmpty(), CountryFilterStore.read(ctx, providerUrl),
                onCancel = { customizeUrl = null; customizeItems = null },
                onDone = { selection ->
                    CountryFilterStore.write(ctx, providerUrl, selection)
                    val imported = providerChoice
                    val name = imported?.name ?: customizeName
                    val backupsForProvider = pendingBackups
                    providerChoice = null
                    pendingBackups = emptyList()
                    if (backupsForProvider.isNotEmpty()) PlaylistStore.setBackups(ctx, providerUrl, backupsForProvider)
                    customizeUrl = null
                    customizeItems = null
                    scope.launch {
                        val ok = if (imported == null) PlaylistStore.adoptCached(ctx, providerUrl, name)
                            else PlaylistStore.load(ctx, providerUrl, true)
                        if (!ok) return@launch
                        if (imported != null && name.isNotBlank()) PlaylistStore.rename(ctx, PlaylistStore.active, name)
                        pendingPlaylistUrl = null; pendingPlaylistName = ""; pendingPlaylistItems = emptyList(); pendingPlaylistRestore = -1
                        onDone()
                    }
                }
            )
        }
    }
}

@Composable
private fun ProviderConfirmDialog(
    imported: ProviderImport,
    confirmText: String = Lang.tr("Bestätigen und hinzufügen"),
    error: String? = null,
    onCancel: () -> Unit,
    onConfirm: () -> Unit
) {
    Dialog(onDismissRequest = onCancel) {
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(DS.RadiusXl)).background(Surf).border(2.dp, Surf2, RoundedCornerShape(DS.RadiusXl)).padding(26.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Anbieter prüfen", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(Lang.tr("Anbietername") + ":", color = Color.White, fontSize = 18.sp)
                Text(imported.name, color = Color.White, fontSize = 18.sp, raw = true)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(Lang.tr("Server") + ":", color = Muted, fontSize = 17.sp)
                Text(imported.serverLabel(), color = Muted, fontSize = 17.sp, raw = true)
            }
            Text(when { imported.input.isStalker -> "Stalker portal · device details hidden"; imported.input.isXtream -> "Xtream credentials · password hidden"; else -> "M3U address · credentials hidden" }, color = Muted, fontSize = 16.sp)
            error?.let { Text(it, color = DS.Danger, fontSize = 14.sp) }
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FocusButton("Abbrechen", compact = true, onClick = onCancel)
                FocusButton(confirmText, primary = true, compact = true, onClick = onConfirm)
            }
        }
    }
}

@Composable
private fun ProviderChoiceDialog(name: String, canCustomize: Boolean = true, onCancel: () -> Unit, onChoose: (String) -> Unit) {
    Dialog(onDismissRequest = onCancel) {
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(DS.RadiusXl)).background(Surf).border(2.dp, Surf2, RoundedCornerShape(DS.RadiusXl)).padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Provider: $name", color = Color.White, fontSize = 20.sp, maxLines = 1)
            Text("Choose the live TV categories to keep active.", color = Muted, fontSize = 16.sp)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FocusButton("All", primary = true, compact = true) { onChoose("all") }
                FocusButton("None", compact = true) { onChoose("none") }
                if (canCustomize) FocusButton("Customize", compact = true) { onChoose("customize") }
            }
            FocusButton("Cancel", compact = true, onClick = onCancel)
        }
    }
}

/** Scrolls to a focused element at once (no animation, small margin) instead of the app-wide soft scrolling. */
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
val InstantSpec = object : androidx.compose.foundation.gestures.BringIntoViewSpec {
    override val scrollAnimationSpec: androidx.compose.animation.core.AnimationSpec<Float> = androidx.compose.animation.core.snap()
    override fun calculateScrollDistance(offset: Float, size: Float, containerSize: Float): Float {
        val peek = 40f
        val leading = offset
        val trailing = offset + size
        return when {
            leading >= 0f && trailing <= containerSize -> 0f
            leading < 0f && trailing > containerSize -> 0f
            leading < 0f -> leading - peek
            else -> trailing - containerSize + peek
        }
    }
}

/** Card with instructions: enter the playlist conveniently on the phone instead of with the remote. */
@Composable
private fun PhoneCard(modifier: Modifier, address: String?, onStart: () -> Unit) {
    val shape = RoundedCornerShape(DS.RadiusXl)
    var bigQr by remember { mutableStateOf(false) }
    // The card scrolls (the focused QR code brings the rest into view), so nothing is cut off on small screens
    Column(
        modifier.fillMaxHeight().clip(shape).background(Surf).border(2.dp, Surf2, shape).verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Einfacher mit dem Handy", color = Accent2, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(
            "Mit der Fernbedienung zu tippen ist mühsam. Schick die Zugangsdaten lieber vom Handy:",
            color = Muted, fontSize = 15.sp, lineHeight = 21.sp
        )
        if (address == null) {
            Text("Starte eine zeitlich begrenzte Einrichtung. Der Fernseher muss im WLAN sein.", color = Muted, fontSize = 17.sp, lineHeight = 24.sp)
            FocusButton(Lang.tr("Am Handy einrichten").uppercase(Lang.locale()), primary = true, compact = true, onClick = onStart)
        } else {
            Step(1, "Handy mit demselben WLAN verbinden wie dieses Gerät.")
            Step(2, "Mit dem Handy scannen oder diese Adresse im Browser öffnen:")
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.weight(1f).clip(RoundedCornerShape(DS.RadiusM)).background(Bg).padding(horizontal = 18.dp, vertical = 12.dp)
                ) {
                    Text(address, color = Accent2, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, raw = true)
                }
                var qf by remember { mutableStateOf(false) }
                Column(
                    Modifier.clip(RoundedCornerShape(DS.RadiusM)).border(if (qf) 3.dp else 0.dp, Color.White, RoundedCornerShape(DS.RadiusM))
                        .onFocusChanged { qf = it.isFocused }.clickable { bigQr = true }.padding(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    QrImage(address, 110.dp)
                    Text("OK = groß", color = Muted, fontSize = 12.sp)
                }
            }
            Step(3, "Daten senden und danach am Fernseher prüfen und bestätigen.")
        }
    }
    if (bigQr && address != null) Dialog(onDismissRequest = { bigQr = false }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        val close = remember { FocusRequester() }
        LaunchedEffect(Unit) { delay(100); runCatching { close.requestFocus() } }
        Box(Modifier.fillMaxSize().background(Color(0xE6000000)).clickable { bigQr = false }.focusRequester(close).focusable(), contentAlignment = Alignment.Center) {
            Row(horizontalArrangement = Arrangement.spacedBy(40.dp), verticalAlignment = Alignment.CenterVertically) {
                QrImage(address, 440.dp)
                Column(Modifier.width(420.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Mit der Handy-Kamera scannen", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("Handy und dieses Gerät müssen im selben WLAN sein. Halte die Kamera auf das Bild. Es klappt auch aus einiger Entfernung.", color = Muted, fontSize = 18.sp, lineHeight = 26.sp)
                    Text("Oder Adresse im Browser eintippen:", color = Muted, fontSize = 16.sp)
                    Text(address, color = Accent2, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, raw = true)
                    Text("Zurück oder OK schließt das Bild.", color = Muted, fontSize = 15.sp)
                }
            }
        }
    }
}

@Composable
private fun Step(n: Int, text: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
        Box(
            Modifier.size(28.dp).clip(RoundedCornerShape(50)).background(Accent1),
            contentAlignment = Alignment.Center
        ) {
            Text(n.toString(), color = OnAccent, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Text(text, color = Color.White, fontSize = 17.sp, lineHeight = 24.sp, modifier = Modifier.padding(top = 2.dp))
    }
}

/** Explanation under the backup fields (Add playlist and Settings > Playlists). */
internal const val BACKUP_HINT = "Fällt der Server aus, wechselt die App von selbst zu einem Backup-Server. Anbieter nennen sie oft als weitere Server- oder DNS-Adressen; Benutzername und Passwort bleiben gleich."
internal const val BACKUP_INVALID = "Backup-Server ungültig: Adresse wie http://server.tld:8080 eingeben."

/** Empty fields are allowed; filled ones must be a valid server address. */
internal fun backupsValid(b: List<String>): Boolean = b.all { it.isBlank() || HostFailoverLogic.normalize(it) != null }

/** Editable list of backup servers, with at least one (empty) field. */
internal fun backupList(saved: List<String>): SnapshotStateList<String> =
    mutableStateListOf<String>().apply { addAll(saved); if (isEmpty()) add("") }

/** One field per backup server; the "+" button adds more, empty fields are ignored when saving. */
@Composable
internal fun BackupFields(list: SnapshotStateList<String>) {
    for (i in list.indices) {
        Field(list[i], { list[i] = it }, "Backup-Server ${i + 1} (optional)")
        HostHealthLine(list[i])
    }
}

/** "Reachable" or "Not reachable since …" under a server address; nothing while the app has never used it. */
@Composable
internal fun HostHealthLine(addr: String) {
    HostFailover.healthVersion   // recompose when the state changes
    val h = HostFailoverLogic.normalize(addr)?.let { HostFailover.health(it) } ?: return
    // Symbols are drawn (AppIcons), the dictionary texts contain none (I18nCoreTest.noEmojisInDictionaries)
    val color = if (h.ok) Accent2 else DS.Danger
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        AppIcon(if (h.ok) AIcon.Check else AIcon.Close, color, size = 16.dp)
        if (h.ok) Text("Erreichbar", color = color, fontSize = 14.sp)
        else {
            val t = java.text.DateFormat.getDateTimeInstance(java.text.DateFormat.SHORT, java.text.DateFormat.SHORT, Lang.locale()).format(java.util.Date(h.at))
            Text("Nicht erreichbar seit $t", color = color, fontSize = 14.sp)
        }
    }
}
