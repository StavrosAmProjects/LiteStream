package androidx.activity.result.contract

import android.content.Intent
import android.net.Uri
import androidx.activity.result.ActivityResult
import java.awt.FileDialog
import java.awt.Frame
import java.io.File
import javax.swing.SwingUtilities

abstract class ActivityResultContract<I, O> {
    /** Runs the interaction and delivers the result on the UI thread. */
    abstract fun run(input: I, onResult: (O) -> Unit)
}

object ActivityResultContracts {
    /** Open-file dialog (Finder). The result is a file: URI. */
    class OpenDocument : ActivityResultContract<Array<String>, Uri?>() {
        override fun run(input: Array<String>, onResult: (Uri?) -> Unit) = SwingUtilities.invokeLater {
            val d = FileDialog(null as Frame?, "Open", FileDialog.LOAD)
            d.isVisible = true
            onResult(d.file?.let { Uri.fromFile(File(d.directory, it)) })
        }
    }

    /** Save-file dialog. The input is the suggested file name. */
    class CreateDocument(@Suppress("UNUSED_PARAMETER") mimeType: String) : ActivityResultContract<String, Uri?>() {
        override fun run(input: String, onResult: (Uri?) -> Unit) = SwingUtilities.invokeLater {
            val d = FileDialog(null as Frame?, "Save", FileDialog.SAVE)
            d.file = input
            d.isVisible = true
            onResult(d.file?.let { Uri.fromFile(File(d.directory, it)) })
        }
    }

    /** Desktop apps need no runtime permissions. */
    class RequestPermission : ActivityResultContract<String, Boolean>() {
        override fun run(input: String, onResult: (Boolean) -> Unit) = SwingUtilities.invokeLater { onResult(true) }
    }

    class StartActivityForResult : ActivityResultContract<Intent, ActivityResult>() {
        override fun run(input: Intent, onResult: (ActivityResult) -> Unit) = SwingUtilities.invokeLater { onResult(ActivityResult(0, null)) }
    }
}
