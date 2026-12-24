package androidx.media3.ui

import android.content.Context
import android.view.View
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.media3.common.Player

/** The state of the video area. The AndroidView shim draws the player's frames for it. */
class PlayerView(@Suppress("UNUSED_PARAMETER") ctx: Context) : View() {
    var player: Player? by mutableStateOf(null)
    var useController: Boolean = false
    var resizeMode: Int by mutableStateOf(AspectRatioFrameLayout.RESIZE_MODE_FIT)
    val subtitleView: SubtitleView? = SubtitleView()

    fun setShowBuffering(@Suppress("UNUSED_PARAMETER") mode: Int) {}

    companion object { const val SHOW_BUFFERING_NEVER = 0 }
}
