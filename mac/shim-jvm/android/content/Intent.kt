package android.content

import android.net.Uri

class ComponentName(val packageName: String, val className: String)

open class Intent() {
    private var _action: String? = null
    private var _data: Uri? = null
    private var _type: String? = null
    private var _flags: Int = 0
    private var _package: String? = null
    private val _extras = LinkedHashMap<String, Any?>()
    var componentClass: Class<*>? = null
        private set

    constructor(action: String?) : this() { _action = action }
    constructor(action: String?, uri: Uri?) : this() { _action = action; _data = uri }
    constructor(@Suppress("UNUSED_PARAMETER") c: Context, cls: Class<*>) : this() { componentClass = cls }

    val action: String? get() = _action
    val data: Uri? get() = _data
    val type: String? get() = _type
    val flags: Int get() = _flags
    val `package`: String? get() = _package
    val extras: Map<String, Any?> get() = _extras

    fun setAction(a: String?): Intent { _action = a; return this }
    fun setData(u: Uri?): Intent { _data = u; return this }
    fun setType(t: String?): Intent { _type = t; return this }
    fun setDataAndType(u: Uri?, t: String?): Intent { _data = u; _type = t; return this }
    fun setPackage(p: String?): Intent { _package = p; return this }
    fun setClass(@Suppress("UNUSED_PARAMETER") c: Context, cls: Class<*>): Intent { componentClass = cls; return this }
    fun resolveActivity(@Suppress("UNUSED_PARAMETER") pm: android.content.pm.PackageManager): ComponentName? = null
    fun setFlags(f: Int): Intent { _flags = f; return this }
    fun addFlags(f: Int): Intent { _flags = _flags or f; return this }
    fun putExtra(name: String, value: Any?): Intent { _extras[name] = value; return this }
    fun hasExtra(name: String): Boolean = _extras.containsKey(name)
    fun getStringExtra(name: String): String? = _extras[name] as? String
    fun getIntExtra(name: String, def: Int): Int = (_extras[name] as? Int) ?: def
    fun getLongExtra(name: String, def: Long): Long = (_extras[name] as? Long) ?: def
    @Suppress("UNCHECKED_CAST") fun <T> getParcelableExtra(name: String): T? = _extras[name] as? T
    @Suppress("UNCHECKED_CAST") fun getStringArrayListExtra(name: String): ArrayList<String>? = (_extras[name] as? List<String>)?.let { ArrayList(it) }
    fun getBooleanExtra(name: String, def: Boolean): Boolean = (_extras[name] as? Boolean) ?: def

    companion object {
        const val ACTION_VIEW = "android.intent.action.VIEW"
        const val ACTION_MAIN = "android.intent.action.MAIN"
        const val ACTION_BOOT_COMPLETED = "android.intent.action.BOOT_COMPLETED"
        const val FLAG_GRANT_READ_URI_PERMISSION = 0x1
        const val FLAG_ACTIVITY_NEW_TASK = 0x10000000
        const val FLAG_ACTIVITY_CLEAR_TOP = 0x04000000
        const val FLAG_ACTIVITY_SINGLE_TOP = 0x20000000
        const val FLAG_ACTIVITY_CLEAR_TASK = 0x00008000
        const val FLAG_ACTIVITY_NO_USER_ACTION = 0x00040000
        @JvmStatic fun createChooser(target: Intent, @Suppress("UNUSED_PARAMETER") title: CharSequence?): Intent = target
    }
}

