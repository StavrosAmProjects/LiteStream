package android.content

class ClipData private constructor(private val items: List<Item>) {
    class Item(val text: CharSequence?)
    fun getItemAt(i: Int): Item = items[i]
    val itemCount: Int get() = items.size
    companion object { @JvmStatic fun newPlainText(@Suppress("UNUSED_PARAMETER") label: CharSequence?, text: CharSequence?) = ClipData(listOf(Item(text))) }
}

class ClipboardManager {
    val primaryClip: ClipData?
        get() = runCatching {
            val cb = java.awt.Toolkit.getDefaultToolkit().systemClipboard
            if (!cb.isDataFlavorAvailable(java.awt.datatransfer.DataFlavor.stringFlavor)) null
            else ClipData.newPlainText(null, cb.getData(java.awt.datatransfer.DataFlavor.stringFlavor) as? String)
        }.getOrNull()

    fun setPrimaryClip(clip: ClipData) {
        runCatching {
            val s = clip.takeIf { it.itemCount > 0 }?.getItemAt(0)?.text?.toString() ?: return@runCatching
            java.awt.Toolkit.getDefaultToolkit().systemClipboard.setContents(java.awt.datatransfer.StringSelection(s), null)
        }
    }
}
