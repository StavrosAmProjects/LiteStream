package com.ipvio.stream

import org.junit.Assert.*
import org.junit.Test

class MacWireGuardTest {
    private val key = java.util.Base64.getEncoder().encodeToString(ByteArray(32) { 42 })
    private val profile = """
        [Interface]
        PrivateKey = $key
        Address = 10.0.0.2/32, fd00::2/128
        DNS = 1.1.1.1
        [Peer]
        PublicKey = $key
        AllowedIPs = 0.0.0.0/0, ::/0
        Endpoint = vpn.example.net:51820
        PersistentKeepalive = 25
    """.trimIndent()

    @Test fun normalizesWithoutComments() {
        val result = MacWireGuard.normalize("# comment\n$profile\n# ignored")
        assertFalse(result.contains("#"))
        assertEquals(result, MacWireGuard.normalize(result))
    }
    @Test fun acceptsIpv6Endpoint() {
        assertTrue(MacWireGuard.normalize(profile.replace("vpn.example.net", "[2001:db8::1]")).contains("[2001:db8::1]"))
    }
    @Test fun rejectsHooksAndUnknownFields() {
        for (hook in listOf("PreUp", "PostUp", "PreDown", "PostDown", "SaveConfig", "Table", "Unknown"))
            assertTrue(runCatching { MacWireGuard.normalize(profile.replace("[Peer]", "$hook = anything\n[Peer]")) }.isFailure)
    }
    @Test fun rejectsMalformedAndDuplicateFields() {
        for (bad in listOf(profile.replace("DNS = 1.1.1.1", "DNS = 1.1.1.1; touch /tmp/no"),
            profile.replace("51820", "99999"), profile.replace("10.0.0.2/32", "10.0.0.2/99"),
            profile.replace("PublicKey = $key", "PublicKey = invalid"), profile.replace("[Peer]", "Address = 10.0.0.3/32\n[Peer]"),
            profile.replace("AllowedIPs = 0.0.0.0/0, ::/0", ""), profile + "\n" + " ".repeat(17000)))
            assertTrue(runCatching { MacWireGuard.normalize(bad) }.isFailure)
    }
    @Test fun allowsMultiplePeers() {
        assertTrue(MacWireGuard.normalize(profile + "\n" + profile.substringAfter("[Peer]").let { "[Peer]$it" })
            .split("[Peer]").size == 3)
    }
    @Test fun adminCommandsAreValidShellWithoutCredentials() {
        for (up in listOf(true, false)) {
            val cmd = MacWireGuard.command(up, "/opt/homebrew/bin", "/tmp/it's safe", "a".repeat(64))
            assertFalse(cmd.contains(key))
            assertTrue(cmd.contains("wg-quick"))
            if (up) { assertTrue(cmd.contains("shasum -a 256")); assertTrue(cmd.contains(MacWireGuard.quote("/tmp/it's safe"))) }
            val proc = ProcessBuilder("/bin/sh", "-n").start()
            proc.outputStream.bufferedWriter().use { it.write(cmd) }
            assertEquals(0, proc.waitFor())
        }
    }
}
