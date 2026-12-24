package androidx.media3.exoplayer

import android.content.Context
import android.os.Handler
import androidx.media3.common.Format

class DefaultLoadControl private constructor(val minBufferMs: Int, val maxBufferMs: Int, val bufferForPlaybackMs: Int, val rebufferMs: Int) {
    class Builder {
        private var a = 50_000; private var b = 50_000; private var c = 2_500; private var d = 5_000
        fun setBufferDurationsMs(min: Int, max: Int, play: Int, rebuffer: Int) = apply { a = min; b = max; c = play; d = rebuffer }
        fun setTargetBufferBytes(@Suppress("UNUSED_PARAMETER") bytes: Int) = this
        fun setPrioritizeTimeOverSizeThresholds(@Suppress("UNUSED_PARAMETER") v: Boolean) = this
        fun build() = DefaultLoadControl(a, b, c, d)
    }
}

/** Renderers do not exist with VLC: the factory is accepted and ignored. */
fun interface RenderersFactory {
    fun createRenderers(eventHandler: Handler?, videoListener: Any?, audioListener: Any?, textOutput: Any?, metadataOutput: Any?): Array<Renderer>
}

open class DefaultRenderersFactory(@Suppress("UNUSED_PARAMETER") ctx: Context) : RenderersFactory {
    fun setExtensionRendererMode(@Suppress("UNUSED_PARAMETER") mode: Int) = this
    fun setEnableDecoderFallback(@Suppress("UNUSED_PARAMETER") b: Boolean) = this
    override fun createRenderers(eventHandler: Handler?, videoListener: Any?, audioListener: Any?, textOutput: Any?, metadataOutput: Any?): Array<Renderer> = emptyArray()

    companion object {
        const val EXTENSION_RENDERER_MODE_OFF = 0
        const val EXTENSION_RENDERER_MODE_ON = 1
    }
}


/** Thrown by the Android player for renderer failures. libVLC reports plain errors, so the desktop never creates one. */
class ExoPlaybackException(message: String?, cause: Throwable?, errorCode: Int, @JvmField val rendererFormat: Format? = null) :
    androidx.media3.common.PlaybackException(message, cause, errorCode)

class DecoderCounters {
    @JvmField var droppedBufferCount = 0
    @JvmField var renderedOutputBufferCount = 0
    @JvmField var skippedOutputBufferCount = 0
    fun ensureUpdated() {}
}
