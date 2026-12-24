package android.content

import android.app.NotificationManager
import android.content.pm.PackageManager
import android.content.res.AssetManager
import android.content.res.Resources
import android.net.Uri
import java.io.File
import java.io.InputStream
import java.io.OutputStream

abstract class Context {
    abstract val filesDir: File
    abstract val cacheDir: File
    abstract val packageName: String
    abstract val packageManager: PackageManager
    abstract val contentResolver: ContentResolver
    abstract val assets: AssetManager
    abstract val resources: Resources
    open val applicationContext: Context get() = this

    abstract fun getSharedPreferences(name: String, mode: Int): SharedPreferences
    abstract fun getSystemService(name: String): Any?
    abstract fun <T> getSystemService(cls: Class<T>): T?
    abstract fun startActivity(i: Intent)
    abstract fun startService(i: Intent): ComponentName?
    open fun startForegroundService(i: Intent): ComponentName? = startService(i)
    abstract fun stopService(i: Intent): Boolean
    abstract fun sendBroadcast(i: Intent)
    abstract fun getExternalFilesDir(type: String?): File?

    open fun getExternalFilesDirs(type: String?): Array<File?> = arrayOf(getExternalFilesDir(type))
    open fun checkSelfPermission(permission: String): Int = PackageManager.PERMISSION_GRANTED
    open fun getString(id: Int): String = ""

    companion object {
        const val MODE_PRIVATE = 0
        const val ACTIVITY_SERVICE = "activity"
        const val WINDOW_SERVICE = "window"
        const val NOTIFICATION_SERVICE = "notification"
        const val CONNECTIVITY_SERVICE = "connectivity"
        const val CLIPBOARD_SERVICE = "clipboard"
        const val AUDIO_SERVICE = "audio"
        const val ALARM_SERVICE = "alarm"
    }
}

open class ContextWrapper(base: Context?) : Context() {
    private var base: Context? = base
    protected fun attachBaseContext(b: Context) { base = b }
    val baseContext: Context get() = base ?: throw IllegalStateException("base context not attached")

    override val filesDir: File get() = baseContext.filesDir
    override val cacheDir: File get() = baseContext.cacheDir
    override val packageName: String get() = baseContext.packageName
    override val packageManager: PackageManager get() = baseContext.packageManager
    override val contentResolver: ContentResolver get() = baseContext.contentResolver
    override val assets: AssetManager get() = baseContext.assets
    override val resources: Resources get() = baseContext.resources
    override val applicationContext: Context get() = baseContext.applicationContext

    override fun getSharedPreferences(name: String, mode: Int) = baseContext.getSharedPreferences(name, mode)
    override fun getSystemService(name: String): Any? = baseContext.getSystemService(name)
    override fun <T> getSystemService(cls: Class<T>): T? = baseContext.getSystemService(cls)
    override fun startActivity(i: Intent) = baseContext.startActivity(i)
    override fun startService(i: Intent) = baseContext.startService(i)
    override fun stopService(i: Intent) = baseContext.stopService(i)
    override fun sendBroadcast(i: Intent) = baseContext.sendBroadcast(i)
    override fun getExternalFilesDir(type: String?) = baseContext.getExternalFilesDir(type)
}

/** content:// is an Android concept; on the desktop only file URIs (and plain paths) are readable. */
open class ContentResolver {
    open fun openInputStream(uri: Uri): InputStream? = fileOf(uri)?.let { java.io.FileInputStream(it) }
    open fun openOutputStream(uri: Uri): OutputStream? = fileOf(uri)?.let { java.io.FileOutputStream(it) }
    open fun openOutputStream(uri: Uri, mode: String): OutputStream? =
        fileOf(uri)?.let { java.io.FileOutputStream(it, mode.contains('a')) }

    private fun fileOf(uri: Uri): File? = when (uri.scheme) {
        "file" -> uri.path?.let { File(java.net.URLDecoder.decode(it, "UTF-8")) }
        null, "" -> uri.path?.let { File(it) }
        else -> null
    }
}
