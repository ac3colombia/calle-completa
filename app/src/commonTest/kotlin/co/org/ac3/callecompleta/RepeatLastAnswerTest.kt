package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryAdd
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryDelete
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryModify
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class RepeatLastAnswerTest {
    @Test fun `remembers the last answer of each question type`() {
        val answers = LastAnswers()
        assertFalse(answers.has("AddKerbHeight"))
        answers.put("AddKerbHeight", "raised")
        answers.put("AddKerbHeight", "lowered")
        answers.put("AddRaisedCrossing", true)
        assertTrue(answers.has("AddKerbHeight"))
        assertEquals("lowered", answers.get("AddKerbHeight"))
        assertEquals(true, answers.get("AddRaisedCrossing"))
        assertFalse(answers.has("AddRoadSurface"))
    }

    @Test fun `summary tells what is written`() {
        assertEquals("kerb=lowered", summarizeTagChanges(listOf(StringMapEntryAdd("kerb", "lowered"))))
        assertEquals(
            "surface=tiles, −surface:note",
            summarizeTagChanges(listOf(
                StringMapEntryDelete("surface:note", "x"),
                StringMapEntryModify("surface", "paved", "tiles"),
            ))
        )
    }

    @Test fun `summary leaves out the survey date unless it is all there is`() {
        assertEquals(
            "lit=yes",
            summarizeTagChanges(listOf(
                StringMapEntryAdd("check_date:lit", "2026-12-27"),
                StringMapEntryAdd("lit", "yes"),
            ))
        )
        assertEquals(
            "check_date:lit=2026-12-27",
            summarizeTagChanges(listOf(StringMapEntryAdd("check_date:lit", "2026-12-27")))
        )
    }

    @Test fun `summary of nothing is null`() {
        assertNull(summarizeTagChanges(emptyList()))
    }

    @Test fun `long summary is cut`() {
        val text = summarizeTagChanges(listOf(StringMapEntryAdd("name", "Avenida Carrera Treinta y Tres Sur Bis")), 20)!!
        assertEquals(20, text.length)
        assertTrue(text.endsWith("…"))
    }
}
