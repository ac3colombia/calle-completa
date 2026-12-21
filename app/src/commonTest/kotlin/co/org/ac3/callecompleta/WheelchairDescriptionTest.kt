package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapChangesBuilder
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryAdd
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryDelete
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryModify
import kotlin.test.Test
import kotlin.test.assertEquals

class WheelchairDescriptionTest {
    @Test fun `key suffixes for Colombia`() {
        assertEquals(listOf(":es", ":en", ""), getWheelchairDescriptionKeySuffixes(listOf("es")))
    }

    @Test fun `key suffixes have no duplicates`() {
        assertEquals(listOf(":en", ":fr", ""), getWheelchairDescriptionKeySuffixes(listOf("en", "fr")))
    }

    @Test fun `null changes nothing`() {
        val tags = StringMapChangesBuilder(mapOf("wheelchair:description" to "x"))
        tags.applyWheelchairDescriptions(null)
        assertEquals(setOf(), tags.create().changes.toSet())
    }

    @Test fun `adds, modifies and removes descriptions`() {
        val tags = StringMapChangesBuilder(mapOf(
            "wheelchair:description:en" to "old",
            "wheelchair:description" to "gone",
        ))
        tags.applyWheelchairDescriptions(mapOf(
            ":es" to " Rampa por la entrada lateral ",
            ":en" to "Ramp at the side entrance",
            "" to " ",
        ))
        assertEquals(
            setOf(
                StringMapEntryAdd("wheelchair:description:es", "Rampa por la entrada lateral"),
                StringMapEntryModify("wheelchair:description:en", "old", "Ramp at the side entrance"),
                StringMapEntryDelete("wheelchair:description", "gone"),
            ),
            tags.create().changes.toSet()
        )
    }

    @Test fun `blank description of missing tag changes nothing`() {
        val tags = StringMapChangesBuilder(mapOf())
        tags.applyWheelchairDescriptions(mapOf(":es" to ""))
        assertEquals(setOf(), tags.create().changes.toSet())
    }
}
