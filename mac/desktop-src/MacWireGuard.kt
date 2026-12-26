package com.ipvio.stream

import java.io.File
import java.net.InetAddress
import java.nio.file.Files
import java.nio.file.attribute.PosixFilePermissions
import java.security.MessageDigest
import java.util.Base64

/** Only declarative WireGuard fields may cross the administrator boundary. */
internal object MacWireGuard {
    private val interfaceKeys = listOf("PrivateKey", "Address", "DNS", "ListenPort", "MTU")
    private val peerKeys = listOf("PublicKey", "PresharedKey", "AllowedIPs", "Endpoint", "PersistentKeepalive")
    private fun key(s: String) = runCatching { Base64.getDecoder().decode(s).size == 32 }.getOrDefault(false)
    private fun number(s: String, range: IntRange) = s.matches(Regex("[0-9]+")) && s.toIntOrNull()?.let { it in range } == true
    private fun ip(s: String): Boolean = if (':' in s) {
        s.matches(Regex("[0-9a-fA-F:]+")) && runCatching { InetAddress.getByName(s); true }.getOrDefault(false)
    } else {
        val parts = s.split('.')
        parts.size == 4 && parts.all { number(it, 0..255) && (it == "0" || !it.startsWith("0")) }
    }
    private fun cidr(s: String): Boolean {
        val p = s.split('/')
        return p.size == 2 && ip(p[0]) && number(p[1], 0..(if (':' in p[0]) 128 else 32))
    }
    private fun list(s: String, validate: (String) -> Boolean) = s.split(',').all { validate(it.trim()) }
    private fun endpoint(s: String): Boolean {
        val host = s.substringBeforeLast(':', "")
        val port = s.substringAfterLast(':')
        return number(port, 1..65535) && if (host.startsWith("[") && host.endsWith("]"))
            ip(host.substring(1, host.length - 1)) && ':' in host
        else host.matches(Regex("[A-Za-z0-9][A-Za-z0-9.-]{0,252}"))
    }

    /** Throws a generic error, never including imported text or credentials. */
    fun normalize(text: String): String {
        require(VpnLogic.check(text) == null) { "Invalid or oversized WireGuard configuration." }
        val sections = mutableListOf<Pair<String, LinkedHashMap<String, String>>>()
        for (raw in text.lines()) {
            val line = raw.substringBefore('#').trim()
            if (line.isEmpty()) continue
            if (line.equals("[Interface]", true) || line.equals("[Peer]", true)) {
                val name = if (line.equals("[Interface]", true)) "Interface" else "Peer"
                require(if (name == "Interface") sections.isEmpty() else sections.isNotEmpty()) { "Invalid section order." }
                sections.add(name to linkedMapOf())
                continue
            }
            val (section, values) = sections.lastOrNull() ?: error("Missing section.")
            val field = line.substringBefore('=').trim()
            val value = line.substringAfter('=', "").trim()
            val canonical = (if (section == "Interface") interfaceKeys else peerKeys)
                .firstOrNull { it.equals(field, true) }
                ?: error("Unsupported field. Scripts and custom routing commands are not permitted.")
            require(canonical !in values) { "Duplicate configuration field." }
            require(when (canonical) {
                "PrivateKey", "PublicKey", "PresharedKey" -> key(value)
                "Address", "AllowedIPs" -> list(value, ::cidr)
                "DNS" -> list(value, ::ip)
                "Endpoint" -> endpoint(value)
                "ListenPort", "PersistentKeepalive" -> number(value, 0..65535)
                "MTU" -> number(value, 576..65535)
                else -> false
            }) { "Invalid WireGuard field value." }
            values[canonical] = value
        }
        require(sections.size >= 2 && sections.first().second.keys.containsAll(listOf("PrivateKey", "Address"))) { "Missing interface fields." }
        require(sections.drop(1).all { it.second.keys.containsAll(listOf("PublicKey", "AllowedIPs", "Endpoint")) }) { "Missing peer fields." }
        return sections.joinToString("\n\n", postfix = "\n") { (name, values) ->
            "[$name]\n" + values.entries.joinToString("\n") { (k, v) -> "$k = $v" }
        }
    }

