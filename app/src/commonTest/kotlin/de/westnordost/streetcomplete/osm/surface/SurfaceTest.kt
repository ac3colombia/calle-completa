package de.westnordost.streetcomplete.osm.surface

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SurfaceTest {

    @Test
    fun `getSelectableValuesForWays includes laterite for valid country codes`() {
        val surfaces = Surface.getSelectableValuesForWays("IN")
        assertTrue(surfaces.contains(Surface.LATERITE), "LATERITE should be present for India (IN)")
    }

    @Test
    fun `getSelectableValuesForWays excludes laterite for non-laterite country codes`() {
        val surfaces = Surface.getSelectableValuesForWays("DE")
        assertFalse(surfaces.contains(Surface.LATERITE), "LATERITE should NOT be present for Germany (DE)")
    }

    @Test
    fun `getSelectableValuesForWays excludes laterite when country code is null`() {
        val surfaces = Surface.getSelectableValuesForWays(null)
        assertFalse(surfaces.contains(Surface.LATERITE), "LATERITE should NOT be present for null country code")
    }

    @Test
    fun `getSelectableValuesForSidewalks starts with the surfaces common on sidewalks`() {
        assertEquals(
            listOf(
                Surface.CONCRETE, Surface.PAVING_STONES, Surface.ASPHALT, Surface.SETT,
                Surface.UNHEWN_COBBLESTONE, Surface.COMPACTED, Surface.DIRT, Surface.GRASS
            ),
            Surface.getSelectableValuesForSidewalks("CO").take(8)
        )
    }

    @Test
    fun `getSelectableValuesForSidewalks offers the same values as for ways`() {
        for (country in listOf("CO", "DE", null)) {
            val ways = Surface.getSelectableValuesForWays(country)
            val sidewalks = Surface.getSelectableValuesForSidewalks(country)
            assertEquals(ways.size, sidewalks.size)
            assertEquals(ways.toSet(), sidewalks.toSet())
        }
    }
}
