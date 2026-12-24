package androidx.compose.ui.text.font

import com.ipvio.stream.R

/** Font(R.font.x, weight): loads res/font/x.(otf|ttf) from the classpath. */
fun Font(resId: Int, weight: FontWeight = FontWeight.Normal, style: FontStyle = FontStyle.Normal): Font =
    androidx.compose.ui.text.platform.Font(resource = R.pathOf(resId), weight = weight, style = style)
