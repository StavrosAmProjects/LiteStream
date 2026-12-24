package androidx.core.content

import android.content.Context
import android.net.Uri
import java.io.File

object ContextCompat {
    @JvmStatic fun checkSelfPermission(c: Context, permission: String): Int = c.checkSelfPermission(permission)
}

object FileProvider {
    @JvmStatic fun getUriForFile(@Suppress("UNUSED_PARAMETER") c: Context, @Suppress("UNUSED_PARAMETER") authority: String, file: File): Uri = Uri.fromFile(file)
}
