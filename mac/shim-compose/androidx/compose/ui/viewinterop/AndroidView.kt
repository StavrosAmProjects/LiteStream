package androidx.compose.ui.viewinterop

import android.content.Context
import android.view.View
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.media3.ui.PlayerView
import litestream.desktop.VideoFrameView

/**
 * Android's AndroidView for the one kind of view LiteStream embeds: the player's video area.
 * Anything else is an empty box (there are no Android views on the desktop).
 */
@Composable
fun <T : View> AndroidView(factory: (Context) -> T, modifier: Modifier = Modifier, update: (T) -> Unit = {}) {
    val ctx: Context = LocalContext.current
    val view = remember { factory(ctx) }
    SideEffect { update(view) }
    if (view is PlayerView) VideoFrameView(view, modifier) else Box(modifier)
}
