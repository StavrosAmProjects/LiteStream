package androidx.media3.datasource

import android.net.Uri

class DataSpec @JvmOverloads constructor(@JvmField val uri: Uri, @JvmField val position: Long = 0, @JvmField val length: Long = -1) {
    fun withUri(u: Uri) = DataSpec(u, position, length)
}
