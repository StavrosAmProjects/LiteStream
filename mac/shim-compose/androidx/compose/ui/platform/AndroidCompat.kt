package androidx.compose.ui.platform

import android.content.Context
import android.content.res.Configuration
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import litestream.desktop.DesktopApp

/** `LocalContext.current` on the desktop: the one DesktopContext. */
object LocalContext {
    val current: Context @Composable get() = DesktopApp.ui
}

/** `LocalConfiguration.current.screenWidthDp/screenHeightDp` from the window size. */
object LocalConfiguration {
    val current: Configuration
        @Composable get() {
            val size = LocalWindowInfo.current.containerSize
            val density = LocalDensity.current.density
            return remember(size, density) {
                Configuration().also {
                    it.screenWidthDp = (size.width / density).toInt()
                    it.screenHeightDp = (size.height / density).toInt()
                }
            }
        }
}

object LocalView {
    private val view = View()
    val current: View @Composable get() = view
}
