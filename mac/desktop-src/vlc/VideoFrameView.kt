package litestream.desktop

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView

/** An engine that renders its video into a Compose image. */
interface FrameEngine { val frame: State<ImageBitmap?> }

/** Draws the current video frame of [view].player inside the available space (fit, zoom or stretch). */
@Composable
fun VideoFrameView(view: PlayerView, modifier: Modifier) {
    val engine = (view.player as? ExoPlayer)?.engineForUi as? FrameEngine
    val frame: ImageBitmap? = engine?.frame?.value
    val mode = view.resizeMode
    Canvas(modifier.background(Color.Black)) {
        val img = frame ?: return@Canvas
        val cw = size.width; val ch = size.height
        val fw = img.width.toFloat(); val fh = img.height.toFloat()
        if (cw <= 0f || ch <= 0f || fw <= 0f || fh <= 0f) return@Canvas
        val dst: Size; val off: Offset
        when (mode) {
            AspectRatioFrameLayout.RESIZE_MODE_FILL -> { dst = Size(cw, ch); off = Offset.Zero }
            AspectRatioFrameLayout.RESIZE_MODE_ZOOM -> {
                val s = maxOf(cw / fw, ch / fh); dst = Size(fw * s, fh * s); off = Offset((cw - dst.width) / 2f, (ch - dst.height) / 2f)
            }
            else -> {
                val s = minOf(cw / fw, ch / fh); dst = Size(fw * s, fh * s); off = Offset((cw - dst.width) / 2f, (ch - dst.height) / 2f)
            }
        }
        clipRect {
            drawImage(
                img, srcOffset = IntOffset.Zero, srcSize = IntSize(img.width, img.height),
                dstOffset = IntOffset(off.x.toInt(), off.y.toInt()), dstSize = IntSize(dst.width.toInt().coerceAtLeast(1), dst.height.toInt().coerceAtLeast(1)),
                filterQuality = FilterQuality.Low,
            )
        }
    }
}
