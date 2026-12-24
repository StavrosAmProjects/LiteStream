package android.util

import java.io.Closeable
import java.io.IOException
import java.io.PushbackReader
import java.io.Reader

/** Desktop replacement for android.util.JsonReader (pull parser, same behaviour for the calls LiteStream uses). */
class JsonReader(input: Reader) : Closeable {
    private val rd = PushbackReader(input, 2)
    var isLenient: Boolean = false
    private val stack = ArrayList<Int>().apply { add(EMPTY_DOCUMENT) }
    private var peeked: JsonToken? = null
    private var peekedText: String? = null


    @Throws(IOException::class) fun beginArray() = expect(JsonToken.BEGIN_ARRAY)
    @Throws(IOException::class) fun endArray() = expect(JsonToken.END_ARRAY)
    @Throws(IOException::class) fun beginObject() = expect(JsonToken.BEGIN_OBJECT)
    @Throws(IOException::class) fun endObject() = expect(JsonToken.END_OBJECT)

    @Throws(IOException::class)
    fun hasNext(): Boolean {
        val t = peek()
        return t != JsonToken.END_OBJECT && t != JsonToken.END_ARRAY && t != JsonToken.END_DOCUMENT
    }

    @Throws(IOException::class)
    fun nextName(): String { expect(JsonToken.NAME); return peekedText!! }

    @Throws(IOException::class)
    fun nextString(): String {
        val t = peek()
        if (t != JsonToken.STRING && t != JsonToken.NUMBER) throw IOException("Expected a string but was $t")
        val s = peekedText!!; peeked = null; return s
    }

    @Throws(IOException::class)
    fun nextBoolean(): Boolean {
        val t = peek()
        if (t != JsonToken.BOOLEAN) throw IOException("Expected a boolean but was $t")
        val b = peekedText == "true"; peeked = null; return b
    }

    @Throws(IOException::class)
    fun nextNull() {
        val t = peek()
        if (t != JsonToken.NULL) throw IOException("Expected null but was $t")
        peeked = null
    }

    @Throws(IOException::class)
    fun nextDouble(): Double {
        val t = peek()
        if (t != JsonToken.STRING && t != JsonToken.NUMBER) throw IOException("Expected a double but was $t")
        val d = peekedText!!.toDoubleOrNull() ?: throw NumberFormatException(peekedText)
        peeked = null; return d
    }

    @Throws(IOException::class)
    fun nextLong(): Long {
        val t = peek()
        if (t != JsonToken.STRING && t != JsonToken.NUMBER) throw IOException("Expected a long but was $t")
        val s = peekedText!!
        val l = s.toLongOrNull() ?: s.toDoubleOrNull()?.let { d -> if (d == Math.floor(d) && !d.isInfinite()) d.toLong() else null }
            ?: throw NumberFormatException(s)
        peeked = null; return l
    }

    @Throws(IOException::class)
    fun nextInt(): Int {
        val l = nextLong()
        if (l > Int.MAX_VALUE || l < Int.MIN_VALUE) throw NumberFormatException("Expected an int but was $l")
        return l.toInt()
    }

    @Throws(IOException::class)
    fun skipValue() {
        var count = 0
        do {
            when (peek()) {
                JsonToken.BEGIN_ARRAY, JsonToken.BEGIN_OBJECT -> count++
                JsonToken.END_ARRAY, JsonToken.END_OBJECT -> count--
                JsonToken.END_DOCUMENT -> throw IOException("Unexpected end of document")
                else -> {}
            }
            peeked = null
        } while (count != 0)
    }

    @Throws(IOException::class)
    override fun close() { peeked = null; rd.close() }

    @Throws(IOException::class)
    fun peek(): JsonToken {
        peeked?.let { return it }
        val scope = stack[stack.size - 1]
        when (scope) {
            EMPTY_DOCUMENT -> { stack[stack.size - 1] = NONEMPTY_DOCUMENT; readValue() }
            NONEMPTY_DOCUMENT -> {
                val c = nextNonWs()
                if (c == -1) set(JsonToken.END_DOCUMENT, null)
                else { rd.unread(c); if (!isLenient) throw IOException("Expected EOF"); readValue() }
            }
            EMPTY_ARRAY -> {
                stack[stack.size - 1] = NONEMPTY_ARRAY
                val c = nextNonWs()
                if (c == ']'.code) { pop(); set(JsonToken.END_ARRAY, null) } else { unread(c); readValue() }
            }
            NONEMPTY_ARRAY -> {
                when (val c = nextNonWs()) {
                    ']'.code -> { pop(); set(JsonToken.END_ARRAY, null) }
                    ','.code, ';'.code -> readValue()
                    else -> throw IOException("Unterminated array (char $c)")
                }
            }
            EMPTY_OBJECT -> {
                stack[stack.size - 1] = DANGLING_NAME
                val c = nextNonWs()
                if (c == '}'.code) { pop(); set(JsonToken.END_OBJECT, null) } else { unread(c); readName() }
            }
            NONEMPTY_OBJECT -> {
                when (val c = nextNonWs()) {
                    '}'.code -> { pop(); set(JsonToken.END_OBJECT, null) }
                    ','.code, ';'.code -> { stack[stack.size - 1] = DANGLING_NAME; readName() }
                    else -> throw IOException("Unterminated object (char $c)")
                }
            }
            DANGLING_NAME -> {
                stack[stack.size - 1] = NONEMPTY_OBJECT
                val c = nextNonWs()
                if (c == '='.code) { val n = rd.read(); if (n != '>'.code && n != -1) rd.unread(n) }
                else if (c != ':'.code) throw IOException("Expected ':' (char $c)")
                readValue()
            }
            else -> throw IllegalStateException("bad scope $scope")
        }
        return peeked!!
    }

