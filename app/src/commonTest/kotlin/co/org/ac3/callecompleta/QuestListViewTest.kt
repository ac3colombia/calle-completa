package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.user.achievements.EditTypeAchievement
import de.westnordost.streetcomplete.data.user.achievements.EditTypeAchievement.CAR
import de.westnordost.streetcomplete.data.user.achievements.EditTypeAchievement.PEDESTRIAN
import de.westnordost.streetcomplete.data.user.achievements.EditTypeAchievement.WHEELCHAIR
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class QuestListViewTest {
    private data class Q(val name: String, val enabled: Boolean, val themes: List<EditTypeAchievement>)

    // in the order of their priority
    private val quests = listOf(
        Q("Superficie", true, listOf(CAR)),
        Q("ancho del andén", false, listOf(PEDESTRIAN, WHEELCHAIR)),
        Q("¿Árboles?", true, emptyList()),
        Q("Bordillo", false, listOf(WHEELCHAIR)),
    )

    private fun shown(view: QuestListView): List<String> =
        applyQuestListView(quests, view, { it.enabled }, { it.themes }, { it.name }).map { it.name }

    @Test fun `by default everything is shown in the order of the priority`() {
        assertEquals(quests.map { it.name }, shown(QuestListView()))
    }

    @Test fun `only the enabled or only the disabled ones`() {
        assertEquals(listOf("Superficie", "¿Árboles?"), shown(QuestListView(status = QuestStatusFilter.ENABLED)))
        assertEquals(listOf("ancho del andén", "Bordillo"), shown(QuestListView(status = QuestStatusFilter.DISABLED)))
    }

    @Test fun `only one theme, also for question types with several themes`() {
        assertEquals(listOf("ancho del andén", "Bordillo"), shown(QuestListView(theme = WHEELCHAIR)))
        assertEquals(listOf("ancho del andén"), shown(QuestListView(theme = PEDESTRIAN)))
        assertEquals(emptyList(), shown(QuestListView(theme = EditTypeAchievement.POSTMAN)))
    }

    @Test fun `by name, without regard to case, accents and opening question marks`() {
        assertEquals(
            listOf("ancho del andén", "¿Árboles?", "Bordillo", "Superficie"),
            shown(QuestListView(order = QuestListOrder.NAME))
        )
    }

    @Test fun `filters and order together`() {
        assertEquals(
            listOf("¿Árboles?", "Superficie"),
            shown(QuestListView(status = QuestStatusFilter.ENABLED, order = QuestListOrder.NAME))
        )
    }

    @Test fun `the list is not changed itself`() {
        val before = quests.toList()
        shown(QuestListView(order = QuestListOrder.NAME))
        assertEquals(before, quests)
    }

    @Test fun `reordering is only possible when everything is shown in the order of the priority`() {
        assertTrue(QuestListView().allowsReordering)
        assertFalse(QuestListView(status = QuestStatusFilter.ENABLED).allowsReordering)
        assertFalse(QuestListView(theme = CAR).allowsReordering)
        assertFalse(QuestListView(order = QuestListOrder.NAME).allowsReordering)
    }

    @Test fun `priority numbers start at one and follow the order`() {
        assertEquals(mapOf("a" to 1, "b" to 2, "c" to 3), priorityNumbers(listOf("a", "b", "c")))
        assertEquals(emptyMap(), priorityNumbers(emptyList()))
    }

    @Test fun `every theme has a name`() {
        assertEquals(
            EditTypeAchievement.entries.size,
            EditTypeAchievement.entries.map { it.themeTitle }.toSet().size
        )
    }
}
