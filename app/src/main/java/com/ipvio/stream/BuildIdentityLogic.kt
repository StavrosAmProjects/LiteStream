package com.ipvio.stream

internal const val BUILD_DISPLAY_NAME = "Litestream.Future"

internal fun buildDisplayVersion(versionName: String?): String =
    "$BUILD_DISPLAY_NAME · ${versionName?.takeIf { it.isNotBlank() } ?: "?"}"
