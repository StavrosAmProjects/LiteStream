package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Test

class PlayerButtonsLogicTest {
    @Test fun brokenAndDuplicateIdsAreIgnored() {
        assertEquals(listOf(PlayerButtonsLogic.REC), PlayerButtonsLogic.decode("rec,unknown,rec"))
        assertEquals(PlayerButtonsLogic.DEFAULT, PlayerButtonsLogic.decode(null))
    }

    @Test fun toggleHidesAndRestoresAButton() {
        val hidden = PlayerButtonsLogic.toggle(PlayerButtonsLogic.DEFAULT, PlayerButtonsLogic.REC)
        assertEquals(false, PlayerButtonsLogic.REC in hidden)
        assertEquals(PlayerButtonsLogic.DEFAULT, PlayerButtonsLogic.toggle(hidden, PlayerButtonsLogic.REC))
    }
}
