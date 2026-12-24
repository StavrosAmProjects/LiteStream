package android.content

abstract class BroadcastReceiver {
    abstract fun onReceive(c: Context, i: Intent)
}
