package androidx.media3.exoplayer.source

import android.content.Context
import androidx.media3.common.TrackGroup

class DefaultMediaSourceFactory(@Suppress("UNUSED_PARAMETER") ctx: Context) : MediaSource.Factory {
    fun setDataSourceFactory(@Suppress("UNUSED_PARAMETER") f: androidx.media3.datasource.DataSource.Factory) = this
    fun setLoadErrorHandlingPolicy(@Suppress("UNUSED_PARAMETER") p: androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy) = this
}

class TrackGroupArray(private val groups: List<TrackGroup>) {
    val length: Int get() = groups.size
    operator fun get(i: Int): TrackGroup = groups[i]
}

