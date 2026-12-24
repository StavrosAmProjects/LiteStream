package litestream.player

enum class TrackKind { VIDEO, AUDIO, TEXT }

/** One elementary stream of the media (as the engine reports it). [id] is the engine's own track id. */
data class EngineTrack(
    val id: Int,
    val kind: TrackKind,
    val name: String? = null,
    val language: String? = null,
    /** MIME type such as video/hevc, audio/ac3, application/x-subrip. */
    val mime: String? = null,
    val codecs: String? = null,
    val width: Int = -1,
    val height: Int = -1,
    val frameRate: Float = -1f,
    val channels: Int = -1,
    val sampleRate: Int = -1,
    val bitrate: Int = -1,
    val selected: Boolean = false,
    /** Media3 C.COLOR_TRANSFER_* value, -1 if unknown. */
    val colorTransfer: Int = -1,
)

class EngineError(val kind: Kind, val message: String? = null, val httpStatus: Int = 0, val cause: Throwable? = null) {
    enum class Kind { NETWORK, TIMEOUT, HTTP, CONTAINER, FORMAT, DECODER, UNKNOWN }
    override fun toString() = "EngineError($kind, $httpStatus, $message)"
}

/** Events from the engine. They may arrive on any thread; the player layer moves them to the UI thread. */
interface EngineListener {
    fun onOpening() {}
    fun onBuffering(percent: Float) {}
    fun onPlaying() {}
    fun onPaused() {}
    fun onStopped() {}
    fun onEnded() {}
    fun onError(error: EngineError) {}
    fun onTimeChanged(ms: Long) {}
    fun onLengthChanged(ms: Long) {}
    fun onSeekableChanged(seekable: Boolean) {}
    fun onTracksChanged() {}
    fun onVideoSize(width: Int, height: Int) {}
}

class OpenOptions(
    /** Network cache in ms (VLC --network-caching). */
    val cachingMs: Int = 3000,
    /** External subtitle files (file: URIs) to attach. */
    val subtitleUris: List<String> = emptyList(),
    val subtitleLanguages: List<String?> = emptyList(),
    val httpHeaders: Map<String, String> = emptyMap(),
)

/** The one thing the app's player needs from a media backend (implemented on libVLC; faked in tests). */
interface PlayerEngine {
    fun setListener(l: EngineListener?)
    /** Starts playback of [url] at [startMs]. Replaces whatever was open. */
    fun open(url: String, startMs: Long, options: OpenOptions)
    fun play()
    fun pause()
    /** Stops and closes the current media (the engine stays usable). */
    fun stop()
    fun release()
    fun seekTo(ms: Long)
    fun setVolume(v: Float)
    fun setRate(r: Float)
    /** Limits decoded frame dimensions. Values apply to the next opened stream. */
    fun setVideoSizeLimit(width: Int, height: Int)
    /** Selects an audio track by engine id; -1 = none. */
    fun selectAudio(id: Int)
    /** Selects a subtitle track by engine id; -1 = off. */
    fun selectSubtitle(id: Int)
    fun setAudioDelayMs(ms: Long)
    fun setSubtitleDelayMs(ms: Long)

    val tracks: List<EngineTrack>
    val timeMs: Long
    val lengthMs: Long
    val isSeekable: Boolean
    /** Milliseconds buffered ahead of the position, 0 if the engine cannot tell. */
    val bufferedAheadMs: Long

    /** Reads the track list of [url] without playing it (blocking). */
    fun probe(url: String, timeoutMs: Long): List<EngineTrack>
}

object EngineFactory {
    /** Creates a new engine for one player instance. The desktop main() installs the libVLC implementation. */
    @Volatile var create: () -> PlayerEngine = { throw IllegalStateException("No player engine installed") }
}
