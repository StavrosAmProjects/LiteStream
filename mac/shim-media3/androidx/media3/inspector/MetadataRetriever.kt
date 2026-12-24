package androidx.media3.inspector

import android.content.Context
import androidx.media3.common.Format
import androidx.media3.common.TrackGroup
import androidx.media3.exoplayer.source.MediaSource
import androidx.media3.exoplayer.source.TrackGroupArray

/** Reads the track list of a stream without playing it (MediaProbe). */
class MetadataRetriever private constructor(private val url: String) {
    class Builder(@Suppress("UNUSED_PARAMETER") ctx: Context, private val item: androidx.media3.common.MediaItem) {
        fun setMediaSourceFactory(@Suppress("UNUSED_PARAMETER") f: MediaSource.Factory) = this
        fun build() = MetadataRetriever(item.localConfiguration?.uri.toString())
    }

    /** A Future with Guava's addListener(Runnable, Executor), which MediaProbe uses. */
    class ProbeFuture<T> : java.util.concurrent.CompletableFuture<T>() {
        fun addListener(r: Runnable, e: java.util.concurrent.Executor) { whenCompleteAsync({ _, _ -> r.run() }, e) }
    }

    @Volatile private var closed = false

    fun retrieveTrackGroups(): ProbeFuture<TrackGroupArray> {
        val f = ProbeFuture<TrackGroupArray>()
        Thread({
            try {
                val engine = litestream.player.EngineFactory.create()
                try {
                    val list = engine.probe(url, 12_000)
                    if (closed) { f.cancel(true); return@Thread }
                    val gs = list.map { t ->
                        val type = when (t.kind) { litestream.player.TrackKind.VIDEO -> 2; litestream.player.TrackKind.AUDIO -> 1; else -> 3 }
                        TrackGroup("${t.kind.name.lowercase()}:${t.id}", type, Format(
                            id = t.id.toString(), label = t.name, language = t.language, sampleMimeType = t.mime, codecs = t.codecs,
                            width = t.width, height = t.height, frameRate = t.frameRate, channelCount = t.channels, sampleRate = t.sampleRate,
                            colorInfo = if (t.colorTransfer >= 0) androidx.media3.common.ColorInfo(t.colorTransfer) else null))
                    }
                    f.complete(TrackGroupArray(gs))
                } finally { runCatching { engine.release() } }
            } catch (e: Throwable) { f.completeExceptionally(e) }
        }, "probe").apply { isDaemon = true }.start()
        return f
    }

    fun close() { closed = true }
}
