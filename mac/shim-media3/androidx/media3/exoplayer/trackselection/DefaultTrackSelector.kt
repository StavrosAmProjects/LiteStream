package androidx.media3.exoplayer.trackselection

import androidx.media3.common.TrackSelectionParameters
import androidx.media3.common.TrackState

class DefaultTrackSelector private constructor() {
    class Parameters internal constructor(s: TrackState) : TrackSelectionParameters(s) {
        constructor() : this(TrackState())

        override fun buildUpon(): Builder = Builder(s)

        class Builder internal constructor(st: TrackState) : TrackSelectionParameters.Builder(st) {
            fun setConstrainAudioChannelCountToDeviceCapabilities(b: Boolean): Builder = apply { this.st = this.st.copy(constrainChannels = b) }
            override fun build(): Parameters = Parameters(st)
        }

        companion object {
            @JvmStatic fun from(p: TrackSelectionParameters): Parameters = p as? Parameters ?: Parameters(p.s)
        }
    }
}
