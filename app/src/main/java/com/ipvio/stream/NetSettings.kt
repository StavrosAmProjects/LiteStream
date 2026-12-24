package com.ipvio.stream

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Optional resolver for the app's OkHttp requests. Media3 streams use Android's resolver directly. */
@Composable
internal fun DnsSection(ctx: Context) {
    val scope = rememberCoroutineScope()
    val presets = listOf("System default", "Cloudflare", "Google", "Quad9", "Custom")
    val values = listOf("", "1.1.1.1 1.0.0.1", "8.8.8.8 8.8.4.4", "9.9.9.9 149.112.112.112")
    val current = AppDns.text()
    val preset = values.indexOf(current).let { if (it >= 0) it else 4 }
    var custom by remember { mutableStateOf(preset == 4) }
    var text by remember { mutableStateOf(current) }
    var result by remember { mutableStateOf<String?>(null) }

    SectionTitle("DNS server")
    Hint("Choose a resolver for app requests. If it does not answer, LiteStream uses the device DNS. This does not change DNS used by the video player or VPN.")
    SelectRow("DNS server", if (custom) presets[4] else presets[preset], presets, if (custom) 4 else preset, active = AppDns.servers.isNotEmpty()) {
        if (it == 4) { custom = true; text = AppDns.text() }
        else { custom = false; AppDns.set(ctx, values[it]); result = null }
    }
    if (custom) {
        Field(text, { text = it }, "IP address or https://…/dns-query (up to 3)")
        if (text.isNotBlank() && DnsLogic.parseServers(text).isEmpty()) Hint("Enter an IP address or HTTPS DNS endpoint.")
        PillButton("Save DNS", light = true) {
            if (text.isBlank() || DnsLogic.parseServers(text).isNotEmpty()) { AppDns.set(ctx, text); result = null }
        }
    }
    if (AppDns.servers.isNotEmpty()) {
        PillButton("Test DNS") {
            val server = AppDns.servers.first()
            scope.launch {
                val answer = withContext(Dispatchers.IO) { AppDns.test(server, "example.com") }
                result = if (answer.isNullOrEmpty()) "No response from $server" else "Connected: ${answer.first().hostAddress}"
            }
        }
        StatusLine(result)
    }
}
