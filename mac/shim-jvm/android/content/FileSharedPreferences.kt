package android.content

import java.io.File
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.concurrent.CopyOnWriteArrayList

/**
 * SharedPreferences stored in one text file per name. One line per entry: type TAB key TAB value, all URL-encoded.
 * Writes are atomic (temp file + move), so a crash never leaves a half-written file.
 */
class FileSharedPreferences(private val file: File) : SharedPreferences {
    private val lock = Any()
    private val map = LinkedHashMap<String, Any>()
    private val listeners = CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener>()

    init { load() }

    private fun enc(s: String) = URLEncoder.encode(s, "UTF-8")
    private fun dec(s: String) = URLDecoder.decode(s, "UTF-8")

    private fun load() {
        if (!file.exists()) return
        try {
            file.readLines(Charsets.UTF_8).forEach { line ->
                val p = line.split('\t')
                if (p.size < 3) return@forEach
                val k = dec(p[1]); val v = p[2]
                when (p[0]) {
                    "s" -> map[k] = dec(v)
                    "i" -> map[k] = v.toInt()
                    "l" -> map[k] = v.toLong()
                    "f" -> map[k] = v.toFloat()
                    "b" -> map[k] = (v == "1")
                    "S" -> map[k] = if (v.isEmpty()) emptySet<String>() else v.split(',').map { dec(it) }.toSet()
                }
            }
        } catch (e: Exception) {
            // Unreadable file: start empty rather than crash; the next write replaces it.
            map.clear()
        }
    }

    private fun persist() {
        file.parentFile?.mkdirs()
        val sb = StringBuilder()
        for ((k, v) in map) {
            when (v) {
                is String -> sb.append("s\t").append(enc(k)).append('\t').append(enc(v))
                is Int -> sb.append("i\t").append(enc(k)).append('\t').append(v)
                is Long -> sb.append("l\t").append(enc(k)).append('\t').append(v)
                is Float -> sb.append("f\t").append(enc(k)).append('\t').append(v)
                is Boolean -> sb.append("b\t").append(enc(k)).append('\t').append(if (v) "1" else "0")
                is Set<*> -> sb.append("S\t").append(enc(k)).append('\t').append(v.joinToString(",") { enc(it.toString()) })
                else -> continue
            }
            sb.append('\n')
        }
        val tmp = File(file.parentFile, file.name + ".tmp")
        tmp.writeText(sb.toString(), Charsets.UTF_8)
        Files.move(tmp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING)
    }

    override val all: Map<String, Any?> get() = synchronized(lock) { HashMap(map) }
    override fun getString(key: String, defValue: String?) = synchronized(lock) { map[key] as? String ?: defValue }
    @Suppress("UNCHECKED_CAST")
    override fun getStringSet(key: String, defValues: Set<String>?) = synchronized(lock) { (map[key] as? Set<String>) ?: defValues }
    override fun getInt(key: String, defValue: Int) = synchronized(lock) { map[key] as? Int ?: defValue }
    override fun getLong(key: String, defValue: Long) = synchronized(lock) { (map[key] as? Long) ?: (map[key] as? Int)?.toLong() ?: defValue }
    override fun getFloat(key: String, defValue: Float) = synchronized(lock) { map[key] as? Float ?: defValue }
    override fun getBoolean(key: String, defValue: Boolean) = synchronized(lock) { map[key] as? Boolean ?: defValue }
    override fun contains(key: String) = synchronized(lock) { map.containsKey(key) }
    override fun edit(): SharedPreferences.Editor = Ed()
    override fun registerOnSharedPreferenceChangeListener(listener: SharedPreferences.OnSharedPreferenceChangeListener) { listeners.add(listener) }
    override fun unregisterOnSharedPreferenceChangeListener(listener: SharedPreferences.OnSharedPreferenceChangeListener) { listeners.remove(listener) }

    private inner class Ed : SharedPreferences.Editor {
        private val changes = LinkedHashMap<String, Any?>()
        private var clearAll = false
        override fun putString(key: String, value: String?) = apply { changes[key] = value }
        override fun putStringSet(key: String, values: Set<String>?) = apply { changes[key] = values?.toSet() }
        override fun putInt(key: String, value: Int) = apply { changes[key] = value }
        override fun putLong(key: String, value: Long) = apply { changes[key] = value }
        override fun putFloat(key: String, value: Float) = apply { changes[key] = value }
        override fun putBoolean(key: String, value: Boolean) = apply { changes[key] = value }
        override fun remove(key: String) = apply { changes[key] = null }
        override fun clear() = apply { clearAll = true }

        override fun commit(): Boolean {
            val touched = ArrayList<String>()
            synchronized(lock) {
                if (clearAll) { touched.addAll(map.keys); map.clear() }
                for ((k, v) in changes) {
                    if (v == null) map.remove(k) else map[k] = v
                    touched.add(k)
                }
                try { persist() } catch (e: Exception) { return false }
            }
            touched.distinct().forEach { k -> listeners.forEach { it.onSharedPreferenceChanged(this@FileSharedPreferences, k) } }
            return true
        }

        override fun apply() { commit() }
    }
}
