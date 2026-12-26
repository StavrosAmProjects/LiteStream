package litestream.player

import android.net.Uri
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.TrackSelectionOverride
import androidx.media3.common.Tracks
import androidx.media3.datasource.HttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector

class FakeEngine : PlayerEngine {
    var l: EngineListener? = null
    val calls = ArrayList<String>()
    override var tracks: List<EngineTrack> = emptyList()
    override var timeMs = 0L
    override var lengthMs = 0L
    override var isSeekable = false
    override var bufferedAheadMs = 0L
    var lastOpen: Triple<String, Long, OpenOptions>? = null
    override fun setListener(l: EngineListener?) { this.l = l }
    override fun open(url: String, startMs: Long, options: OpenOptions) { calls += "open"; lastOpen = Triple(url, startMs, options) }
    override fun play() { calls += "play" }
    override fun pause() { calls += "pause" }
    override fun stop() { calls += "stop" }
    override fun release() { calls += "release" }
    override fun seekTo(ms: Long) { calls += "seek:$ms" }
    override fun setVolume(v: Float) { calls += "vol:$v" }
    override fun setRate(r: Float) { calls += "rate:$r" }
    override fun setVideoSizeLimit(width: Int, height: Int) { calls += "video:${width}x$height" }
    override fun selectAudio(id: Int) { calls += "audio:$id"; tracks = tracks.map { if (it.kind == TrackKind.AUDIO) it.copy(selected = it.id == id) else it } }
    override fun selectSubtitle(id: Int) { calls += "sub:$id"; tracks = tracks.map { if (it.kind == TrackKind.TEXT) it.copy(selected = it.id == id) else it } }
    override fun setAudioDelayMs(ms: Long) {}
    override fun setSubtitleDelayMs(ms: Long) {}
    override fun probe(url: String, timeoutMs: Long): List<EngineTrack> = tracks
}

object PlayerFacadeChecks {
    private var failures = 0
    private fun check(name: String, ok: Boolean) { if (!ok) { failures++; System.err.println("FAIL: $name") } }
    private fun <T> eq(name: String, a: T, b: T) = check("$name (expected $b, got $a)", a == b)

    private class Rec : Player.Listener {
        val states = ArrayList<Int>(); val playing = ArrayList<Boolean>(); val errors = ArrayList<PlaybackException>(); var tracksEvents = 0; val seeks = ArrayList<Long>()
        override fun onPlaybackStateChanged(playbackState: Int) { states += playbackState }
        override fun onIsPlayingChanged(isPlaying: Boolean) { playing += isPlaying }
        override fun onPlayerError(error: PlaybackException) { errors += error }
        override fun onTracksChanged(tracks: Tracks) { tracksEvents++ }
        override fun onPositionDiscontinuity(oldPosition: Player.PositionInfo, newPosition: Player.PositionInfo, reason: Int) { seeks += newPosition.positionMs }
    }

    private var now = 1_000_000L
    private fun setup(): Triple<ExoPlayer, FakeEngine, Rec> {
        ExoPlayer.dispatcher = { it.run() }
        now = 1_000_000L
        ExoPlayer.clock = { now }
        val e = FakeEngine()
        EngineFactory.create = { e }
        val p = ExoPlayer.Builder(android.content.Context::class.java.let { litestream.desktop.DesktopContext(java.io.File("/tmp/jt/pf"), java.io.File("/tmp/jt/pfc")) }).build()
        val r = Rec(); p.addListener(r)
        return Triple(p, e, r)
    }

    private fun item(u: String = "http://x/live.ts") = MediaItem.fromUri(u)

    fun runAll(): Int {
        failures = 0
        startAndPlay(); staleBuffering(); staleEvents(); startPaused(); position(); httpError(); liveClosed(); vodNearEnd(); ended(); tracks(); videoLimit(); retry(); liveDefaultPosition(); release(); speedAndVolume(); subtitles()
        return failures
    }

