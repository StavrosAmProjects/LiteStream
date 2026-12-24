package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Test

class BuildIdentityLogicTest {
    @Test
    fun includesFutureNameAndNumericVersion() {
        assertEquals("Litestream.Future · 0.1.0", buildDisplayVersion("0.1.0"))
    }

    @Test
    fun showsFallbackWhenVersionIsMissing() {
        assertEquals("Litestream.Future · ?", buildDisplayVersion(null))
        assertEquals("Litestream.Future · ?", buildDisplayVersion(" "))
    }
}
