package com.ipvio.stream

/**
 * T-049e: checks of a WireGuard configuration file before it is stored (pure logic, no Android imports).
 * The library parses it again when connecting; this only keeps obviously wrong or huge files out and builds the text shown in the settings.
 * The private key is never shown or logged.
 */
object VpnLogic {
    const val MAX_BYTES = 16 * 1024

    /** null = looks like a WireGuard configuration, otherwise the reason shown in settings. */
    fun check(text: String?): String? {
        if (text.isNullOrBlank()) return "The file is empty."
        if (text.toByteArray(Charsets.UTF_8).size > MAX_BYTES) return "This file is too large for a WireGuard configuration."
        val lines = text.lines().map { it.trim() }
        if (lines.none { it.equals("[Interface]", ignoreCase = true) }) return "This is not a WireGuard configuration: [Interface] is missing."
        if (lines.none { it.equals("[Peer]", ignoreCase = true) }) return "This is not a WireGuard configuration: [Peer] is missing."
        if (value(lines, "PrivateKey") == null) return "The configuration has no PrivateKey."
        if (value(lines, "Endpoint") == null) return "The configuration has no Endpoint (server)."
        return null
    }

    private fun value(lines: List<String>, key: String): String? =
        lines.firstNotNullOfOrNull { l ->
            val i = l.indexOf('=')
            if (i > 0 && l.substring(0, i).trim().equals(key, ignoreCase = true)) l.substring(i + 1).trim().takeIf { it.isNotEmpty() } else null
        }

    /** The server of the first peer without the port, for the settings page (for example "se-sto.example.net"). */
    fun serverName(text: String): String? {
        val ep = value(text.lines().map { it.trim() }, "Endpoint") ?: return null
        val host = if (ep.startsWith("[")) ep.substringBefore(']').removePrefix("[") else ep.substringBeforeLast(':', ep)
        return host.takeIf { it.isNotBlank() }
    }
}
