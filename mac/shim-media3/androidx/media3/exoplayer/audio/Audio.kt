package androidx.media3.exoplayer.audio

import android.content.Context

interface AudioRendererEventListener
interface AudioSink

class DefaultAudioSink private constructor() : AudioSink {
    class Builder(@Suppress("UNUSED_PARAMETER") ctx: Context) { fun build(): DefaultAudioSink = DefaultAudioSink() }
}