    private fun startAndPlay() {
        val (p, e, r) = setup()
        eq("idle at start", p.playbackState, Player.STATE_IDLE)
        p.setMediaItem(item(), 0); p.prepare()
        eq("buffering after prepare", p.playbackState, Player.STATE_BUFFERING)
        eq("opened url", e.lastOpen?.first, "http://x/live.ts")
        e.l!!.onBuffering(10f); eq("still buffering", p.playbackState, Player.STATE_BUFFERING)
        e.l!!.onPlaying()
        eq("ready after playing", p.playbackState, Player.STATE_READY)
        check("isPlaying", p.isPlaying)
        eq("state events", r.states, listOf(Player.STATE_BUFFERING, Player.STATE_READY))
        eq("playing events", r.playing, listOf(true))
        e.l!!.onBuffering(40f); eq("rebuffer", p.playbackState, Player.STATE_BUFFERING); check("not playing while buffering", !p.isPlaying)
        e.l!!.onBuffering(100f); eq("recovered", p.playbackState, Player.STATE_READY)
        eq("live duration unset", p.duration, C.TIME_UNSET); check("live", p.isCurrentMediaItemLive)
    }

    private fun staleBuffering() {
        val (p, e, _) = setup()
        p.setMediaItem(item(), 0); p.prepare()
        e.l!!.onBuffering(25f)
        e.l!!.onTimeChanged(0)
        eq("no progress keeps buffering", p.playbackState, Player.STATE_BUFFERING)
        e.l!!.onTimeChanged(1000)
        eq("real progress clears stale buffering", p.playbackState, Player.STATE_READY)
        p.pause()
        e.l!!.onBuffering(20f); e.l!!.onTimeChanged(2000)
        check("paused progress does not claim playback", !p.isPlaying)
    }

    private fun staleEvents() {
        val (p, e, r) = setup()
        p.setMediaItem(item(), 0); p.prepare()
        val queue = mutableListOf<Runnable>()
        ExoPlayer.dispatcher = { queue += it }
        e.l!!.onError(EngineError(EngineError.Kind.NETWORK))
        e.l!!.onTimeChanged(90_000)
        p.setMediaItem(item("http://x/new.ts"), 0); p.prepare()
        queue.forEach { it.run() }
        eq("old error ignored", r.errors.size, 0)
        eq("new channel starts at zero", p.currentPosition, 0L)
        ExoPlayer.dispatcher = { it.run() }
        p.release()
    }

    private fun startPaused() {
        val (p, e, _) = setup()
        p.playWhenReady = false
        p.setMediaItem(item(), 0); p.prepare()
        e.l!!.onPlaying()
        check("engine paused after start", e.calls.contains("pause"))
        eq("ready but not playing", p.playbackState to p.isPlaying, Player.STATE_READY to false)
        p.playWhenReady = true
        check("engine resumed", e.calls.last() == "play")
    }

    private fun position() {
        val (p, e, _) = setup()
        p.setMediaItem(item("http://x/film.mkv"), 5_000); p.prepare()
        eq("start position before playing", p.currentPosition, 5_000L)
        e.l!!.onPlaying(); e.isSeekable = true; e.lengthMs = 600_000
        e.l!!.onSeekableChanged(true); e.l!!.onLengthChanged(600_000)
        e.l!!.onTimeChanged(5_000); now += 2_000
        eq("interpolated position", p.currentPosition, 7_000L)
        eq("duration", p.duration, 600_000L)
        p.pause(); now += 5_000
        val frozen = p.currentPosition
        now += 5_000; eq("paused position is stable", p.currentPosition, frozen)
        p.play(); e.l!!.onTimeChanged(20_000)
        p.seekTo(100_000)
        eq("seek position", p.currentPosition, 100_000L); check("engine seek", e.calls.contains("seek:100000"))
        p.seekTo(9_000_000); check("seek clamped to length", e.calls.contains("seek:600000"))
    }

    private fun httpError() {
        val (p, e, r) = setup()
        p.setMediaItem(item(), 0); p.prepare()
        e.l!!.onError(EngineError(EngineError.Kind.HTTP, "404", 404))
        eq("idle after error", p.playbackState, Player.STATE_IDLE)
        eq("one error", r.errors.size, 1)
        eq("error code", r.errors[0].errorCode, PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS)
        check("cause is InvalidResponseCodeException", (r.errors[0].cause as? HttpDataSource.InvalidResponseCodeException)?.responseCode == 404)
        check("playerError kept", p.playerError != null)
        eq("code name", r.errors[0].errorCodeName, "ERROR_CODE_IO_BAD_HTTP_STATUS")
        val c = e.calls.count { it == "stop" }; e.l!!.onStopped(); eq("late stop event ignored", r.errors.size, 1)
        check("engine stopped once", c == 1)
    }

    private fun liveClosed() {
        val (p, e, r) = setup()
        p.setMediaItem(item(), 0); p.prepare(); e.l!!.onPlaying()
        now += 5_000   // the stream ran for a while before the server closed it
        e.l!!.onStopped()
        eq("live stop is a connection error", r.errors.singleOrNull()?.errorCode, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED)
        eq("idle", p.playbackState, Player.STATE_IDLE)
    }

