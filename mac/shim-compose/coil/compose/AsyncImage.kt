package coil.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale

/** Coil 2's call shape on top of Coil 3 (the multiplatform version). */
@Composable
fun AsyncImage(
    model: Any?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: Float = 1f,
    colorFilter: ColorFilter? = null,
) {
    coil3.compose.AsyncImage(
        model = model, contentDescription = contentDescription, modifier = modifier,
        alignment = alignment, contentScale = contentScale, alpha = alpha, colorFilter = colorFilter,
    )
}
