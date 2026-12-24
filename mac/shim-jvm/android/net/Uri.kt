package android.net

import java.io.File
import java.net.URI
import java.net.URLDecoder

/** Minimal android.net.Uri: parse, fromFile, scheme/host/path/lastPathSegment/query parameters. */
class Uri private constructor(private val raw: String) {
    private val parsed: URI? = try { URI(raw) } catch (e: Exception) { null }

    val scheme: String? get() = parsed?.scheme ?: raw.substringBefore(":", "").ifEmpty { null }
    val host: String? get() = parsed?.host
    val authority: String? get() = parsed?.rawAuthority
    val port: Int get() = parsed?.port ?: -1
    val path: String? get() = parsed?.path ?: raw.substringBefore('?').substringBefore('#').substringAfter("://", raw).let { s -> s.indexOf('/').let { i -> if (i >= 0) s.substring(i) else null } }
    val encodedPath: String? get() = parsed?.rawPath
    val query: String? get() = parsed?.query
    val lastPathSegment: String? get() = path?.trimEnd('/')?.substringAfterLast('/')?.ifEmpty { null }

    fun getQueryParameter(key: String): String? {
        val q = parsed?.rawQuery ?: raw.substringAfter('?', "").substringBefore('#')
        if (q.isEmpty()) return null
        for (pair in q.split('&')) {
            val k = URLDecoder.decode(pair.substringBefore('='), "UTF-8")
            if (k == key) return URLDecoder.decode(pair.substringAfter('=', ""), "UTF-8")
        }
        return null
    }

    override fun toString(): String = raw
    override fun equals(other: Any?): Boolean = other is Uri && other.raw == raw
    override fun hashCode(): Int = raw.hashCode()

    companion object {
        @JvmField val EMPTY = Uri("")
        @JvmStatic fun parse(s: String?): Uri = Uri(s.orEmpty())
        @JvmStatic fun fromFile(f: File): Uri = Uri(f.toURI().toString().replaceFirst("file:/", "file:///").replace("file://///", "file:///"))
        @JvmStatic fun encode(s: String?): String = java.net.URLEncoder.encode(s.orEmpty(), "UTF-8").replace("+", "%20")
    }
}
