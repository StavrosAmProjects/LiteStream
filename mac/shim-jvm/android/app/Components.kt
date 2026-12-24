package android.app

import android.content.ComponentName
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.os.Bundle
import android.os.IBinder
import android.view.Window

open class Activity : ContextWrapper(null) {
    val window: Window = Window()
    open fun onCreate(savedInstanceState: Bundle?) {}
    open fun onNewIntent(intent: Intent) {}
    open fun finish() {}
    open fun finishAffinity() { Runtime.getRuntime().exit(0) }
    var requestedOrientation: Int = -1
    open fun recreate() {}
    fun runOnUiThread(r: Runnable) { javax.swing.SwingUtilities.invokeLater(r) }
    open fun requestPermissions(permissions: Array<String>, requestCode: Int) {}
    var intent: Intent = Intent()
    fun attach(c: Context) = attachBaseContext(c)
    companion object { const val RESULT_OK = -1; const val RESULT_CANCELED = 0 }
}

abstract class Service : ContextWrapper(null) {
    abstract fun onBind(intent: Intent?): IBinder?
    open fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int = START_NOT_STICKY
    open fun onTimeout(startId: Int, fgsType: Int) {}
    open fun onCreate() {}
    open fun onDestroy() {}

    @Suppress("UNUSED_PARAMETER") fun startForeground(id: Int, n: Notification) {}
    @Suppress("UNUSED_PARAMETER") fun startForeground(id: Int, n: Notification, type: Int) {}
    @Suppress("UNUSED_PARAMETER") fun stopForeground(remove: Int) {}
    @Suppress("UNUSED_PARAMETER") fun stopForeground(remove: Boolean) {}
    fun stopSelf() { stopHook?.invoke(this) }

    /** Set by the desktop context when it starts the service. */
    var stopHook: ((Service) -> Unit)? = null
    fun attach(c: Context) = attachBaseContext(c)

    companion object {
        const val START_NOT_STICKY = 2
        const val STOP_FOREGROUND_REMOVE = 1
    }
}

class ActivityManager {
    class MemoryInfo { @JvmField var totalMem: Long = 0; @JvmField var availMem: Long = 0; @JvmField var lowMemory: Boolean = false }
    val isLowRamDevice: Boolean get() = false
    val memoryClass: Int get() = (Runtime.getRuntime().maxMemory() / (1024 * 1024)).toInt()

    fun getMemoryInfo(mi: MemoryInfo) {
        val os = java.lang.management.ManagementFactory.getOperatingSystemMXBean()
        if (os is com.sun.management.OperatingSystemMXBean) { mi.totalMem = os.totalMemorySize; mi.availMem = os.freeMemorySize }
        else { mi.totalMem = Runtime.getRuntime().maxMemory(); mi.availMem = Runtime.getRuntime().freeMemory() }
    }
}

@Suppress("unused") private val unusedCn = ComponentName("", "")
