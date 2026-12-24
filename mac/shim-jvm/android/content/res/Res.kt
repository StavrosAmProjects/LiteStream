package android.content.res

import java.io.InputStream

class AssetManager {
    /** Files are looked up on the classpath under assets/. */
    fun open(name: String): InputStream =
        AssetManager::class.java.classLoader.getResourceAsStream("assets/$name") ?: throw java.io.FileNotFoundException(name)
    fun list(path: String): Array<String>? = null
}

class DisplayMetrics { @JvmField var density: Float = 1f; @JvmField var widthPixels: Int = 0; @JvmField var heightPixels: Int = 0 }

class LocaleList(private val l: java.util.Locale) { operator fun get(i: Int): java.util.Locale = l; val size: Int get() = 1; fun isEmpty() = false }

class Configuration {
    @JvmField var screenWidthDp: Int = 0
    @JvmField var screenHeightDp: Int = 0
    val locales: LocaleList get() = LocaleList(java.util.Locale.getDefault())
}

class Resources {
    val configuration: Configuration = Configuration()
    companion object { @JvmStatic fun getSystem(): Resources = SYSTEM; private val SYSTEM by lazy { Resources() } }
    val displayMetrics: DisplayMetrics = DisplayMetrics().also { m ->
        runCatching {
            val t = java.awt.Toolkit.getDefaultToolkit()
            m.density = (t.screenResolution / 160f).coerceAtLeast(1f)
            m.widthPixels = t.screenSize.width; m.heightPixels = t.screenSize.height
        }
    }
}
