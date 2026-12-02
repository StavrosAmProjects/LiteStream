package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer

class PlaylistCacheTmdbTest {
    private fun item(tmdb: Int) = Item(
        id = "movie-1", kind = Kind.MOVIE, title = "Film", year = 2024, url = "https://example.test/movie.mp4",
        logo = null, group = "Movies", tmdb = tmdb
    )

    @Test fun versionSixKeepsProviderTmdbId() {
        val out = ByteArrayOutputStream()
        PlaylistCacheIO.write(out, "https://example.test/list", listOf(item(1234)), emptyList(), emptyMap())
        val result = PlaylistCacheIO.read(ByteArrayInputStream(out.toByteArray()), "https://example.test/list", emptySet())
        assertNotNull(result)
        assertEquals(1234, result!!.items.single().tmdb)
    }

    @Test fun versionFiveCacheStillReadsWithUnknownTmdbId() {
        val out = ByteArrayOutputStream()
        PlaylistCacheIO.write(out, "https://example.test/list", listOf(item(1234)), emptyList(), emptyMap())
        val versionSix = out.toByteArray()
        val versionFive = versionSix.copyOf(versionSix.size - Int.SIZE_BYTES)
        ByteBuffer.wrap(versionFive).putInt(5)
        val result = PlaylistCacheIO.read(ByteArrayInputStream(versionFive), "https://example.test/list", emptySet())
        assertNotNull(result)
        assertEquals(0, result!!.items.single().tmdb)
    }
}
