package com.ipvio.stream

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import android.os.Handler
import android.os.Looper

/**
 * Small error log for the diagnostics area. Deliberately stores ONLY short messages:
 * no addresses, no user names, no passwords.
 */
object Diag {
    var history by mutableStateOf<List<Pair<Long, String>>>(emptyList())
        private set
    private val main by lazy { Handler(Looper.getMainLooper()) }
    fun note(message: String) {
        val at = System.currentTimeMillis()
        main.post { history = (history + (at to message.take(160))).takeLast(300) }
    }
    var lastError by mutableStateOf<String?>(null)
    var lastErrorAt by mutableLongStateOf(0L)
    var errorCount by mutableLongStateOf(0L)

    fun report(msg: String) {
        note(msg)
        lastError = msg.take(160)
        lastErrorAt = System.currentTimeMillis()
        errorCount++
    }
}
