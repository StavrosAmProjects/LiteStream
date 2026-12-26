package litestream.desktop

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asComposeImageBitmap
import litestream.player.EngineError
import litestream.player.EngineListener
import litestream.player.EngineTrack
import litestream.player.OpenOptions
import litestream.player.PlayerEngine
import litestream.player.TrackKind
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.ImageInfo
import uk.co.caprica.vlcj.factory.MediaPlayerFactory
import uk.co.caprica.vlcj.factory.discovery.NativeDiscovery
import uk.co.caprica.vlcj.media.Media
import uk.co.caprica.vlcj.media.MediaEventAdapter
import uk.co.caprica.vlcj.media.MediaParsedStatus
import uk.co.caprica.vlcj.media.TrackType
import uk.co.caprica.vlcj.player.base.MediaPlayer
import uk.co.caprica.vlcj.player.base.MediaPlayerEventAdapter
import uk.co.caprica.vlcj.player.embedded.EmbeddedMediaPlayer
import uk.co.caprica.vlcj.player.embedded.videosurface.CallbackVideoSurface
import uk.co.caprica.vlcj.player.embedded.videosurface.VideoSurfaceAdapters
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormat
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormatCallback
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.RenderCallback
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.format.RV32BufferFormat
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.nio.ByteBuffer
import javax.swing.SwingUtilities

/**
 * [PlayerEngine] on libVLC (through vlcj 4.8, which needs VLC 3.x installed: brew install --cask vlc).
 *
 * Contract the player layer relies on:
 *  - callbacks are made on VLC threads and never after [release];
 *  - after [stop] or a new [open], "stopped" events of the replaced media are dropped until the new media is opening;
 *  - an error is classified by asking the server (HTTP status, refused, timeout), because VLC itself only says "error".
 */
class VlcEngine : PlayerEngine, FrameEngine {

    companion object {
        /** Looks for VLC once. */
        val available: Boolean by lazy { runCatching { NativeDiscovery().discover() }.getOrDefault(false) }

        /** One factory for all players (the main player, the second stream, the probe). */
        private val factory: MediaPlayerFactory by lazy {
            MediaPlayerFactory("--no-video-title-show", "--no-snapshot-preview", "--no-osd", "--quiet", "--no-stats", "--no-metadata-network-access")
        }

        /** Longest side of the frames handed to Compose; VLC scales to this, which keeps 4K streams smooth. */
        private const val MAX_W = 2560
        private const val MAX_H = 1440

        /** Overridable so the app's own HTTP client (DNS, certificates, backup hosts) can classify errors. Returns the HTTP status or -1. */
        @Volatile var statusProbe: (String) -> Int = { url -> defaultProbe(url) }

        private fun defaultProbe(url: String): Int {
            if (!url.startsWith("http", true)) return -1
            var connection: HttpURLConnection? = null
            return try {
                val c = URL(url).openConnection() as HttpURLConnection
                connection = c
                c.connectTimeout = 6_000; c.readTimeout = 6_000; c.instanceFollowRedirects = true
                c.setRequestProperty("Range", "bytes=0-0")
                c.requestMethod = "GET"
                val code = c.responseCode
                runCatching { c.inputStream.close() }
                code
            } catch (e: SocketTimeoutException) { -2 } catch (e: Exception) { -3 }
            finally { connection?.disconnect() }
        }
    }

    private val frameState = mutableStateOf<ImageBitmap?>(null)
    override val frame: State<ImageBitmap?> get() = frameState

    private val mp: EmbeddedMediaPlayer = factory.mediaPlayers().newEmbeddedMediaPlayer()
    @Volatile private var listener: EngineListener? = null
    @Volatile private var released = false
    @Volatile private var generation = 0L
    private val errorPending = java.util.concurrent.atomic.AtomicBoolean(false)
    private val framePending = java.util.concurrent.atomic.AtomicBoolean(false)
    @Volatile private var dropStopped = false
    @Volatile private var url: String = ""
    @Volatile private var length = 0L
    @Volatile private var seekable = false
    @Volatile private var lastTime = 0L
    @Volatile private var lastBuffer = 100f
    @Volatile private var maxVideoWidth = MAX_W
    @Volatile private var maxVideoHeight = MAX_H

