package androidx.compose.ui.text.font

import com.ipvio.stream.R

/** Android's system-font lookup. The desktop build uses the bundled Inter at the requested weight. */
class DeviceFontFamilyName(val name: String)

fun Font(familyName: DeviceFontFamilyName, weight: FontWeight = FontWeight.Normal, style: FontStyle = FontStyle.Normal): Font {
    val id = when {
        weight.weight >= 800 -> R.font.inter_extrabold
        weight.weight >= 700 -> R.font.inter_bold
        weight.weight >= 600 -> R.font.inter_semibold
        weight.weight >= 500 -> R.font.inter_medium
        else -> R.font.inter_regular
    }
    return Font(id, weight, style)
}
