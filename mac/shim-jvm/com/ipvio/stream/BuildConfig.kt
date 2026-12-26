package com.ipvio.stream

/** Stand-in for the Android-generated BuildConfig. Optional API keys come from environment variables, like secrets.properties on Android. */
object BuildConfig {
    @JvmField val DEBUG: Boolean = System.getProperty("litestream.debug") == "true"
    const val VERSION_NAME: String = "1.0.10"
    const val VERSION_CODE: Int = 10
    @JvmField val TMDB_KEY: String = env("TMDB_KEY")
    @JvmField val OMDB_KEY: String = env("OMDB_KEY")
    @JvmField val GOOGLE_CLIENT_ID: String = env("GOOGLE_CLIENT_ID")
    @JvmField val GOOGLE_CLIENT_SECRET: String = env("GOOGLE_CLIENT_SECRET")

    private fun env(n: String): String = (System.getenv(n) ?: "").trim()
}
