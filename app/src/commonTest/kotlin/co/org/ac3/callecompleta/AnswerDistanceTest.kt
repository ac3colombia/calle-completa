package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.geometry.ElementPointGeometry
import de.westnordost.streetcomplete.data.osm.geometry.ElementPolylinesGeometry
import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AnswerDistanceTest {
    @Test fun `near is the default`() {
        assertEquals(AnswerDistance.NEAR, AnswerDistance.DEFAULT)
        assertEquals(AnswerDistance.NEAR, AnswerDistance.of(null))
        assertEquals(AnswerDistance.NEAR, AnswerDistance.of("something else"))
        assertEquals(AnswerDistance.NEAR, AnswerDistance.of("NEAR"))
        assertEquals(AnswerDistance.MEDIUM, AnswerDistance.of("MEDIUM"))
        assertEquals(AnswerDistance.ANY, AnswerDistance.of("ANY"))
    }

    @Test fun `stepping through the levels goes through all three and starts again`() {
        assertEquals(AnswerDistance.MEDIUM, AnswerDistance.NEAR.next)
        assertEquals(AnswerDistance.ANY, AnswerDistance.MEDIUM.next)
        assertEquals(AnswerDistance.NEAR, AnswerDistance.ANY.next)
    }

    @Test fun `any distance always allows, also without a position`() {
        assertTrue(isCloseEnoughToAnswer(AnswerDistance.ANY, 5000.0, null))
        assertTrue(isCloseEnoughToAnswer(AnswerDistance.ANY, null, null))
    }

    @Test fun `a limited level does not allow without a position`() {
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.NEAR, null, 5f))
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.MEDIUM, null, null))
    }

    @Test fun `near allows up to 30 m and medium up to 100 m`() {
        assertTrue(isCloseEnoughToAnswer(AnswerDistance.NEAR, 30.0, null))
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.NEAR, 31.0, null))
        assertTrue(isCloseEnoughToAnswer(AnswerDistance.MEDIUM, 100.0, null))
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.MEDIUM, 101.0, null))
    }

    @Test fun `the imprecision of the position counts in favour of the user`() {
        assertTrue(isCloseEnoughToAnswer(AnswerDistance.NEAR, 40.0, 10f))
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.NEAR, 41.0, 10f))
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.NEAR, 31.0, Float.NaN))
        assertFalse(isCloseEnoughToAnswer(AnswerDistance.NEAR, 31.0, -5f))
    }

    @Test fun `distance to a point`() {
        val d = distanceToGeometry(LatLon(4.6, -74.08), ElementPointGeometry(LatLon(4.601, -74.08)))
        assertEquals(111.0, d, 1.0)
    }

    @Test fun `distance to a line is to its nearest part, not to its center`() {
        val line = listOf(LatLon(4.6, -74.08), LatLon(4.6, -74.07))
        val geometry = ElementPolylinesGeometry(listOf(line), LatLon(4.6, -74.075))
        val d = distanceToGeometry(LatLon(4.6001, -74.0799), geometry)
        assertEquals(11.0, d, 1.0)
    }
}
