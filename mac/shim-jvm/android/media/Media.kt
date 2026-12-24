package android.media

class AudioManager {
    /** Raises or lowers the Mac's output volume by one step (6 %). */
    fun adjustStreamVolume(@Suppress("UNUSED_PARAMETER") stream: Int, direction: Int, @Suppress("UNUSED_PARAMETER") flags: Int) {
        if (!System.getProperty("os.name").orEmpty().lowercase().contains("mac")) return
        val delta = if (direction > 0) 6 else if (direction < 0) -6 else 0
        if (delta == 0) return
        val script = "set v to (output volume of (get volume settings)) + ($delta)\nif v > 100 then set v to 100\nif v < 0 then set v to 0\nset volume output volume v"
        Thread { runCatching { ProcessBuilder("osascript", "-e", script).redirectErrorStream(true).start().waitFor() } }.apply { isDaemon = true }.start()
    }

    companion object {
        const val STREAM_MUSIC = 3
        const val ADJUST_LOWER = -1
        const val ADJUST_RAISE = 1
        const val FLAG_SHOW_UI = 1
    }
}

/** Desktop decoders: macOS decodes HEVC (up to 8K) in hardware through VideoToolbox, which libVLC uses. */
class MediaCodecInfo(val name: String, val isEncoder: Boolean, val supportedTypes: Array<String>, val isHardwareAccelerated: Boolean) {
    class VideoCapabilities { fun isSizeSupported(w: Int, h: Int) = w <= 8192 && h <= 4320 }
    class CodecCapabilities { val videoCapabilities: VideoCapabilities? = VideoCapabilities() }
    fun getCapabilitiesForType(@Suppress("UNUSED_PARAMETER") type: String) = CodecCapabilities()
}

class MediaCodecList(@Suppress("UNUSED_PARAMETER") kind: Int) {
    val codecInfos: Array<MediaCodecInfo> = arrayOf(
        MediaCodecInfo("videotoolbox.hevc", false, arrayOf("video/hevc"), true),
        MediaCodecInfo("videotoolbox.avc", false, arrayOf("video/avc"), true),
    )
    companion object { const val REGULAR_CODECS = 0 }
}
