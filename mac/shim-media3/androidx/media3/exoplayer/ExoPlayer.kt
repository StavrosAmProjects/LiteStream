package androidx.media3.exoplayer

import android.content.Context
import androidx.media3.common.C
import androidx.media3.common.Format
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.TrackGroup
import androidx.media3.common.TrackSelectionParameters
import androidx.media3.common.Tracks
import androidx.media3.common.VideoSize
import androidx.media3.common.ColorInfo
import androidx.media3.datasource.HttpDataSource
import androidx.media3.exoplayer.source.MediaSource
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector
import litestream.player.EngineError
import litestream.player.EngineFactory
import litestream.player.EngineListener
import litestream.player.EngineTrack
import litestream.player.OpenOptions
import litestream.player.PlayerEngine
import litestream.player.TrackKind
import java.util.concurrent.CopyOnWriteArrayList

/**
 * ExoPlayer's API on top of a [PlayerEngine] (libVLC). Behaviour follows ExoPlayer where the app depends on it:
 * states IDLE/BUFFERING/READY/ENDED, playWhenReady, errors as PlaybackException, track groups, track selection parameters.
 * All state changes happen on the UI thread (see [dispatcher]); engine events are moved there first.
 */
class ExoPlayer private constructor(private val engine: PlayerEngine, private val loadControl: DefaultLoadControl?) : Player {

    class Builder(@Suppress("UNUSED_PARAMETER") ctx: Context, @Suppress("UNUSED_PARAMETER") renderers: RenderersFactory?) {
        constructor(ctx: Context) : this(ctx, null)
        private var lc: DefaultLoadControl? = null
        fun setLoadControl(l: DefaultLoadControl) = apply { lc = l }
        fun setWakeMode(@Suppress("UNUSED_PARAMETER") mode: Int) = this
        fun setMediaSourceFactory(@Suppress("UNUSED_PARAMETER") f: MediaSource.Factory) = this
        fun build(): ExoPlayer = ExoPlayer(EngineFactory.create(), lc)
    }

    private val listeners = CopyOnWriteArrayList<Player.Listener>()
    private var released = false
    @Volatile private var generation = 0L

    // ---- state (UI thread) ----
    private var state = Player.STATE_IDLE
    private var wantPlay = true
    private var error: PlaybackException? = null
    private var item: MediaItem? = null
    private var startMs = 0L
    private var lastTimeMs = 0L
    private var lastWall = 0L
    private var rate = 1f
    private var vol = 1f
    private var size = VideoSize.UNKNOWN
    private var lengthMs = 0L
    private var seekable = false
    private var groups: List<Pair<TrackGroup, EngineTrack>> = emptyList()
    private var tracks = Tracks.EMPTY
    private var params: TrackSelectionParameters = DefaultTrackSelector.Parameters()
    private var active = false          // a stream is open in the engine
    /** When we last stopped or replaced the media ourselves: a late "stopped" event from that is not a server error. */
    private var ownStopAt = Long.MIN_VALUE / 2
    private var lastSentPlaying = false
    private var lastSentState = Player.STATE_IDLE

    /** The engine behind this player (the video view draws its frames). */
    val engineForUi: PlayerEngine get() = engine

    /** libVLC does not expose render statistics. */
    val videoDecoderCounters: DecoderCounters? get() = null

    /** Not used by VLC (it has its own stack), kept so the app's assignment compiles. */
    @Suppress("unused") var videoChangeFrameRateStrategy: Int = C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF

    init { engine.setListener(object : EngineListener {
        override fun onOpening() = post { if (active && state == Player.STATE_IDLE) setState(Player.STATE_BUFFERING) }
        override fun onBuffering(percent: Float) = post {
            if (!active || state == Player.STATE_ENDED) return@post
            setState(if (percent >= 100f) Player.STATE_READY else Player.STATE_BUFFERING)
        }
        override fun onPlaying() = post {
            if (!active) return@post
            if (!wantPlay) engine.pause()
            setState(Player.STATE_READY)
        }
        override fun onPaused() = post { if (active && state != Player.STATE_ENDED) setState(Player.STATE_READY) }
        override fun onEnded() = post { if (active) { active = false; setState(Player.STATE_ENDED) } }
        override fun onStopped() = post {
            if (clock() - ownStopAt < OWN_STOP_WINDOW_MS) return@post
            if (!active || state == Player.STATE_IDLE || state == Player.STATE_ENDED) return@post
            // The server closed the stream. A film near its end is "ended", anything else is a connection error.
            if (seekable && lengthMs > 0 && lastTimeMs >= lengthMs - 3_000) { active = false; setState(Player.STATE_ENDED) }
            else fail(EngineError(EngineError.Kind.NETWORK, "Stream closed by the server"))
        }
        override fun onError(error: EngineError) = post { if (active) fail(error) }
        override fun onTimeChanged(ms: Long) = post {
            if (!active) return@post
            val advanced = ms > lastTimeMs
            lastTimeMs = ms; lastWall = clock()
            // VLC may not send a final 100% buffering event for live streams.
            if (advanced && wantPlay && state == Player.STATE_BUFFERING) setState(Player.STATE_READY)
        }
        override fun onLengthChanged(ms: Long) = post { lengthMs = ms }
        override fun onSeekableChanged(seekable: Boolean) = post { this@ExoPlayer.seekable = seekable }
        override fun onTracksChanged() = post { if (active) refreshTracks() }
        override fun onVideoSize(width: Int, height: Int) = post {
            val v = VideoSize(width, height)
            if (v.width != size.width || v.height != size.height) { size = v; listeners.forEach { it.onVideoSizeChanged(v) } }
        }
    }) }

    private fun post(r: () -> Unit) {
        val token = generation
        dispatcher.invoke(Runnable { if (!released && token == generation) r() })
    }

    // ---------------------------------------------------------------- Player API

    override val playbackState: Int get() = state
    override var playWhenReady: Boolean
        get() = wantPlay
        set(v) {
            if (v == wantPlay) return
            wantPlay = v
            if (active) { if (v) engine.play() else engine.pause() }
            listeners.forEach { it.onPlayWhenReadyChanged(v, Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST) }
            sendPlaying()
        }
    override val isPlaying: Boolean get() = wantPlay && state == Player.STATE_READY
    override val playerError: PlaybackException? get() = error
    override val currentMediaItem: MediaItem? get() = item

    override val currentPosition: Long
        get() {
            if (state == Player.STATE_IDLE && !active) return startMs
            return if (isPlaying) (lastTimeMs + ((clock() - lastWall) * rate).toLong()).coerceAtLeast(0) else lastTimeMs
        }
    override val duration: Long get() = if (active && seekable && lengthMs > 0) lengthMs else C.TIME_UNSET
    override val totalBufferedDuration: Long get() = if (active) engine.bufferedAheadMs.coerceAtLeast(0) else 0
    override val bufferedPosition: Long get() = currentPosition + totalBufferedDuration
    /** Offset to the live edge is unknown with VLC. */
    override val currentLiveOffset: Long get() = C.TIME_UNSET
    override val isCurrentMediaItemLive: Boolean get() = active && !seekable
    override val isCurrentMediaItemSeekable: Boolean get() = active && seekable
    override val currentTracks: Tracks get() = tracks
    override val videoSize: VideoSize get() = size

    override var trackSelectionParameters: TrackSelectionParameters
        get() = params
        set(v) {
            params = DefaultTrackSelector.Parameters.from(v)
            engine.setVideoSizeLimit(params.maxVideoWidth, params.maxVideoHeight)
            if (active) { applySelection(); refreshGroups() }
        }

    override var volume: Float
        get() = vol
        set(v) { vol = v.coerceIn(0f, 1f); engine.setVolume(vol) }

    val videoFormat: Format? get() = groups.firstOrNull { it.second.kind == TrackKind.VIDEO && it.second.selected }?.let { toFormat(it.second) }
        ?: groups.firstOrNull { it.second.kind == TrackKind.VIDEO }?.let { toFormat(it.second) }
    val audioFormat: Format? get() = groups.firstOrNull { it.second.kind == TrackKind.AUDIO && it.second.selected }?.let { toFormat(it.second) }

    override fun setMediaItem(item: MediaItem, startPositionMs: Long) {
        this.item = item; startMs = startPositionMs.coerceAtLeast(0); lastTimeMs = startMs; lastWall = clock()
        error = null
    }
    override fun setMediaItem(item: MediaItem) = setMediaItem(item, 0)

