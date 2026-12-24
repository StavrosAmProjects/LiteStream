package com.ipvio.stream

/** Buttons that can be shown or hidden in the Live TV controls. */
object PlayerButtonsLogic {
    const val BACKLIVE = "backlive"
    const val REC = "rec"
    const val FROMSTART = "fromstart"
    const val ARCHIVE = "archive"
    const val FAV = "fav"
    const val TRACKS = "tracks"
    const val QUALITY = "quality"
    const val SCORE = "score"
    const val ASPECT = "aspect"
    const val SECOND = "second"
    const val EXTERNAL = "external"

    val ALL = listOf(BACKLIVE, REC, FROMSTART, ARCHIVE, FAV, TRACKS, QUALITY, SCORE, ASPECT, SECOND, EXTERNAL)
    val DEFAULT = ALL

    fun decode(stored: String?): List<String> =
        if (stored == null) DEFAULT else stored.split(',').map(String::trim).filter { it in ALL }.distinct()

    fun encode(list: List<String>): String = list.filter { it in ALL }.distinct().joinToString(",")
    fun toggle(list: List<String>, id: String): List<String> = when {
        id !in ALL -> list
        id in list -> list - id
        else -> ALL.filter { it == id || it in list }
    }
}
