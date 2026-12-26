package litestream.shim

import android.app.*
import android.content.*
import android.net.Uri
import android.util.*
import android.widget.Toast
import java.io.File
import java.io.StringReader
import litestream.desktop.DesktopContext
import org.junit.Test
import androidx.compose.ui.input.key.Key
import litestream.desktop.KeyCompat

// The pure-JVM Android replacements (shim-jvm): behaviour checks that ran in the build sandbox, kept as JUnit tests.
internal object JsonChecks {
    fun jsonMain() {
        val j = """ {"a":1,"b":[true,null,"x\u00e9\n",2.5e3],"c":{"d":"e"},"n":-12} """
        val r = JsonReader(StringReader(j)); val out = StringBuilder()
        r.beginObject()
        while (r.hasNext()) {
            val n = r.nextName(); out.append(n).append('=')
            when (n) {
                "a" -> out.append(r.nextInt())
                "b" -> { r.beginArray(); out.append(r.nextBoolean()); r.nextNull(); out.append(r.nextString()); out.append(r.nextDouble()); r.endArray() }
                "c" -> r.skipValue()
                "n" -> out.append(r.nextLong())
            }
            out.append(';')
        }
        r.endObject()
        check(r.peek() == JsonToken.END_DOCUMENT)
        println(out)
        val e = JsonReader(StringReader("[1,]")); e.beginArray(); e.nextInt()
        try { e.hasNext(); println("NOERR") } catch (x: java.io.IOException) { println("ERR ok: " + x.message) }
        val s = JsonReader(StringReader("""[{"x":[1,{"y":2}]},3]""")); s.beginArray(); s.skipValue(); println(s.nextInt()); s.endArray()
    }

}

internal object PrefsChecks {
    fun prefsMain() {
        val f = File("/tmp/ls-test/prefs/test.txt"); f.parentFile.deleteRecursively()
        val p = FileSharedPreferences(f)
        var heard = ""
        p.registerOnSharedPreferenceChangeListener { _, k -> heard += k + "," }
        p.edit().putString("a", "hi there\t\nüñ").putInt("n", 7).putLong("l", 1L shl 40).putFloat("f", 1.5f).putBoolean("b", true).putStringSet("s", setOf("x,y", "z")).apply()
        val q = FileSharedPreferences(f)
        check(q.getString("a", null) == "hi there\t\nüñ"); check(q.getInt("n", 0) == 7); check(q.getLong("l", 0) == 1L shl 40)
        check(q.getFloat("f", 0f) == 1.5f); check(q.getBoolean("b", false)); check(q.getStringSet("s", null) == setOf("x,y", "z"))
        check(q.getString("missing", "d") == "d"); check(q.contains("n"))
        q.edit().remove("n").apply(); check(!FileSharedPreferences(f).contains("n"))
        q.edit().clear().putString("only", "1").commit(); check(FileSharedPreferences(f).all.keys == setOf("only"))
        println("prefs ok, heard=$heard")
        val u = Uri.parse("http://host.tld:8080/a/b/c.m3u8?x=1&y=a%20b"); println("${u.scheme} ${u.host} ${u.path} ${u.lastPathSegment} ${u.getQueryParameter("y")}")
        println(Uri.fromFile(File("/tmp/a b.txt")))
        val e = Base64.encodeToString("hello world".toByteArray(), Base64.NO_WRAP); println(e + " " + String(Base64.decode(e, Base64.NO_WRAP)))
    }

}

internal object ContextChecks {

    class PingReceiver : BroadcastReceiver() { override fun onReceive(c: Context, i: Intent) { println("receiver got ${i.getStringExtra("x")} action=${i.action}") ; fired = true } }
    @Volatile var fired = false
    class DemoService : Service() {
        override fun onBind(intent: Intent?) = null
        override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int { println("service started"); return START_NOT_STICKY }
        override fun onDestroy() { println("service destroyed") }
    }
    fun contextMain() {
        val tmp = File("/tmp/ls-test/ctx"); tmp.deleteRecursively()
        val c = DesktopContext(File(tmp, "data"), File(tmp, "cache"))
        c.getSharedPreferences("p", Context.MODE_PRIVATE).edit().putString("k", "v").apply()
        println(c.getSharedPreferences("p", 0).getString("k", null) + " " + c.filesDir.exists() + " " + c.packageName)
        println(c.packageManager.getPackageInfo(c.packageName, 0).versionName)
        val nm = c.getSystemService(NotificationManager::class.java) ?: error("nm")
        val b = Notification.Builder(c, "x").setSmallIcon(android.R.drawable.ic_popup_reminder).setContentTitle("t").setContentText("c").setAutoCancel(true).build()
        check(b.title == "t" && b.text == "c")   // (not shown: would pop a real notification)
        val am = c.getSystemService(AlarmManager::class.java)!!
        val pi = PendingIntent.getBroadcast(c.applicationContext, 4711, Intent(c.applicationContext, PingReceiver::class.java).putExtra("x", "42"), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        if (android.os.Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms()) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, System.currentTimeMillis() + 300, pi)
        c.startForegroundService(Intent(c, DemoService::class.java)); c.stopService(Intent(c, DemoService::class.java))
        val cm = c.getSystemService(Context.CONNECTIVITY_SERVICE) as android.net.ConnectivityManager
        println("online=${cm.activeNetwork != null}")
        println(c.getSystemService(Context.ACTIVITY_SERVICE).let { (it as ActivityManager).let { a -> ActivityManager.MemoryInfo().also(a::getMemoryInfo).totalMem / 1048576 } } > 0)
        Toast.makeText(c, "hello", Toast.LENGTH_SHORT).show()
        println(android.media.MediaCodecList(android.media.MediaCodecList.REGULAR_CODECS).codecInfos.size)
        val d = c.getSystemService(Context.WINDOW_SERVICE) as android.view.WindowManager; println(d.defaultDisplay.supportedModes.size)
        Thread.sleep(700); check(fired); println("OK")
    }

}

class ShimTests {
    @Test fun delayedCallbacksCanBeCancelled() {
        val handler = android.os.Handler()
        val called = java.util.concurrent.atomic.AtomicInteger()
        val done = java.util.concurrent.CountDownLatch(1)
        val r = Runnable { called.incrementAndGet() }
        handler.postDelayed(r, 25); handler.postDelayed(r, 25)
        handler.removeCallbacks(r)
        handler.postDelayed({ done.countDown() }, 100)
        check(done.await(3, java.util.concurrent.TimeUnit.SECONDS))
        check(called.get() == 0)
    }

    @Test fun jsonReader() = JsonChecks.jsonMain()
    @Test fun preferencesUriBase64() = PrefsChecks.prefsMain()
    @Test fun contextAlarmsServices() = ContextChecks.contextMain()
    @Test fun desktopKeyboardMappings() {
        check(KeyCompat.androidCode(Key.DirectionUp) == 19)
        check(KeyCompat.androidCode(Key.Enter) == 66)
        check(KeyCompat.androidCode(Key.Spacebar) == 23)
        check(KeyCompat.androidCode(Key.Escape) == 4)
        check(KeyCompat.androidCode(Key.Backspace) == 4)
        check(KeyCompat.androidCode(Key.M) == 82)
    }
}