    private fun vodNearEnd() {
        val (p, e, r) = setup()
        p.setMediaItem(item("http://x/f.mp4"), 0); p.prepare(); e.l!!.onPlaying()
        e.l!!.onSeekableChanged(true); e.l!!.onLengthChanged(100_000); e.l!!.onTimeChanged(99_000)
        now += 5_000
        e.l!!.onStopped()
        eq("near the end counts as ended", p.playbackState, Player.STATE_ENDED); eq("no error", r.errors.size, 0)
    }

    private fun ended() {
        val (p, e, r) = setup()
        p.setMediaItem(item("http://x/f.mp4"), 0); p.prepare(); e.l!!.onPlaying()
        e.l!!.onSeekableChanged(true); e.l!!.onLengthChanged(100_000)
        e.l!!.onEnded()
        eq("ended", p.playbackState, Player.STATE_ENDED); check("not playing when ended", !p.isPlaying)
        p.seekTo(0)
        eq("seek after the end restarts", p.playbackState, Player.STATE_BUFFERING)
        eq("film reopened", e.calls.count { it == "open" }, 2)
        eq("seek event", r.seeks, listOf(0L))
    }

    private fun tracks() {
        val (p, e, r) = setup()
        e.tracks = listOf(
            EngineTrack(1, TrackKind.VIDEO, null, null, "video/hevc", width = 3840, height = 2160, frameRate = 50f, selected = true, colorTransfer = 6),
            EngineTrack(2, TrackKind.AUDIO, "Deutsch", "de", "audio/ac3", channels = 6, sampleRate = 48000, selected = true),
            EngineTrack(3, TrackKind.AUDIO, "English", "en", "audio/mp4a-latm", channels = 2, sampleRate = 48000),
            EngineTrack(4, TrackKind.TEXT, "English", "eng", "application/x-subrip"),
        )
        p.setMediaItem(item(), 0); p.prepare(); e.l!!.onPlaying(); e.l!!.onTracksChanged()
        eq("track groups", p.currentTracks.groups.size, 4)
        val audio = p.currentTracks.groups.filter { it.type == C.TRACK_TYPE_AUDIO }
        eq("two audio groups", audio.size, 2)
        check("german selected", audio[0].isSelected && audio[0].isTrackSelected(0) && !audio[1].isSelected)
        check("format passes through", audio[0].getTrackFormat(0).let { it.channelCount == 6 && it.sampleMimeType == "audio/ac3" && it.language == "de" })
        eq("videoFormat size", p.videoFormat?.height, 2160); eq("hdr transfer", p.videoFormat?.colorInfo?.colorTransfer, C.COLOR_TRANSFER_ST2084)
        eq("audioFormat", p.audioFormat?.channelCount, 6)
        check("params are DefaultTrackSelector.Parameters", p.trackSelectionParameters is DefaultTrackSelector.Parameters)
        check("cast works", (p.trackSelectionParameters as? DefaultTrackSelector.Parameters)?.buildUpon()?.setConstrainAudioChannelCountToDeviceCapabilities(false)?.build() != null)
        // text is off by default
        check("text off by default", e.tracks.none { it.kind == TrackKind.TEXT && it.selected })
        // preferred audio language english
        p.trackSelectionParameters = p.trackSelectionParameters.buildUpon().setPreferredAudioLanguages("en").build()
        check("english audio chosen", e.calls.contains("audio:3"))
        // preferred text language (3-letter vs 2-letter)
        p.trackSelectionParameters = p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false).setPreferredTextLanguages("en").build()
        check("subtitle chosen by language (eng ~ en)", e.calls.contains("sub:4"))
        // switch off
        p.trackSelectionParameters = p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(C.TRACK_TYPE_TEXT, true).build()
        check("subtitles off", e.calls.last() == "sub:-1"); check("disabledTrackTypes", p.trackSelectionParameters.disabledTrackTypes.contains(C.TRACK_TYPE_TEXT))
        // VLC reports "ger" (ISO 639-2/B) while the app asks for "de"
        e.tracks = e.tracks.map { if (it.id == 2) it.copy(language = "ger", selected = false) else if (it.kind == TrackKind.AUDIO) it.copy(selected = true) else it }
        p.trackSelectionParameters = p.trackSelectionParameters.buildUpon().setPreferredAudioLanguages("de").build()
        check("de matches ger", e.calls.last() == "audio:2")
        e.l!!.onTracksChanged()
        // explicit override back to German
        val de = p.currentTracks.groups.first { it.type == C.TRACK_TYPE_AUDIO && it.getTrackFormat(0).language == "ger" }
        p.trackSelectionParameters = p.trackSelectionParameters.buildUpon().setOverrideForType(TrackSelectionOverride(de.mediaTrackGroup, 0)).build()
        check("overrides is keyed by track group (PlayerScreen: overrides.keys.none { it.type == video })",
            p.trackSelectionParameters.overrides.keys.none { it.type == C.TRACK_TYPE_VIDEO } && p.trackSelectionParameters.overrides.keys.any { it.type == C.TRACK_TYPE_AUDIO })
        check("override selects german", e.calls.last() == "audio:2" || e.calls.takeLast(2).contains("audio:2"))
        check("tracks changed was reported", r.tracksEvents >= 1)
    }

    private fun retry() {
        val (p, e, _) = setup()
        p.setMediaItem(item("http://x/film.mkv"), 0); p.prepare(); e.l!!.onPlaying()
        e.l!!.onSeekableChanged(true); e.l!!.onLengthChanged(500_000); e.l!!.onTimeChanged(42_000)
        e.l!!.onError(EngineError(EngineError.Kind.NETWORK, "reset"))
        eq("idle", p.playbackState, Player.STATE_IDLE)
        p.stop(); p.prepare()
        eq("reopened at the last position", e.lastOpen?.second, 42_000L)
        eq("buffering again", p.playbackState, Player.STATE_BUFFERING)
        p.setMediaItem(item("http://x/other.mkv"), 7_000); p.prepare()
        eq("new item at its start", e.lastOpen?.second to e.lastOpen?.first, 7_000L to "http://x/other.mkv")
    }

    private fun videoLimit() {
        val (p, e, _) = setup()
        p.trackSelectionParameters = p.trackSelectionParameters.buildUpon().setMaxVideoSize(960, 540).build()
        p.setMediaItem(item(), 0); p.prepare()
        check("video limit reaches engine", e.calls.contains("video:960x540"))
    }

    private fun liveDefaultPosition() {
        val (p, e, _) = setup()
        p.setMediaItem(item(), 0); p.prepare(); e.l!!.onPlaying()
        val opens = e.calls.count { it == "open" }
        p.seekToDefaultPosition()
        eq("live: re-open for the live edge", e.calls.count { it == "open" }, opens + 1)
        e.l!!.onStopped()   // the stop we caused must not become an error
        eq("no error from own stop", p.playerError, null)
    }

    private fun release() {
        val (p, e, r) = setup()
        p.setMediaItem(item(), 0); p.prepare()
        p.release()
        check("engine released", e.calls.contains("release"))
        e.l?.onPlaying(); e.l?.onError(EngineError(EngineError.Kind.NETWORK))
        eq("no events after release", r.states, listOf(Player.STATE_BUFFERING)); eq("no errors after release", r.errors.size, 0)
    }

    private fun speedAndVolume() {
        val (p, e, _) = setup()
        p.volume = 0f; check("volume", e.calls.contains("vol:0.0"))
        p.setMediaItem(item("http://x/film.mkv"), 0); p.prepare(); e.l!!.onPlaying(); e.l!!.onTimeChanged(10_000)
        p.setPlaybackSpeed(2f); check("rate", e.calls.contains("rate:2.0"))
        now += 1_000; eq("position runs at 2x", p.currentPosition, 12_000L)
    }

    private fun subtitles() {
        val (p, e, _) = setup()
        val cfg = MediaItem.SubtitleConfiguration.Builder(Uri.parse("file:///tmp/a.srt")).setMimeType("application/x-subrip").setLanguage("de").setLabel("x").setSelectionFlags(C.SELECTION_FLAG_DEFAULT).build()
        val it = MediaItem.Builder().setUri("http://x/f.mkv").setSubtitleConfigurations(listOf(cfg)).build()
        p.setMediaItem(it, 0); p.prepare()
        eq("subtitle file handed to the engine", e.lastOpen?.third?.subtitleUris, listOf("file:///tmp/a.srt"))
        val up = it.buildUpon().setSubtitleConfigurations(emptyList()).build()
        eq("buildUpon keeps uri", up.localConfiguration?.uri.toString(), "http://x/f.mkv")
    }
}
