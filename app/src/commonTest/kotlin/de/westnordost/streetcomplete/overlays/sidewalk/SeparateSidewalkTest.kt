package de.westnordost.streetcomplete.overlays.sidewalk

import de.westnordost.streetcomplete.testutils.node
import de.westnordost.streetcomplete.testutils.way
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SeparateSidewalkTest {
    @Test fun `a footway tagged as sidewalk is a separately mapped sidewalk`() {
        assertTrue(way(tags = mapOf("highway" to "footway", "footway" to "sidewalk")).isSeparatelyMappedSidewalk())
    }

    @Test fun `other footways are not`() {
        assertFalse(way(tags = mapOf("highway" to "footway")).isSeparatelyMappedSidewalk())
        assertFalse(way(tags = mapOf("highway" to "footway", "footway" to "crossing")).isSeparatelyMappedSidewalk())
        assertFalse(way(tags = mapOf("highway" to "path", "footway" to "sidewalk")).isSeparatelyMappedSidewalk())
    }

    @Test fun `roads with a sidewalk tag are not`() {
        assertFalse(way(tags = mapOf("highway" to "residential", "sidewalk" to "both")).isSeparatelyMappedSidewalk())
    }

    @Test fun `areas and nodes are not`() {
        assertFalse(way(tags = mapOf("highway" to "footway", "footway" to "sidewalk", "area" to "yes")).isSeparatelyMappedSidewalk())
        assertFalse(node(tags = mapOf("highway" to "footway", "footway" to "sidewalk")).isSeparatelyMappedSidewalk())
    }
}
