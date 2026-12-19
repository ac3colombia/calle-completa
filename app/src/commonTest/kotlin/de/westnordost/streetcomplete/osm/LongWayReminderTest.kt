package de.westnordost.streetcomplete.osm

import de.westnordost.streetcomplete.data.osm.geometry.ElementPointGeometry
import de.westnordost.streetcomplete.data.osm.geometry.ElementPolylinesGeometry
import de.westnordost.streetcomplete.testutils.node
import de.westnordost.streetcomplete.testutils.p
import de.westnordost.streetcomplete.testutils.way
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LongWayReminderTest {
    // one degree of latitude is about 111 km, so 0.001 is about 111 m
    private fun line(lengthInDegrees: Double) = ElementPolylinesGeometry(
        listOf(listOf(p(0.0, 0.0), p(lengthInDegrees, 0.0))),
        p(lengthInDegrees / 2, 0.0)
    )

    private val street = way(nodes = listOf(1, 2), tags = mapOf("highway" to "residential"))

    @Test fun `reminds on a way longer than 150 m`() {
        assertTrue(shouldRemindToSplitWay(street, line(0.002)))
    }

    @Test fun `does not remind on a way shorter than 150 m`() {
        assertFalse(shouldRemindToSplitWay(street, line(0.001)))
    }

    @Test fun `does not remind on a node`() {
        assertFalse(shouldRemindToSplitWay(node(), ElementPointGeometry(p())))
    }

    @Test fun `does not remind on a way that cannot be split`() {
        val roundabout = way(
            nodes = listOf(1, 2, 3, 1),
            tags = mapOf("highway" to "residential", "junction" to "roundabout")
        )
        assertFalse(shouldRemindToSplitWay(roundabout, line(0.002)))
    }

    @Test fun `does not remind without geometry`() {
        assertFalse(shouldRemindToSplitWay(street, null))
    }
}
