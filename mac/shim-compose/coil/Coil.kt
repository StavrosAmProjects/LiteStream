package coil

import android.content.Context

/** `Coil.imageLoader(ctx).memoryCache?.clear()` (Mem.kt). */
object Coil {
    fun imageLoader(@Suppress("UNUSED_PARAMETER") c: Context): coil3.ImageLoader = coil3.SingletonImageLoader.get(coil3.PlatformContext.INSTANCE)
}