    // ---- video frames -> Compose ----
    private var bitmap: Bitmap? = null
    private var info: ImageInfo? = null
    private var bytes: ByteArray = ByteArray(0)

    private val bufferFormat = object : BufferFormatCallback {
        override fun getBufferFormat(sourceWidth: Int, sourceHeight: Int): BufferFormat {
            var w = sourceWidth; var h = sourceHeight
            val limitW = maxVideoWidth.coerceAtMost(MAX_W)
            val limitH = maxVideoHeight.coerceAtMost(MAX_H)
            val s = minOf(1.0, limitW.toDouble() / w, limitH.toDouble() / h)
            if (s < 1.0) { w = (w * s).toInt() and 1.inv(); h = (h * s).toInt() and 1.inv() }
            info = ImageInfo(w, h, ColorType.BGRA_8888, ColorAlphaType.PREMUL)
            // Compose wraps the bitmap itself; the previous frame may still be drawing.
            bitmap = Bitmap().also { it.allocPixels(info!!) }
            bytes = ByteArray(w * h * 4)
            listener?.onVideoSize(sourceWidth, sourceHeight)
            return RV32BufferFormat(w, h)
        }
        override fun allocatedBuffers(buffers: Array<ByteBuffer>) {}
    }

    private val render = RenderCallback { _, nativeBuffers, format ->
        val b = bitmap ?: return@RenderCallback
        val i = info ?: return@RenderCallback
        if (released || !framePending.compareAndSet(false, true)) return@RenderCallback
        val token = generation
        try {
            val buf = nativeBuffers[0]
            buf.rewind()
            val n = minOf(bytes.size, buf.remaining())
            buf.get(bytes, 0, n)
            b.installPixels(i, bytes, format.pitches[0])
            val img = b.asComposeImageBitmap()
            SwingUtilities.invokeLater {
                try { if (!released && token == generation) frameState.value = img }
                finally { framePending.set(false) }
            }
        } catch (e: Exception) {
            framePending.set(false)
        }
    }

    init {
        mp.videoSurface().set(CallbackVideoSurface(bufferFormat, render, true, VideoSurfaceAdapters.getVideoSurfaceAdapter()))
        mp.events().addMediaPlayerEventListener(object : MediaPlayerEventAdapter() {
            override fun opening(m: MediaPlayer) { dropStopped = false; emit { it.onOpening() } }
            override fun buffering(m: MediaPlayer, newCache: Float) { lastBuffer = newCache; emit { it.onBuffering(newCache) } }
            override fun playing(m: MediaPlayer) {
                emit { it.onPlaying() }
            }
            override fun paused(m: MediaPlayer) = emit { it.onPaused() }
            override fun stopped(m: MediaPlayer) { if (!dropStopped) emit { it.onStopped() } }
            override fun finished(m: MediaPlayer) { dropStopped = true; emit { it.onEnded() } }
            override fun error(m: MediaPlayer) { classifyError() }
            override fun timeChanged(m: MediaPlayer, newTime: Long) { lastTime = newTime; emit { it.onTimeChanged(newTime) } }
            override fun lengthChanged(m: MediaPlayer, newLength: Long) { length = newLength; emit { it.onLengthChanged(newLength) } }
            override fun seekableChanged(m: MediaPlayer, newSeekable: Int) { seekable = newSeekable != 0; emit { it.onSeekableChanged(seekable) } }
            override fun elementaryStreamAdded(m: MediaPlayer, type: TrackType, id: Int) = emit { it.onTracksChanged() }
            override fun elementaryStreamSelected(m: MediaPlayer, type: TrackType, id: Int) = emit { it.onTracksChanged() }
        })
    }

    private inline fun emit(crossinline f: (EngineListener) -> Unit) { if (!released) listener?.let { f(it) } }