    override fun prepare() {
        if (released) return
        val it = item?.localConfiguration ?: return
        val from = if (active || state != Player.STATE_IDLE) lastTimeMs else startMs
        generation++; error = null; active = true; ownStopAt = clock()
        seekable = false; lengthMs = 0; groups = emptyList(); tracks = Tracks.EMPTY; size = VideoSize.UNKNOWN
        lastTimeMs = from; lastWall = clock()
        val subs = it.subtitleConfigurations
        engine.setVideoSizeLimit(params.maxVideoWidth, params.maxVideoHeight)
        setState(Player.STATE_BUFFERING)
        engine.open(it.uri.toString(), from, OpenOptions(
            cachingMs = loadControl?.minBufferMs?.coerceIn(1_000, 15_000) ?: 3_000,
            subtitleUris = subs.map { s -> s.uri.toString() }, subtitleLanguages = subs.map { s -> s.language },
        ))
        engine.setVolume(vol); if (rate != 1f) engine.setRate(rate)
    }

    override fun play() { playWhenReady = true }
    override fun pause() { playWhenReady = false }

    override fun stop() {
        generation++
        if (active) { ownStopAt = clock(); active = false; engine.stop() }
        startMs = lastTimeMs
        setState(Player.STATE_IDLE)
    }

    override fun release() {
        if (released) return
        released = true
        active = false
        runCatching { engine.setListener(null); engine.release() }
        listeners.clear()
    }

    override fun seekTo(positionMs: Long) {
        if (state == Player.STATE_ENDED && item != null) {
            // Seeking after the end starts the film again at that position.
            val old = lastTimeMs; val t = positionMs.coerceAtLeast(0)
            startMs = t; lastTimeMs = t
            prepare()
            listeners.forEach { it.onPositionDiscontinuity(Player.PositionInfo(old), Player.PositionInfo(t), Player.DISCONTINUITY_REASON_SEEK) }
            return
        }
        if (!active) { startMs = positionMs.coerceAtLeast(0); lastTimeMs = startMs; return }
        if (!seekable) return
        val old = currentPosition
        val t = positionMs.coerceIn(0, if (lengthMs > 0) lengthMs else Long.MAX_VALUE)
        lastTimeMs = t; lastWall = clock()
        engine.seekTo(t)
        listeners.forEach { it.onPositionDiscontinuity(Player.PositionInfo(old), Player.PositionInfo(t), Player.DISCONTINUITY_REASON_SEEK) }
    }

    /** VOD: back to the start. Live: reconnect to the live edge. */
    override fun seekToDefaultPosition() {
        if (item == null) return
        if (active && seekable) seekTo(0) else { startMs = 0; lastTimeMs = 0; active = false; prepare() }
    }

    override fun setPlaybackSpeed(speed: Float) { rate = speed.coerceIn(0.25f, 4f); engine.setRate(rate); lastTimeMs = currentPosition; lastWall = clock() }

    override fun addListener(listener: Player.Listener) { listeners.addIfAbsent(listener) }
    override fun removeListener(listener: Player.Listener) { listeners.remove(listener) }

    // ---------------------------------------------------------------- internals

    private fun setState(s: Int) {
        if (s == state && s == lastSentState) { sendPlaying(); return }
        state = s
        if (lastSentState != s) { lastSentState = s; listeners.forEach { it.onPlaybackStateChanged(s) } }
        sendPlaying()
    }

    private fun sendPlaying() {
        val p = isPlaying
        if (p != lastSentPlaying) { lastSentPlaying = p; lastWall = clock(); listeners.forEach { it.onIsPlayingChanged(p) } }
    }

    private fun fail(e: EngineError) {
        val code = when (e.kind) {
            EngineError.Kind.NETWORK -> PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED
            EngineError.Kind.TIMEOUT -> PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT
            EngineError.Kind.HTTP -> PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS
            EngineError.Kind.CONTAINER -> PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED
            EngineError.Kind.FORMAT -> PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED
            EngineError.Kind.DECODER -> PlaybackException.ERROR_CODE_DECODING_FAILED
            EngineError.Kind.UNKNOWN -> PlaybackException.ERROR_CODE_UNSPECIFIED
        }
        val cause: Throwable? = e.cause ?: if (e.kind == EngineError.Kind.HTTP && e.httpStatus > 0)
            HttpDataSource.InvalidResponseCodeException(e.httpStatus, e.message, null, emptyMap()) else null
        val ex = PlaybackException(e.message, cause, code)
        generation++
        val wasActive = active
        active = false
        if (wasActive) { ownStopAt = clock(); engine.stop() }
        error = ex
        startMs = lastTimeMs
        setState(Player.STATE_IDLE)
        listeners.forEach { it.onPlayerError(ex) }
    }

