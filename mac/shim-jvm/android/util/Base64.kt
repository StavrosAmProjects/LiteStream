package android.util

object Base64 {
    const val DEFAULT = 0
    const val NO_PADDING = 1
    const val NO_WRAP = 2
    const val CRLF = 4
    const val URL_SAFE = 8

    @JvmStatic fun encodeToString(input: ByteArray, flags: Int): String {
        var enc = if (flags and URL_SAFE != 0) java.util.Base64.getUrlEncoder() else java.util.Base64.getEncoder()
        if (flags and NO_PADDING != 0) enc = enc.withoutPadding()
        val s = enc.encodeToString(input)
        if (flags and NO_WRAP != 0 || s.length <= 76) return if (flags and NO_WRAP == 0 && s.isNotEmpty()) s + "\n" else s
        val nl = if (flags and CRLF != 0) "\r\n" else "\n"
        return s.chunked(76).joinToString(nl) + nl
    }

    @JvmStatic fun decode(input: String, flags: Int): ByteArray {
        val clean = input.filter { !it.isWhitespace() }
        val dec = if (flags and URL_SAFE != 0) java.util.Base64.getUrlDecoder() else java.util.Base64.getDecoder()
        return dec.decode(clean)
    }

    @JvmStatic fun decode(input: ByteArray, flags: Int): ByteArray = decode(String(input, Charsets.ISO_8859_1), flags)
}
