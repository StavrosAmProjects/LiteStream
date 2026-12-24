package litestream.desktop

import android.app.ActivityManager
import android.app.AlarmManager
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.ClipboardManager
import android.content.ComponentName
import android.content.ContentResolver
import android.content.Context
import android.content.FileSharedPreferences
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.content.res.AssetManager
import android.content.res.Resources
import android.media.AudioManager
import android.net.ConnectivityManager
import android.view.WindowManager
import com.ipvio.stream.BuildConfig
import java.io.File
import java.util.concurrent.ConcurrentHashMap

/** The desktop app's one Context: data in ~/Library/Application Support/LiteStream, caches in ~/Library/Caches/LiteStream. */
class DesktopContext(
    private val dataDir: File = defaultDataDir(),
    private val cache: File = defaultCacheDir(),
) : Context() {
    private val prefs = ConcurrentHashMap<String, SharedPreferences>()
    private val services = ConcurrentHashMap<Class<*>, Service>()
    private val notifications = NotificationManager()
    private val connectivity = ConnectivityManager()
    private val clipboard = ClipboardManager()
    private val activityMgr = ActivityManager()
    private val windowMgr = WindowManager()
    private val audio = AudioManager()
    private val alarms = AlarmManager(this) { c, pi -> dispatch(c, pi) }

    /** Called when something asks to open the app window (a notification click, a reminder). Set by the UI. */
    @Volatile var onOpenApp: ((Intent) -> Unit)? = null

    init { filesDir.mkdirs(); cacheDir.mkdirs() }

    override val filesDir: File get() = File(dataDir, "files")
    override val cacheDir: File get() = cache
    override val packageName: String get() = PACKAGE
    override val contentResolver: ContentResolver = ContentResolver()
    override val assets: AssetManager = AssetManager()
    override val resources: Resources by lazy { Resources() }

    override val packageManager: PackageManager = object : PackageManager() {
        override fun getPackageInfo(packageName: String, flags: Int): PackageInfo {
            if (packageName != PACKAGE) throw NameNotFoundException(packageName)
            return PackageInfo().also {
                it.packageName = PACKAGE; it.versionName = BuildConfig.VERSION_NAME
                it.versionCode = BuildConfig.VERSION_CODE; it.longVersionCode = BuildConfig.VERSION_CODE.toLong()
                val t = filesDir.lastModified().takeIf { it > 0 } ?: System.currentTimeMillis()
                it.firstInstallTime = t; it.lastUpdateTime = t
            }
        }
        override fun getLaunchIntentForPackage(packageName: String): Intent? =
            runCatching { Intent(this@DesktopContext, Class.forName("com.ipvio.stream.MainActivity")) }.getOrNull()
        // A desktop is neither a TV nor a touch device: the app picks its desktop layout.
        override fun hasSystemFeature(name: String): Boolean = false
    }

    override fun getSharedPreferences(name: String, mode: Int): SharedPreferences =
        prefs.getOrPut(name) { FileSharedPreferences(File(File(dataDir, "shared_prefs"), "$name.txt")) }

    override fun getSystemService(name: String): Any? = when (name) {
        NOTIFICATION_SERVICE -> notifications
        CONNECTIVITY_SERVICE -> connectivity
        CLIPBOARD_SERVICE -> clipboard
        ACTIVITY_SERVICE -> activityMgr
        WINDOW_SERVICE -> windowMgr
        AUDIO_SERVICE -> audio
        ALARM_SERVICE -> alarms
        else -> null
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T> getSystemService(cls: Class<T>): T? = when (cls.name) {
        NotificationManager::class.java.name -> notifications
        ConnectivityManager::class.java.name -> connectivity
        ClipboardManager::class.java.name -> clipboard
        ActivityManager::class.java.name -> activityMgr
        WindowManager::class.java.name -> windowMgr
        AudioManager::class.java.name -> audio
        AlarmManager::class.java.name -> alarms
        else -> null
    } as T?

    override fun getExternalFilesDir(type: String?): File? =
        File(dataDir, "external" + (type?.let { "/$it" } ?: "")).also { it.mkdirs() }

    override fun startActivity(i: Intent) {
        val target = i.componentClass
        if (target != null) {
            if (target.simpleName == "MainActivity") {
                // "Restart" (clear task) starts a fresh process; anything else just brings the window forward.
                if (i.flags and Intent.FLAG_ACTIVITY_CLEAR_TASK != 0) DesktopApp.relaunch() else onOpenApp?.invoke(i)
            } else if (android.app.Activity::class.java.isAssignableFrom(target)) {
                (target.getDeclaredConstructor().newInstance() as android.app.Activity).also { a -> a.attach(this); a.intent = i; a.onCreate(null) }
            } else onOpenApp?.invoke(i)
            return
        }
        val uri = i.data ?: return
        runCatching {
            if (java.awt.Desktop.isDesktopSupported()) {
                val d = java.awt.Desktop.getDesktop()
                when (uri.scheme) {
                    "http", "https" -> d.browse(java.net.URI(uri.toString()))
                    "file" -> d.open(File(java.net.URI(uri.toString())))
                    else -> {}
                }
            }
        }
    }

    override fun startService(i: Intent): ComponentName? {
        val cls = i.componentClass ?: return null
        val svc = services.getOrPut(cls) {
            (cls.getDeclaredConstructor().newInstance() as Service).also { s ->
                s.attach(this); s.stopHook = { stopped -> services.remove(stopped.javaClass); stopped.onDestroy() }; s.onCreate()
            }
        }
        svc.onStartCommand(i, 0, 1)
        return ComponentName(PACKAGE, cls.name)
    }

    override fun stopService(i: Intent): Boolean {
        val cls = i.componentClass ?: return false
        val s = services.remove(cls) ?: return false
        s.onDestroy(); return true
    }

    override fun sendBroadcast(i: Intent) {
        val cls = i.componentClass ?: return
        if (BroadcastReceiver::class.java.isAssignableFrom(cls))
            (cls.getDeclaredConstructor().newInstance() as BroadcastReceiver).onReceive(this, i)
    }

    private fun dispatch(c: Context, pi: PendingIntent) {
        when (pi.kind) {
            PendingIntent.KIND_BROADCAST -> sendBroadcast(pi.intent)
            PendingIntent.KIND_SERVICE -> startService(pi.intent)
            else -> startActivity(pi.intent)
        }
    }

    companion object {
        const val PACKAGE = "com.litestream.tv"
        fun defaultDataDir(): File {
            val home = System.getProperty("user.home")
            val os = System.getProperty("os.name").orEmpty().lowercase()
            return when {
                os.contains("mac") -> File(home, "Library/Application Support/LiteStream")
                os.contains("win") -> File(System.getenv("APPDATA") ?: home, "LiteStream")
                else -> File(home, ".local/share/litestream")
            }
        }
        fun defaultCacheDir(): File {
            val home = System.getProperty("user.home")
            val os = System.getProperty("os.name").orEmpty().lowercase()
            return if (os.contains("mac")) File(home, "Library/Caches/LiteStream") else File(home, ".cache/litestream")
        }
    }
}

/** Process-wide handle used by code that has no Context (replaces Application.getApplicationContext). */
object DesktopApp {
    @Volatile private var ctx: DesktopContext? = null
    val context: DesktopContext get() = ctx ?: synchronized(this) { ctx ?: DesktopContext().also { ctx = it } }

    /** What LocalContext.current returns: the Activity-like wrapper (so findActivity() works), else the plain context. */
    @Volatile var uiContext: Context? = null
    val ui: Context get() = uiContext ?: context

    /** Starts a fresh copy of the app and ends this process (used by "restart to apply"). */
    fun relaunch() {
        try {
            val info = ProcessHandle.current().info()
            val cmd = info.command().orElse(null)
            if (cmd != null) ProcessBuilder(listOf(cmd) + info.arguments().orElse(emptyArray()).toList()).inheritIO().start()
        } catch (e: Exception) { System.err.println("relaunch failed: $e") }
        Runtime.getRuntime().halt(0)
    }
}
