package com.ipvio.stream

import android.util.Base64
import java.io.File
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * Encrypts small texts (e.g. playlist addresses with login data) with a key from the
 * a key file. The key never leaves the device. Without a keystore (some boxes) encrypt() returns null,
 * and the app then stores plain text as before – so nothing is ever lost.
 */
object Secrets {
    /** True once a value had to be stored as plain text because the keystore is unavailable. */
    @Volatile var plainFallback = false

    private const val ALIAS = "ipvio_secrets_v1"
    private const val PREFIX = "v1:"

    /** 256-bit AES key in the app's data folder (owner-only permissions). */
    @Synchronized
    private fun key(): SecretKey? = try {
        val f = File(litestream.desktop.DesktopApp.context.filesDir, ".secret_key")
        val path = f.toPath()
        val permissions = java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")
        val bytes = if (java.nio.file.Files.exists(path, java.nio.file.LinkOption.NOFOLLOW_LINKS)) {
            require(java.nio.file.Files.isRegularFile(path, java.nio.file.LinkOption.NOFOLLOW_LINKS) && f.length() == 32L)
            java.nio.file.Files.setPosixFilePermissions(path, permissions)
            f.readBytes()
        } else {
            val k = ByteArray(32).also { SecureRandom().nextBytes(it) }
            f.parentFile?.mkdirs()
            java.nio.file.Files.createFile(path, java.nio.file.attribute.PosixFilePermissions.asFileAttribute(permissions))
            java.nio.file.Files.write(path, k)
            k
        }
        SecretKeySpec(bytes, "AES")
    } catch (e: Exception) {
        null
    }

    fun encrypt(plain: String): String? = try {
        val k = key() ?: run { plainFallback = true; return null }
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.ENCRYPT_MODE, k)
        val ct = c.doFinal(plain.toByteArray(Charsets.UTF_8))
        PREFIX + Base64.encodeToString(c.iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(ct, Base64.NO_WRAP)
    } catch (e: Exception) {
        null
    }

    fun decrypt(token: String): String? = try {
        if (!token.startsWith(PREFIX)) null
        else {
            val parts = token.removePrefix(PREFIX).split(":")
            val k = key() ?: return null
            val iv = Base64.decode(parts[0], Base64.NO_WRAP)
            val ct = Base64.decode(parts[1], Base64.NO_WRAP)
            val c = Cipher.getInstance("AES/GCM/NoPadding")
            c.init(Cipher.DECRYPT_MODE, k, GCMParameterSpec(128, iv))
            String(c.doFinal(ct), Charsets.UTF_8)
        }
    } catch (e: Exception) {
        null
    }
}
