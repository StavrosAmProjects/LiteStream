package androidx.media3.common

import android.net.Uri

object C {
    const val TIME_UNSET: Long = Long.MIN_VALUE + 1
    const val LENGTH_UNSET: Int = -1
    const val RESULT_END_OF_INPUT: Int = -1
    const val INDEX_UNSET: Int = -1

    const val TRACK_TYPE_UNKNOWN = -1
    const val TRACK_TYPE_DEFAULT = 0
    const val TRACK_TYPE_AUDIO = 1
    const val TRACK_TYPE_VIDEO = 2
    const val TRACK_TYPE_TEXT = 3

    const val WAKE_MODE_NONE = 0
    const val WAKE_MODE_LOCAL = 1
    const val WAKE_MODE_NETWORK = 2

    const val VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF = 0
    const val VIDEO_CHANGE_FRAME_RATE_STRATEGY_ONLY_IF_SEAMLESS = 1

    const val SELECTION_FLAG_DEFAULT = 1
    const val SELECTION_FLAG_FORCED = 2
    const val SELECTION_FLAG_AUTOSELECT = 4

    const val ROLE_FLAG_CAPTION = 1 shl 6
    const val ROLE_FLAG_DESCRIBES_MUSIC_AND_SOUND = 1 shl 10

    const val COLOR_TRANSFER_LINEAR = 1
    const val COLOR_TRANSFER_SDR = 3
    const val COLOR_TRANSFER_ST2084 = 6
    const val COLOR_TRANSFER_HLG = 7
}

class ColorInfo(@JvmField val colorTransfer: Int)

class Format(
    @JvmField val id: String? = null,
    @JvmField val label: String? = null,
    @JvmField val language: String? = null,
    @JvmField val sampleMimeType: String? = null,
    @JvmField val containerMimeType: String? = null,
    @JvmField val codecs: String? = null,
    @JvmField val width: Int = NO_VALUE,
    @JvmField val height: Int = NO_VALUE,
    @JvmField val frameRate: Float = NO_VALUE.toFloat(),
    @JvmField val channelCount: Int = NO_VALUE,
    @JvmField val sampleRate: Int = NO_VALUE,
    @JvmField val bitrate: Int = NO_VALUE,
    @JvmField val averageBitrate: Int = NO_VALUE,
    @JvmField val peakBitrate: Int = NO_VALUE,
    @JvmField val roleFlags: Int = 0,
    @JvmField val selectionFlags: Int = 0,
    @JvmField val colorInfo: ColorInfo? = null,
) {
    companion object { const val NO_VALUE = -1 }
}

class VideoSize(@JvmField val width: Int, @JvmField val height: Int, @JvmField val pixelWidthHeightRatio: Float = 1f) {
    companion object { @JvmField val UNKNOWN = VideoSize(0, 0) }
}

class MediaItem private constructor(
    @JvmField val mediaId: String,
    @JvmField val localConfiguration: LocalConfiguration?,
) {
    class LocalConfiguration(@JvmField val uri: Uri, @JvmField val mimeType: String?, @JvmField val subtitleConfigurations: List<SubtitleConfiguration>)

    class SubtitleConfiguration private constructor(
        @JvmField val uri: Uri, @JvmField val mimeType: String?, @JvmField val language: String?,
        @JvmField val selectionFlags: Int, @JvmField val label: String?,
    ) {
        class Builder(private val uri: Uri) {
            private var mime: String? = null; private var lang: String? = null; private var flags = 0; private var label: String? = null
            fun setMimeType(m: String?) = apply { mime = m }
            fun setLanguage(l: String?) = apply { lang = l }
            fun setSelectionFlags(f: Int) = apply { flags = f }
            fun setLabel(l: String?) = apply { label = l }
            fun build() = SubtitleConfiguration(uri, mime, lang, flags, label)
        }
    }

    class Builder {
        private var uri: Uri? = null; private var mime: String? = null; private var id: String? = null
        private var subs: List<SubtitleConfiguration> = emptyList()
        fun setUri(u: String?) = apply { uri = u?.let { Uri.parse(it) } }
        fun setUri(u: Uri?) = apply { uri = u }
        fun setMimeType(m: String?) = apply { mime = m }
        fun setMediaId(i: String) = apply { id = i }
        fun setSubtitleConfigurations(s: List<SubtitleConfiguration>) = apply { subs = s.toList() }
        fun build(): MediaItem = MediaItem(id ?: "", uri?.let { LocalConfiguration(it, mime, subs) })
    }

    fun buildUpon(): Builder = Builder().also { b ->
        b.setMediaId(mediaId)
        localConfiguration?.let { b.setUri(it.uri).setMimeType(it.mimeType).setSubtitleConfigurations(it.subtitleConfigurations) }
    }

    companion object {
        @JvmStatic fun fromUri(uri: String): MediaItem = Builder().setUri(uri).build()
        @JvmStatic fun fromUri(uri: Uri): MediaItem = Builder().setUri(uri).build()
    }
}

open class PlaybackException(message: String?, cause: Throwable?, @JvmField val errorCode: Int) : Exception(message, cause) {
    val errorCodeName: String get() = errorCodeName(errorCode)