    private fun classifyError() {
        val u = url
        if (released || !errorPending.compareAndSet(false, true)) return
        val token = generation
        dropStopped = true
        Thread({
            val st = runCatching { statusProbe(u) }.getOrDefault(-3)
            val e = when {
                st >= 400 -> EngineError(EngineError.Kind.HTTP, "HTTP $st", st)
                st == -2 -> EngineError(EngineError.Kind.TIMEOUT, "Connection timed out")
                st == -3 -> EngineError(EngineError.Kind.NETWORK, "Connection failed")
                else -> EngineError(EngineError.Kind.FORMAT, "The stream cannot be played")
            }
            SwingUtilities.invokeLater {
                if (!released && token == generation) {
                    errorPending.set(false)
                    emit { it.onError(e) }
                }
            }
        }, "vlc-error").apply { isDaemon = true }.start()
    }

    override fun setListener(l: EngineListener?) { listener = l }

    override fun open(url: String, startMs: Long, options: OpenOptions) {
        if (released) return
        generation++; errorPending.set(false); frameState.value = null
        this.url = url; length = 0; seekable = false; lastTime = startMs; lastBuffer = 0f
        dropStopped = true   // the replaced media's "stopped" must not reach the player
        val opts = ArrayList<String>()
        opts += ":network-caching=${options.cachingMs}"
        opts += ":live-caching=${options.cachingMs}"
        opts += ":http-reconnect"
        options.httpHeaders["User-Agent"]?.let { opts += ":http-user-agent=$it" }
        options.httpHeaders["Referer"]?.let { opts += ":http-referrer=$it" }
        if (startMs > 0) opts += ":start-time=${startMs / 1000.0}"
        options.subtitleUris.firstOrNull()?.let { opts += ":sub-file=${java.net.URI(it).path}" }
        mp.media().play(url, *opts.toTypedArray())
    }

    override fun play() { if (!released) mp.controls().play() }
    override fun pause() { if (!released && mp.status().isPlaying) mp.controls().setPause(true) }
    override fun stop() { generation++; errorPending.set(false); dropStopped = true; if (!released) mp.controls().stop() }

    override fun release() {
        if (released) return
        released = true
        generation++
        listener = null
        frameState.value = null
        Thread({
            runCatching { mp.controls().stop() }
            runCatching { mp.release() }
            bitmap = null; info = null; bytes = ByteArray(0)
        }, "vlc-release").start()
    }

    override fun seekTo(ms: Long) { if (!released) mp.controls().setTime(ms) }
    override fun setVolume(v: Float) { if (!released) mp.audio().setVolume((v.coerceIn(0f, 1f) * 100).toInt()) }
    override fun setRate(r: Float) { if (!released) mp.controls().setRate(r) }
    override fun setVideoSizeLimit(width: Int, height: Int) {
        maxVideoWidth = width.coerceAtLeast(1)
        maxVideoHeight = height.coerceAtLeast(1)
    }
    override fun selectAudio(id: Int) { if (!released) mp.audio().setTrack(id) }
    override fun selectSubtitle(id: Int) { if (!released) mp.subpictures().setTrack(id) }
    override fun setAudioDelayMs(ms: Long) { if (!released) mp.audio().setDelay(ms * 1000) }
    override fun setSubtitleDelayMs(ms: Long) { if (!released) mp.subpictures().setDelay(ms * 1000) }

    override val timeMs: Long get() = lastTime
    override val lengthMs: Long get() = length
    override val isSeekable: Boolean get() = seekable
    override val bufferedAheadMs: Long get() = if (lastBuffer >= 100f) 2_000 else 0

