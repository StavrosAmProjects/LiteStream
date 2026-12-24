package androidx.compose.ui.res

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.Painter
import com.ipvio.stream.R

/** painterResource(R.drawable.x): the PNG is on the classpath because ../app/src/main/res is a resource directory. */
@Composable
fun painterResource(id: Int): Painter {
    val path = R.pathOf(id)
    return remember(path) { BitmapPainter(useResource(path, ::loadImageBitmap)) }
}
