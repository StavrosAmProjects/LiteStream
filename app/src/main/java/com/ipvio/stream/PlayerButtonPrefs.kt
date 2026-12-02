package com.ipvio.stream

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** Per-profile visibility choices for the Live TV player controls. */
object PlayerButtonPrefs {
    var live by mutableStateOf(PlayerButtonsLogic.DEFAULT)
        private set
    private var loadedProfile = -1
    private fun prefs(c: Context) = Profiles.sp(c, "ipvio_playerbtns")

    fun init(c: Context) {
        if (loadedProfile == Profiles.active) return
        loadedProfile = Profiles.active
        live = PlayerButtonsLogic.decode(prefs(c).getString("live", null))
    }

    fun set(c: Context, list: List<String>) {
        init(c)
        live = list
        prefs(c).edit().putString("live", PlayerButtonsLogic.encode(list)).apply()
    }

    fun label(id: String): String = when (id) {
        PlayerButtonsLogic.BACKLIVE -> "Return to live"
        PlayerButtonsLogic.REC -> "Record"
        PlayerButtonsLogic.FROMSTART -> "Start from beginning"
        PlayerButtonsLogic.ARCHIVE -> "Catch-up archive"
        PlayerButtonsLogic.FAV -> "Favourites and lists"
        PlayerButtonsLogic.TRACKS -> "Audio and subtitles"
        PlayerButtonsLogic.QUALITY -> "Stream quality"
        PlayerButtonsLogic.SCORE -> "Score overlay"
        PlayerButtonsLogic.ASPECT -> "Picture format"
        PlayerButtonsLogic.SECOND -> "Second picture"
        PlayerButtonsLogic.EXTERNAL -> "Open externally"
        else -> id
    }
}

@Composable
internal fun PlayerButtonsSection(ctx: Context) {
    PlayerButtonPrefs.init(ctx)
    SectionTitle("Live TV player buttons")
    Hint("Hide controls you do not use. Channel list, guide, and playback settings stay available.")
    PlayerButtonsLogic.ALL.forEach { id ->
        ToggleRow(PlayerButtonPrefs.label(id), null, id in PlayerButtonPrefs.live) {
            PlayerButtonPrefs.set(ctx, PlayerButtonsLogic.toggle(PlayerButtonPrefs.live, id))
        }
    }
}