    private const val dir = "/var/run/litestream-vpn"
    private const val nameFile = "/var/run/wireguard/litestream.name"
    private fun bin() = listOf("/opt/homebrew/bin", "/usr/local/bin").firstOrNull { p ->
        listOf("bash", "wg", "wg-quick", "wireguard-go").all { File("$p/$it").canExecute() }
    }
    fun available() = bin() != null
    fun quote(s: String) = "'" + s.replace("'", "'\\''") + "'"
    private fun sha(bytes: ByteArray) = MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }

    // Only fixed commands, a quoted pathname and the expected digest are passed to osascript.
    // The root-owned copy is verified before it is consumed by wg-quick.
    fun command(up: Boolean, prefix: String, staged: String = "", digest: String = ""): String {
        require(prefix in listOf("/opt/homebrew/bin", "/usr/local/bin"))
        require(!up || digest.matches(Regex("[a-f0-9]{64}")))
        val common = """
            set -eu
            umask 077
            export PATH=/usr/bin:/bin:/usr/sbin:/sbin:$prefix
            D='$dir'
            N='$nameFile'
            C="${'$'}D/litestream.conf"
            M="${'$'}D/interface"
            [ ! -L "${'$'}D" ]
            if [ ! -d "${'$'}D" ]; then /bin/mkdir -m 755 "${'$'}D"; fi
            [ "${'$'}(/usr/bin/stat -f '%u:%Lp' "${'$'}D")" = 0:755 ]
            /bin/mkdir "${'$'}D/lock"
            trap '/bin/rmdir "${'$'}D/lock"' EXIT
        """.trimIndent()
        val action = if (up) """
            [ ! -e "${'$'}C" ]
            [ ! -e "${'$'}N" ]
            /bin/rm -f "${'$'}M"
            T="${'$'}D/import"
            trap '/bin/rm -f "${'$'}T"; /bin/rmdir "${'$'}D/lock"' EXIT
            /bin/cat ${quote(staged)} > "${'$'}T"
            [ "${'$'}(/usr/bin/shasum -a 256 "${'$'}T" | /usr/bin/cut -d ' ' -f 1)" = '$digest' ]
            /bin/mv "${'$'}T" "${'$'}C"
            if ! $prefix/bash $prefix/wg-quick up "${'$'}C"; then
                if [ ! -e "${'$'}N" ]; then /bin/rm -f "${'$'}C"; fi
                exit 1
            fi
            I=${'$'}(/bin/cat "${'$'}N")
            printf '%s\n' "${'$'}I" | /usr/bin/grep -Eq '^utun[0-9]+$'
            $prefix/wg show "${'$'}I" >/dev/null
            /sbin/ifconfig "${'$'}I" >/dev/null
            printf '%s\n' "${'$'}I" > "${'$'}M"
            /bin/chmod 644 "${'$'}M"
        """.trimIndent() else """
            if [ -e "${'$'}N" ]; then
                [ -f "${'$'}C" ]
                $prefix/bash $prefix/wg-quick down "${'$'}C"
            fi
            [ ! -e "${'$'}N" ]
            /bin/rm -f "${'$'}C" "${'$'}M"
        """.trimIndent()
        return common + "\n" + action
    }

    enum class Status { OFF, ACTIVE, CLEANUP }
    fun status(): Status {
        if (!File("$dir/litestream.conf").exists()) return Status.OFF
        val iface = runCatching { File("$dir/interface").readText().trim() }.getOrNull()
        if (iface == null || !iface.matches(Regex("utun[0-9]+"))) return Status.CLEANUP
        val name = File(nameFile)
        if (name.parentFile.canExecute() && (!name.exists() || (name.canRead() && runCatching { name.readText().trim() }.getOrNull() != iface))) return Status.CLEANUP
        return if (run(listOf("/sbin/ifconfig", iface))) Status.ACTIVE else Status.CLEANUP
    }

    private fun run(args: List<String>): Boolean = runCatching {
        ProcessBuilder(args).redirectOutput(ProcessBuilder.Redirect.DISCARD)
            .redirectError(ProcessBuilder.Redirect.DISCARD).start().waitFor() == 0
    }.getOrDefault(false)

    fun change(up: Boolean, config: String? = null): Boolean {
        val prefix = bin() ?: return false
        if (!up) return authorize(command(false, prefix))
        val bytes = normalize(config.orEmpty()).toByteArray(Charsets.UTF_8)
        val ownerDir = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------"))
        val ownerFile = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"))
        val temp = Files.createTempDirectory("litestream-vpn-", ownerDir)
        val file = temp.resolve("profile")
        return try {
            Files.createFile(file, ownerFile)
            Files.write(file, bytes)
            authorize(command(true, prefix, file.toString(), sha(bytes)))
        } finally {
            bytes.fill(0)
            Files.deleteIfExists(file)
            Files.deleteIfExists(temp)
        }
    }

    private fun authorize(command: String) = run(listOf(
        "/usr/bin/osascript", "-e",
        "on run argv\n do shell script (item 1 of argv) with administrator privileges\nend run",
        command
    ))
}