    private fun expect(t: JsonToken) {
        val p = peek()
        if (p != t) throw IOException("Expected $t but was $p")
        peeked = null
    }

    private fun set(t: JsonToken, text: String?) { peeked = t; peekedText = text }
    private fun pop() { stack.removeAt(stack.size - 1) }
    private fun unread(c: Int) { if (c != -1) rd.unread(c) }

    private fun readName() {
        val c = nextNonWs()
        when (c) {
            '"'.code, '\''.code -> set(JsonToken.NAME, quoted(c))
            -1 -> throw IOException("Unexpected end of input")
            else -> { rd.unread(c); val s = literal(); if (s.isEmpty()) throw IOException("Expected name"); set(JsonToken.NAME, s) }
        }
    }

    private fun readValue() {
        val c = nextNonWs()
        when (c) {
            -1 -> throw IOException("End of input")
            '{'.code -> { stack.add(EMPTY_OBJECT); set(JsonToken.BEGIN_OBJECT, null) }
            '['.code -> { stack.add(EMPTY_ARRAY); set(JsonToken.BEGIN_ARRAY, null) }
            '"'.code, '\''.code -> set(JsonToken.STRING, quoted(c))
            else -> {
                rd.unread(c)
                val s = literal()
                if (s.isEmpty()) throw IOException("Expected value (char $c)")
                when {
                    s == "true" || s == "false" -> set(JsonToken.BOOLEAN, s)
                    s == "null" -> set(JsonToken.NULL, null)
                    isNumber(s) -> set(JsonToken.NUMBER, s)
                    isLenient -> set(JsonToken.STRING, s)
                    else -> throw IOException("Unexpected value: $s")
                }
            }
        }
    }

    private fun isNumber(s: String): Boolean = Regex("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+-]?[0-9]+)?").matches(s)

    private fun literal(): String {
        val sb = StringBuilder()
        while (true) {
            val c = rd.read()
            if (c == -1) break
            val ch = c.toChar()
            if (ch == ',' || ch == ':' || ch == ']' || ch == '}' || ch == '[' || ch == '{' || ch == ';' || ch == '=' ||
                ch == '"' || ch == '\'' || ch == '/' || ch == '#' || ch == '\\' || ch.isWhitespace()) { rd.unread(c); break }
            sb.append(ch)
        }
        return sb.toString()
    }

    private fun quoted(quote: Int): String {
        val sb = StringBuilder()
        while (true) {
            val c = rd.read()
            if (c == -1) throw IOException("Unterminated string")
            if (c == quote) return sb.toString()
            if (c == '\\'.code) {
                when (val e = rd.read()) {
                    -1 -> throw IOException("Unterminated escape")
                    'u'.code -> {
                        var v = 0
                        repeat(4) {
                            val h = rd.read()
                            val d = Character.digit(h, 16)
                            if (h == -1 || d < 0) throw IOException("Bad \\u escape")
                            v = v * 16 + d
                        }
                        sb.append(v.toChar())
                    }
                    't'.code -> sb.append('\t'); 'b'.code -> sb.append('\b'); 'n'.code -> sb.append('\n')
                    'r'.code -> sb.append('\r'); 'f'.code -> sb.append('\u000C')
                    else -> sb.append(e.toChar())
                }
            } else sb.append(c.toChar())
        }
    }

    /** Next char that is not whitespace or a comment; -1 at end of input. */
    private fun nextNonWs(): Int {
        while (true) {
            val c = rd.read()
            if (c == -1) return -1
            if (c == ' '.code || c == '\n'.code || c == '\r'.code || c == '\t'.code || c == 0xFEFF) continue
            if (c == '/'.code && isLenient) {
                val n = rd.read()
                if (n == '/'.code) { while (true) { val x = rd.read(); if (x == -1 || x == '\n'.code) break }; continue }
                if (n == '*'.code) {
                    var prev = 0
                    while (true) { val x = rd.read(); if (x == -1) throw IOException("Unterminated comment"); if (prev == '*'.code && x == '/'.code) break; prev = x }
                    continue
                }
                if (n != -1) rd.unread(n)
            }
            if (c == '#'.code && isLenient) { while (true) { val x = rd.read(); if (x == -1 || x == '\n'.code) break }; continue }
            return c
        }
    }

    private companion object {
        const val EMPTY_ARRAY = 1; const val NONEMPTY_ARRAY = 2; const val EMPTY_OBJECT = 3
        const val DANGLING_NAME = 4; const val NONEMPTY_OBJECT = 5; const val EMPTY_DOCUMENT = 6; const val NONEMPTY_DOCUMENT = 7
    }
}
