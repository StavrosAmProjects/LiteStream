package com.ipvio.stream

/** The resource ids the app uses; each maps to a classpath path (res/ is a resource directory of the desktop build). */
object R {
    object drawable { const val ic_brand_mark = 1 }
    object font {
        const val outfit_regular = 101; const val outfit_bold = 102
        const val inter_regular = 111; const val inter_medium = 112; const val inter_semibold = 113
        const val inter_bold = 114; const val inter_extrabold = 115
    }

    fun pathOf(id: Int): String = when (id) {
        drawable.ic_brand_mark -> "drawable/ic_brand_mark.png"
        font.outfit_regular -> "font/outfit_regular.ttf"; font.outfit_bold -> "font/outfit_bold.ttf"
        font.inter_regular -> "font/inter_regular.otf"; font.inter_medium -> "font/inter_medium.otf"
        font.inter_semibold -> "font/inter_semibold.otf"; font.inter_bold -> "font/inter_bold.otf"
        font.inter_extrabold -> "font/inter_extrabold.otf"
        else -> throw IllegalArgumentException("Unknown resource id $id")
    }
}