    private fun toFormat(t: EngineTrack): Format = Format(
        id = t.id.toString(), label = t.name, language = t.language, sampleMimeType = t.mime, codecs = t.codecs,
        width = t.width, height = t.height, frameRate = t.frameRate, channelCount = t.channels, sampleRate = t.sampleRate,
        bitrate = t.bitrate, averageBitrate = t.bitrate, colorInfo = if (t.colorTransfer >= 0) ColorInfo(t.colorTransfer) else null,
    )

    private fun typeOf(k: TrackKind) = when (k) { TrackKind.VIDEO -> C.TRACK_TYPE_VIDEO; TrackKind.AUDIO -> C.TRACK_TYPE_AUDIO; TrackKind.TEXT -> C.TRACK_TYPE_TEXT }

    private fun refreshTracks() {
        val before = tracks
        refreshGroups()
        applySelection()
        refreshGroups()
        if (before.groups.size != tracks.groups.size || before.groups.zip(tracks.groups).any { (a, b) -> a.mediaTrackGroup.id != b.mediaTrackGroup.id || a.isSelected != b.isSelected })
            listeners.forEach { it.onTracksChanged(tracks) }
    }

    private fun refreshGroups() {
        val list = engine.tracks
        groups = list.map { t -> TrackGroup("${t.kind.name.lowercase()}:${t.id}", typeOf(t.kind), toFormat(t)) to t }
        tracks = Tracks(groups.map { (g, t) -> Tracks.Group(g, booleanArrayOf(true), booleanArrayOf(t.selected)) })
    }

    /** ExoPlayer's rules, reduced to what LiteStream sets: override > preferred language > engine default; text only when enabled. */
    private fun applySelection() {
        val list = engine.tracks
        // audio
        if (C.TRACK_TYPE_AUDIO !in params.disabledTrackTypes) {
            val audios = list.filter { it.kind == TrackKind.AUDIO }
            val ov = params.overrideFor(C.TRACK_TYPE_AUDIO)?.let { o -> audios.firstOrNull { "audio:${it.id}" == o.mediaTrackGroup.id } }
            val pref = if (ov == null) params.preferredAudioLanguages.firstNotNullOfOrNull { l -> audios.firstOrNull { langMatches(it.language, l) } } else null
            val pick = ov ?: pref
            if (pick != null && !pick.selected) engine.selectAudio(pick.id)
        } else engine.selectAudio(-1)
        // subtitles
        val texts = list.filter { it.kind == TrackKind.TEXT }
        if (C.TRACK_TYPE_TEXT in params.disabledTrackTypes) {
            if (texts.any { it.selected }) engine.selectSubtitle(-1)
        } else {
            val ov = params.overrideFor(C.TRACK_TYPE_TEXT)?.let { o -> texts.firstOrNull { "text:${it.id}" == o.mediaTrackGroup.id } }
            val pref = if (ov == null) params.preferredTextLanguages.firstNotNullOfOrNull { l -> texts.firstOrNull { langMatches(it.language, l) } } else null
            val pick = ov ?: pref
            if (pick != null) { if (!pick.selected) engine.selectSubtitle(pick.id) }
            else if (texts.any { it.selected }) engine.selectSubtitle(-1)
        }
    }

    private fun langMatches(have: String?, want: String): Boolean {
        if (have.isNullOrBlank() || want.isBlank()) return false
        val a = have.lowercase().substringBefore('-').substringBefore('_'); val b = want.lowercase().substringBefore('-').substringBefore('_')
        return a == b || iso3(a) == iso3(b)
    }

    private fun iso3(c: String): String {
        BIBLIO[c]?.let { return it }
        return try { java.util.Locale(c).isO3Language } catch (e: Exception) { c }
    }

    companion object {
        /** Moves engine events to the UI thread. Tests replace it with a direct call. */
        @Volatile @JvmStatic var dispatcher: (Runnable) -> Unit = { r -> javax.swing.SwingUtilities.invokeLater(r) }
        @Volatile @JvmStatic var clock: () -> Long = { System.currentTimeMillis() }
        private const val OWN_STOP_WINDOW_MS = 1_000L
        /** ISO 639-2/B codes that differ from the /T codes Java uses. */
        private val BIBLIO = mapOf(
            "ger" to "deu", "fre" to "fra", "dut" to "nld", "cze" to "ces", "gre" to "ell", "ice" to "isl", "rum" to "ron",
            "slo" to "slk", "per" to "fas", "chi" to "zho", "alb" to "sqi", "arm" to "hye", "baq" to "eus", "geo" to "kat",
            "mac" to "mkd", "may" to "msa", "bur" to "mya", "wel" to "cym", "tib" to "bod", "mao" to "mri",
        )
    }
}