    override val tracks: List<EngineTrack>
        get() {
            if (released) return emptyList()
            val out = ArrayList<EngineTrack>()
            runCatching {
                val i = mp.media().info() ?: return@runCatching
                val vt = i.videoTracks()
                vt.forEachIndexed { n, t ->
                    out += EngineTrack(
                        id = t.id(), kind = TrackKind.VIDEO, name = null, language = null, mime = mimeOf(t.codecName(), true),
                        width = t.width(), height = t.height(),
                        frameRate = if (t.frameRateBase() > 0) t.frameRate().toFloat() / t.frameRateBase() else -1f,
                        bitrate = t.bitRate(), selected = n == 0,
                    )
                }
                val curAudio = mp.audio().track()
                val audioInfo = i.audioTracks()
                mp.audio().trackDescriptions().filter { it.id() >= 0 }.forEachIndexed { n, d ->
                    val a = audioInfo.getOrNull(n)
                    out += EngineTrack(
                        id = d.id(), kind = TrackKind.AUDIO, name = d.description(), language = a?.language(), mime = mimeOf(a?.codecName(), false),
                        channels = a?.channels() ?: -1, sampleRate = a?.rate() ?: -1, bitrate = a?.bitRate() ?: -1, selected = d.id() == curAudio,
                    )
                }
                val curSub = mp.subpictures().track()
                val subInfo = i.textTracks()
                mp.subpictures().trackDescriptions().filter { it.id() >= 0 }.forEachIndexed { n, d ->
                    val s = subInfo.getOrNull(n)
                    out += EngineTrack(id = d.id(), kind = TrackKind.TEXT, name = d.description(), language = s?.language(), mime = "application/x-subrip", selected = d.id() == curSub)
                }
            }
            return out
        }

    override fun probe(url: String, timeoutMs: Long): List<EngineTrack> {
        val media = factory.media().newMedia(url, ":no-video", ":no-audio") ?: return emptyList()
        val done = java.util.concurrent.CountDownLatch(1)
        val parsed = java.util.concurrent.atomic.AtomicBoolean(false)
        media.events().addMediaEventListener(object : MediaEventAdapter() {
            override fun mediaParsedChanged(m: Media, newStatus: MediaParsedStatus) { parsed.set(newStatus == MediaParsedStatus.DONE); done.countDown() }
        })
        try {
            if (!media.parsing().parse(timeoutMs.toInt())) return emptyList()
            if (!done.await(timeoutMs + 2_000, java.util.concurrent.TimeUnit.MILLISECONDS) || !parsed.get()) return emptyList()
            val i = media.info()
            val out = ArrayList<EngineTrack>()
            i.videoTracks().forEach { t -> out += EngineTrack(t.id(), TrackKind.VIDEO, null, null, mimeOf(t.codecName(), true), t.codecName(), t.width(), t.height()) }
            i.audioTracks().forEach { t -> out += EngineTrack(t.id(), TrackKind.AUDIO, null, t.language(), mimeOf(t.codecName(), false), t.codecName(), channels = t.channels(), sampleRate = t.rate()) }
            return out
        } finally { runCatching { media.release() } }
    }

    private fun mimeOf(codec: String?, video: Boolean): String? {
        val c = codec?.lowercase() ?: return null
        return when {
            c.contains("hevc") || c.contains("h265") -> "video/hevc"
            c.contains("h264") || c.contains("avc") -> "video/avc"
            c.contains("av1") || c.contains("av01") -> "video/av01"
            c.contains("vp9") -> "video/x-vnd.on2.vp9"
            c.contains("mpeg-2") || c.contains("mpeg2") || c.contains("mp2v") -> "video/mpeg2"
            c.contains("e-ac") || c.contains("eac3") || c.contains("ec-3") -> "audio/eac3"
            c.contains("ac3") || c.contains("a/52") -> "audio/ac3"
            c.contains("dts") -> "audio/vnd.dts"
            c.contains("truehd") || c.contains("mlp") -> "audio/true-hd"
            c.contains("aac") || c.contains("mp4a") -> "audio/mp4a-latm"
            c.contains("opus") -> "audio/opus"
            c.contains("flac") -> "audio/flac"
            c.contains("mp3") || c.contains("mpga") || c.contains("mpeg audio") -> "audio/mpeg"
            else -> if (video) "video/$c" else "audio/$c"
        }
    }
}
