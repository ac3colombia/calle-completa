package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryAdd
import de.westnordost.streetcomplete.quests.answerApplied
import de.westnordost.streetcomplete.testutils.TestMapDataWithGeometry
import de.westnordost.streetcomplete.testutils.node
import de.westnordost.streetcomplete.testutils.p
import de.westnordost.streetcomplete.testutils.way
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AddRaisedCrossingTest {
    private val questType = AddRaisedCrossing()

    private fun applicableCount(
        crossingTags: Map<String, String>,
        roadTags: Map<String, String> = mapOf("highway" to "residential"),
    ): Int {
        val mapData = TestMapDataWithGeometry(listOf(
            node(1, p(0.0, -1.0)),
            node(2, p(0.0, 0.0), tags = crossingTags),
            node(3, p(0.0, +1.0)),
            node(4, p(-1.0, 0.0)),
            node(5, p(+1.0, 0.0)),
            way(1, nodes = listOf(1, 2, 3), tags = roadTags),
            way(2, nodes = listOf(4, 2, 5), tags = mapOf("highway" to "footway", "footway" to "crossing")),
        ))
        return questType.getApplicableElements(mapData).toList().size
    }

    @Test fun `applicable to crossing also when the sidewalk is mapped separately`() {
        assertEquals(1, applicableCount(mapOf("highway" to "crossing")))
    }

    @Test fun `not applicable if traffic calming is already tagged`() {
        assertEquals(0, applicableCount(mapOf("highway" to "crossing", "traffic_calming" to "table")))
        assertEquals(0, applicableCount(mapOf("highway" to "crossing", "traffic_calming" to "no")))
    }

    @Test fun `not applicable to continuous sidewalks and crossings not for pedestrians`() {
        assertEquals(0, applicableCount(mapOf("highway" to "crossing", "crossing:continuous" to "yes")))
        assertEquals(0, applicableCount(mapOf("highway" to "crossing", "foot" to "no")))
    }

    @Test fun `not applicable to nodes that are not crossings`() {
        assertEquals(0, applicableCount(mapOf("highway" to "traffic_signals")))
    }

    @Test fun `not applicable on private roads and driveways`() {
        val crossing = mapOf("highway" to "crossing")
        assertEquals(0, applicableCount(crossing, mapOf("highway" to "residential", "access" to "private")))
        assertEquals(0, applicableCount(crossing, mapOf("highway" to "service", "service" to "driveway")))
    }

    @Test fun `yes tags a table`() {
        assertEquals(
            setOf(StringMapEntryAdd("traffic_calming", "table")),
            questType.answerApplied(true)
        )
    }

    @Test fun `no changes nothing`() {
        assertTrue(questType.answerApplied(false).isEmpty())
    }
}
