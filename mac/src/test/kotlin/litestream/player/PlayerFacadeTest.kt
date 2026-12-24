package litestream.player

import org.junit.Assert.assertEquals
import org.junit.Test

class PlayerFacadeTest {
    @Test fun facadeBehavesLikeExoPlayer() = assertEquals("failed player checks (see stderr)", 0, PlayerFacadeChecks.runAll())
}
