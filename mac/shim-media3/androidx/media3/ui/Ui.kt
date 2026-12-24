package androidx.media3.ui

class CaptionStyleCompat(
    @JvmField val foregroundColor: Int, @JvmField val backgroundColor: Int, @JvmField val windowColor: Int,
    @JvmField val edgeType: Int, @JvmField val edgeColor: Int, @JvmField val typeface: Any?,
) {
    companion object {
        const val EDGE_TYPE_NONE = 0
        const val EDGE_TYPE_OUTLINE = 1
        const val EDGE_TYPE_DROP_SHADOW = 2
    }
}

/** Holds the caption style; with VLC the subtitles are drawn into the video itself using these values. */
class SubtitleView {
    @Volatile var style: CaptionStyleCompat? = null
        private set
    @Volatile var fractionalTextSize: Float = DEFAULT_TEXT_SIZE_FRACTION
        private set

    fun setApplyEmbeddedStyles(@Suppress("UNUSED_PARAMETER") b: Boolean) {}
    fun setApplyEmbeddedFontSizes(@Suppress("UNUSED_PARAMETER") b: Boolean) {}
    fun setStyle(s: CaptionStyleCompat) { style = s }
    fun setFractionalTextSize(f: Float) { fractionalTextSize = f }

    companion object { const val DEFAULT_TEXT_SIZE_FRACTION = 0.0533f }
}

object AspectRatioFrameLayout {
    const val RESIZE_MODE_FIT = 0
    const val RESIZE_MODE_FIXED_WIDTH = 1
    const val RESIZE_MODE_FIXED_HEIGHT = 2
    const val RESIZE_MODE_FILL = 3
    const val RESIZE_MODE_ZOOM = 4
}
