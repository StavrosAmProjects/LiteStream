package android.speech

import android.content.Context

object SpeechRecognizer {
    /** No system speech recognition on the desktop; the microphone button stays hidden. */
    @JvmStatic fun isRecognitionAvailable(@Suppress("UNUSED_PARAMETER") c: Context): Boolean = false
}

object RecognizerIntent {
    const val ACTION_RECOGNIZE_SPEECH = "android.speech.action.RECOGNIZE_SPEECH"
    const val EXTRA_LANGUAGE_MODEL = "android.speech.extra.LANGUAGE_MODEL"
    const val LANGUAGE_MODEL_WEB_SEARCH = "web_search"
    const val EXTRA_LANGUAGE = "android.speech.extra.LANGUAGE"
    const val EXTRA_PROMPT = "android.speech.extra.PROMPT"
    const val EXTRA_MAX_RESULTS = "android.speech.extra.MAX_RESULTS"
    const val EXTRA_RESULTS = "android.speech.extra.RESULTS"
}
