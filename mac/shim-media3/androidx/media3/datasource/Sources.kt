package androidx.media3.datasource

import android.content.Context
import java.io.IOException

/** The desktop player does its own networking (libVLC), so these only exist to keep the app's configuration code compiling. */
class DefaultHttpDataSource : BaseDataSource(true), HttpDataSource {
    class Factory : DataSource.Factory {
        fun setAllowCrossProtocolRedirects(@Suppress("UNUSED_PARAMETER") b: Boolean) = this
        fun setConnectTimeoutMs(@Suppress("UNUSED_PARAMETER") ms: Int) = this
        fun setReadTimeoutMs(@Suppress("UNUSED_PARAMETER") ms: Int) = this
        fun setUserAgent(@Suppress("UNUSED_PARAMETER") ua: String?) = this
        override fun createDataSource(): DataSource = DefaultHttpDataSource()
    }
    override fun open(dataSpec: DataSpec): Long = throw IOException("Not used on the desktop")
    override fun read(buffer: ByteArray, offset: Int, length: Int): Int = throw IOException("Not used on the desktop")
    override fun getUri(): android.net.Uri? = null
    override fun close() {}
}

class DefaultDataSource {
    class Factory(@Suppress("UNUSED_PARAMETER") ctx: Context, private val base: DataSource.Factory) : DataSource.Factory {
        override fun createDataSource(): DataSource = base.createDataSource()
    }
}
