package android.graphics

object Color {
    const val TRANSPARENT: Int = 0
    const val BLACK: Int = -16777216
    const val WHITE: Int = -1

    @JvmStatic fun parseColor(s: String): Int {
        if (s.length < 7 || s[0] != '#') throw IllegalArgumentException("Unknown color: $s")
        val v = s.substring(1).toLong(16)
        return when (s.length) { 7 -> (v or 0xFF000000L).toInt(); 9 -> v.toInt(); else -> throw IllegalArgumentException("Unknown color: $s") }
    }
}
