package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import de.westnordost.streetcomplete.util.math.distanceTo
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SplitAtUserPositionTest {
    // a way of about 111 m along the equator
    private val way = listOf(LatLon(0.0, 0.0), LatLon(0.0, 0.001))

    @Test fun `no position, no suggestion`() {
        assertNull(getSplitPositionNearUser(null, way))
    }

    @Test fun `user next to the way gets the nearest point on it`() {
        // about 11 m north of the middle of the way
        val result = getSplitPositionNearUser(LatLon(0.0001, 0.0005), way)
        assertNotNull(result)
        assertTrue(result.distanceTo(LatLon(0.0, 0.0005)) < 0.5)
    }

    @Test fun `user far from the way gets no suggestion`() {
        // about 111 m north of the way
        assertNull(getSplitPositionNearUser(LatLon(0.001, 0.0005), way))
    }

    @Test fun `degenerate way gets no suggestion`() {
        assertNull(getSplitPositionNearUser(LatLon(0.0, 0.0), listOf(LatLon(0.0, 0.0))))
    }
}
