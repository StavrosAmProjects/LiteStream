package android.app

import android.content.Context
import android.content.Intent

class PendingIntent private constructor(val intent: Intent, val kind: Int, val requestCode: Int) {
    companion object {
        const val FLAG_UPDATE_CURRENT = 0x08000000
        const val FLAG_IMMUTABLE = 0x04000000
        const val FLAG_CANCEL_CURRENT = 0x10000000
        const val KIND_ACTIVITY = 0; const val KIND_BROADCAST = 1; const val KIND_SERVICE = 2
        @JvmStatic fun getActivity(@Suppress("UNUSED_PARAMETER") c: Context, requestCode: Int, i: Intent, @Suppress("UNUSED_PARAMETER") flags: Int) = PendingIntent(i, KIND_ACTIVITY, requestCode)
        @JvmStatic fun getBroadcast(@Suppress("UNUSED_PARAMETER") c: Context, requestCode: Int, i: Intent, @Suppress("UNUSED_PARAMETER") flags: Int) = PendingIntent(i, KIND_BROADCAST, requestCode)
        @JvmStatic fun getService(@Suppress("UNUSED_PARAMETER") c: Context, requestCode: Int, i: Intent, @Suppress("UNUSED_PARAMETER") flags: Int) = PendingIntent(i, KIND_SERVICE, requestCode)
    }
}
