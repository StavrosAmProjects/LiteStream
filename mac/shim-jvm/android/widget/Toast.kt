package android.widget

import android.content.Context

/** Toasts go to [listener] (the UI shows them as an overlay); without a listener they are logged. */
class Toast private constructor(private val text: String) {
    fun show() { val l = listener; if (l != null) l(text) else System.err.println("TOAST: $text") }
    fun cancel() {}

    companion object {
        const val LENGTH_SHORT = 0
        const val LENGTH_LONG = 1
        @Volatile @JvmStatic var listener: ((String) -> Unit)? = null
        @JvmStatic fun makeText(@Suppress("UNUSED_PARAMETER") c: Context?, text: CharSequence?, @Suppress("UNUSED_PARAMETER") duration: Int) = Toast(text?.toString().orEmpty())
    }
}