    companion object {
        const val ERROR_CODE_UNSPECIFIED = 1000
        const val ERROR_CODE_BEHIND_LIVE_WINDOW = 1002
        const val ERROR_CODE_TIMEOUT = 1003
        const val ERROR_CODE_IO_UNSPECIFIED = 2000
        const val ERROR_CODE_IO_NETWORK_CONNECTION_FAILED = 2001
        const val ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT = 2002
        const val ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE = 2003
        const val ERROR_CODE_IO_BAD_HTTP_STATUS = 2004
        const val ERROR_CODE_IO_FILE_NOT_FOUND = 2005
        const val ERROR_CODE_PARSING_CONTAINER_MALFORMED = 3001
        const val ERROR_CODE_PARSING_MANIFEST_MALFORMED = 3002
        const val ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED = 3003
        const val ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED = 3004
        const val ERROR_CODE_DECODER_INIT_FAILED = 4001
        const val ERROR_CODE_DECODER_QUERY_FAILED = 4002
        const val ERROR_CODE_DECODING_FAILED = 4003
        const val ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES = 4004
        const val ERROR_CODE_DECODING_FORMAT_UNSUPPORTED = 4005

        @JvmStatic fun errorCodeName(code: Int): String = when (code) {
            1000 -> "ERROR_CODE_UNSPECIFIED"; 1002 -> "ERROR_CODE_BEHIND_LIVE_WINDOW"; 1003 -> "ERROR_CODE_TIMEOUT"
            2000 -> "ERROR_CODE_IO_UNSPECIFIED"; 2001 -> "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED"
            2002 -> "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT"; 2003 -> "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE"
            2004 -> "ERROR_CODE_IO_BAD_HTTP_STATUS"; 2005 -> "ERROR_CODE_IO_FILE_NOT_FOUND"
            3001 -> "ERROR_CODE_PARSING_CONTAINER_MALFORMED"; 3002 -> "ERROR_CODE_PARSING_MANIFEST_MALFORMED"
            3003 -> "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED"; 3004 -> "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED"
            4001 -> "ERROR_CODE_DECODER_INIT_FAILED"; 4002 -> "ERROR_CODE_DECODER_QUERY_FAILED"
            4003 -> "ERROR_CODE_DECODING_FAILED"; 4004 -> "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES"
            4005 -> "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED"
            else -> "invalid error code ($code)"
        }
    }
}

class TrackGroup(@JvmField val id: String, @JvmField val type: Int, private vararg val formats: Format) {
    val length: Int get() = formats.size
    fun getFormat(i: Int): Format = formats[i]
    override fun equals(other: Any?) = other is TrackGroup && other.id == id && other.type == type
    override fun hashCode() = id.hashCode() * 31 + type
}

class TrackSelectionOverride(@JvmField val mediaTrackGroup: TrackGroup, @JvmField val trackIndex: Int) {
    val type: Int get() = mediaTrackGroup.type
}

class Tracks(val groups: List<Group>) {
    class Group(
        @JvmField val mediaTrackGroup: TrackGroup,
        private val supported: BooleanArray,
        private val selected: BooleanArray,
    ) {
        val type: Int get() = mediaTrackGroup.type
        val length: Int get() = mediaTrackGroup.length
        val isSelected: Boolean get() = selected.any { it }
        fun getTrackFormat(i: Int): Format = mediaTrackGroup.getFormat(i)
        fun isTrackSupported(i: Int): Boolean = supported[i]
        fun isTrackSelected(i: Int): Boolean = selected[i]
    }

    companion object { @JvmField val EMPTY = Tracks(emptyList()) }
}

internal data class TrackState(
    val disabledTypes: Set<Int> = emptySet(),
    val overrides: Map<Int, TrackSelectionOverride> = emptyMap(),
    val audioLanguages: List<String> = emptyList(),
    val textLanguages: List<String> = emptyList(),
    val textRoleFlags: Int = 0,
    val constrainChannels: Boolean = true,
    val maxVideoWidth: Int = Int.MAX_VALUE,
    val maxVideoHeight: Int = Int.MAX_VALUE,
)

open class TrackSelectionParameters internal constructor(internal val s: TrackState) {
    val disabledTrackTypes: Set<Int> get() = s.disabledTypes
    val overrides: Map<TrackGroup, TrackSelectionOverride> get() = s.overrides.values.associateBy { it.mediaTrackGroup }
    internal fun overrideFor(type: Int): TrackSelectionOverride? = s.overrides[type]
    val preferredAudioLanguages: List<String> get() = s.audioLanguages
    val preferredTextLanguages: List<String> get() = s.textLanguages
    val preferredTextRoleFlags: Int get() = s.textRoleFlags
    internal val maxVideoWidth: Int get() = s.maxVideoWidth
    internal val maxVideoHeight: Int get() = s.maxVideoHeight

    open fun buildUpon(): Builder = Builder(s)

    open class Builder internal constructor(internal var st: TrackState) {
        open fun setTrackTypeDisabled(type: Int, disabled: Boolean): Builder = apply {
            st = st.copy(disabledTypes = if (disabled) st.disabledTypes + type else st.disabledTypes - type)
        }
        open fun setOverrideForType(o: TrackSelectionOverride): Builder = apply { st = st.copy(overrides = st.overrides + (o.type to o)) }
        open fun clearOverridesOfType(type: Int): Builder = apply { st = st.copy(overrides = st.overrides - type) }
        open fun setPreferredAudioLanguages(vararg l: String?): Builder = apply { st = st.copy(audioLanguages = l.filterNotNull()) }
        open fun setPreferredTextLanguages(vararg l: String?): Builder = apply { st = st.copy(textLanguages = l.filterNotNull()) }
        open fun setPreferredTextRoleFlags(f: Int): Builder = apply { st = st.copy(textRoleFlags = f) }
        open fun setMaxVideoSize(w: Int, h: Int): Builder = apply {
            st = st.copy(maxVideoWidth = w.coerceAtLeast(1), maxVideoHeight = h.coerceAtLeast(1))
        }
        open fun setMaxVideoBitrate(@Suppress("UNUSED_PARAMETER") bitsPerSecond: Int): Builder = this
        open fun build(): TrackSelectionParameters = TrackSelectionParameters(st)
    }
}
