package android.content.pm

open class PackageManager {
    class NameNotFoundException(message: String? = null) : Exception(message)

    open fun getPackageInfo(packageName: String, flags: Int): PackageInfo = throw NameNotFoundException(packageName)
    open fun getPackageArchiveInfo(path: String, flags: Int): PackageInfo? = null
    open fun getLaunchIntentForPackage(packageName: String): android.content.Intent? = null
    open fun canRequestPackageInstalls(): Boolean = false
    open fun hasSystemFeature(name: String): Boolean = false

    companion object {
        const val PERMISSION_GRANTED = 0
        const val PERMISSION_DENIED = -1
        const val GET_SIGNATURES = 0x40
        const val GET_SIGNING_CERTIFICATES = 0x08000000
        const val FEATURE_TOUCHSCREEN = "android.hardware.touchscreen"
        const val FEATURE_LEANBACK = "android.software.leanback"
    }
}

class Signature(private val bytes: ByteArray) { fun toByteArray(): ByteArray = bytes.copyOf() }

class SigningInfo {
    val apkContentsSigners: Array<Signature>? = emptyArray()
    val signingCertificateHistory: Array<Signature>? = emptyArray()
    fun hasMultipleSigners(): Boolean = false
}

class PackageInfo {
    @JvmField var packageName: String? = null
    @JvmField var versionName: String? = null
    @JvmField var versionCode: Int = 0
    @JvmField var longVersionCode: Long = 0
    @JvmField var firstInstallTime: Long = 0
    @JvmField var lastUpdateTime: Long = 0
    @JvmField var signatures: Array<Signature>? = null
    @JvmField var signingInfo: SigningInfo? = null
}

object ServiceInfo {
    const val FOREGROUND_SERVICE_TYPE_DATA_SYNC = 1
}

object ActivityInfo {
    const val SCREEN_ORIENTATION_UNSPECIFIED = -1
    const val SCREEN_ORIENTATION_LANDSCAPE = 0
    const val SCREEN_ORIENTATION_SENSOR_LANDSCAPE = 6
}
