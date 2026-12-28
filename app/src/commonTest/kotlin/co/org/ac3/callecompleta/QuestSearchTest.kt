package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.quests.kerb_height.AddKerbHeight
import de.westnordost.streetcomplete.quests.surface.AddRoadSurface
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class QuestSearchTest {
    @Test fun `the text contains everything given, in lower case and without line breaks`() {
        assertEquals(
            "¿qué superficie? addroadsurface key:surface specify road surfaces ways with highway and !surface",
            buildQuestSearchText(
                title = "¿Qué superficie?",
                name = "AddRoadSurface",
                wikiLink = "Key:surface",
                changesetComment = "Specify road surfaces",
                elementFilter = "\n  ways with highway\n  and !surface\n",
            )
        )
    }

    @Test fun `what is not known is left out`() {
        assertEquals("notas osmnotequesttype", buildQuestSearchText("Notas", "OsmNoteQuestType", null, null, null))
        assertEquals("x", buildQuestSearchText(null, "X", null, null, null))
    }

    @Test fun `a question type is found by its key`() {
        assertTrue("surface" in questSearchText("¿De qué es la calle?", AddRoadSurface()))
        assertTrue("kerb" in questSearchText("¿Cómo es el bordillo?", AddKerbHeight()))
        assertFalse("kerb" in questSearchText("¿De qué es la calle?", AddRoadSurface()))
    }

    @Test fun `a question type is still found by its title`() {
        assertTrue("bordillo" in questSearchText("¿Cómo es el bordillo?", AddKerbHeight()))
    }
}
