package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Test

class PlaylistPriorityLogicTest {
    @Test fun rankedStartupReturnsToFirstWithoutChangingLegacyStartup() {
        assertEquals(0, PlaylistPriorityLogic.startupIndex(true, 2, 3))
        assertEquals(2, PlaylistPriorityLogic.startupIndex(false, 2, 3))
    }

    @Test fun secondariesFollowRankAndExcludeUnselectedSources() {
        assertEquals(listOf(1, 2), PlaylistPriorityLogic.secondaryIndices(3, 0) { true })
        assertEquals(listOf(2), PlaylistPriorityLogic.secondaryIndices(3, 0) { it == 2 })
        assertEquals(emptyList<Int>(), PlaylistPriorityLogic.secondaryIndices(3, 0) { false })
    }
}
