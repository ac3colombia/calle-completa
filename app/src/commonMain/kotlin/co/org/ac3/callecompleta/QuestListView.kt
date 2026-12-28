package co.org.ac3.callecompleta

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.data.user.achievements.EditTypeAchievement
import de.westnordost.streetcomplete.resources.*
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

/** Which question types the list in the settings shows, by whether they are turned on */
enum class QuestStatusFilter { ALL, ENABLED, DISABLED }

/** In which order the list of question types in the settings is shown */
enum class QuestListOrder { PRIORITY, NAME }

/** How the list of question types in the settings is shown. It is only a way of looking at the
 *  list: the priority of the question types (their order when nothing is chosen here) stays as
 *  it is. */
data class QuestListView(
    val status: QuestStatusFilter = QuestStatusFilter.ALL,
    /** show only the question types of this theme, all if null */
    val theme: EditTypeAchievement? = null,
    val order: QuestListOrder = QuestListOrder.PRIORITY,
) {
    /** The priority is changed by dragging a question type to another place in the list. That
     *  only makes sense when the whole list is shown in the order of the priority. */
    val allowsReordering: Boolean get() =
        status == QuestStatusFilter.ALL && theme == null && order == QuestListOrder.PRIORITY
}

/** Text by which names are sorted: without regard to case and to the accents of Spanish */
fun nameSortKey(name: String): String = name.lowercase().map {
    when (it) {
        'á', 'à', 'ä', 'â' -> 'a'
        'é', 'è', 'ë', 'ê' -> 'e'
        'í', 'ì', 'ï', 'î' -> 'i'
        'ó', 'ò', 'ö', 'ô' -> 'o'
        'ú', 'ù', 'ü', 'û' -> 'u'
        else -> it
    }
}.joinToString("").trimStart('¿', '¡', '"', '«', ' ')

/** The [items] (in the order of their priority) as they are to be shown with the given [view] */
fun <T> applyQuestListView(
    items: List<T>,
    view: QuestListView,
    isEnabled: (T) -> Boolean,
    themes: (T) -> List<EditTypeAchievement>,
    title: (T) -> String,
): List<T> {
    val filtered = items.filter { item ->
        val statusMatches = when (view.status) {
            QuestStatusFilter.ALL -> true
            QuestStatusFilter.ENABLED -> isEnabled(item)
            QuestStatusFilter.DISABLED -> !isEnabled(item)
        }
        statusMatches && (view.theme == null || view.theme in themes(item))
    }
    return when (view.order) {
        QuestListOrder.PRIORITY -> filtered
        // sortedBy is stable: equal names stay in the order of their priority
        QuestListOrder.NAME -> filtered.sortedBy { nameSortKey(title(it)) }
    }
}

/** The number of the priority of each question type, by its name: 1 for the first of [names]
 *  (which are in the order of their priority), 2 for the second and so on. */
fun priorityNumbers(names: List<String>): Map<String, Int> =
    names.withIndex().associate { (index, name) -> name to index + 1 }

val QuestStatusFilter.title: StringResource get() = when (this) {
    QuestStatusFilter.ALL -> Res.string.ac3_quest_list_status_all
    QuestStatusFilter.ENABLED -> Res.string.ac3_quest_list_status_enabled
    QuestStatusFilter.DISABLED -> Res.string.ac3_quest_list_status_disabled
}

val QuestListOrder.title: StringResource get() = when (this) {
    QuestListOrder.PRIORITY -> Res.string.ac3_quest_list_order_priority
    QuestListOrder.NAME -> Res.string.ac3_quest_list_order_name
}

val EditTypeAchievement.themeTitle: StringResource get() = when (this) {
    EditTypeAchievement.RARE -> Res.string.ac3_theme_rare
    EditTypeAchievement.CAR -> Res.string.ac3_theme_car
    EditTypeAchievement.VEG -> Res.string.ac3_theme_veg
    EditTypeAchievement.PEDESTRIAN -> Res.string.ac3_theme_pedestrian
    EditTypeAchievement.BUILDING -> Res.string.ac3_theme_building
    EditTypeAchievement.POSTMAN -> Res.string.ac3_theme_postman
    EditTypeAchievement.BLIND -> Res.string.ac3_theme_blind
    EditTypeAchievement.WHEELCHAIR -> Res.string.ac3_theme_wheelchair
    EditTypeAchievement.BICYCLIST -> Res.string.ac3_theme_bicyclist
    EditTypeAchievement.CITIZEN -> Res.string.ac3_theme_citizen
    EditTypeAchievement.OUTDOORS -> Res.string.ac3_theme_outdoors
    EditTypeAchievement.LIFESAVER -> Res.string.ac3_theme_lifesaver
}

/** Bar above the list of question types to choose what it shows and in which order */
@Composable
fun QuestListViewBar(
    view: QuestListView,
    onChange: (QuestListView) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp)) {
        Choice(
            label = stringResource(Res.string.ac3_quest_list_show),
            value = stringResource(view.status.title),
            options = QuestStatusFilter.entries.map { stringResource(it.title) },
            onChoose = { onChange(view.copy(status = QuestStatusFilter.entries[it])) },
        )
        Choice(
            label = stringResource(Res.string.ac3_quest_list_theme),
            value = stringResource(view.theme?.themeTitle ?: Res.string.ac3_quest_list_theme_all),
            options = listOf(stringResource(Res.string.ac3_quest_list_theme_all)) +
                EditTypeAchievement.entries.map { stringResource(it.themeTitle) },
            onChoose = { onChange(view.copy(theme = EditTypeAchievement.entries.getOrNull(it - 1))) },
        )
        Choice(
            label = stringResource(Res.string.ac3_quest_list_order),
            value = stringResource(view.order.title),
            options = QuestListOrder.entries.map { stringResource(it.title) },
            onChoose = { onChange(view.copy(order = QuestListOrder.entries[it])) },
        )
    }
}

/** Hint that the question types cannot be dragged with the given [view], and how to get that back */
@Composable
fun QuestListNoReorderHint(view: QuestListView, modifier: Modifier = Modifier) {
    if (view.allowsReordering) return
    Text(
        text = stringResource(Res.string.ac3_quest_list_no_reorder),
        modifier = modifier.padding(horizontal = 16.dp, vertical = 4.dp),
        style = MaterialTheme.typography.caption,
    )
}

/** Button that shows the chosen [value] and opens a menu to choose another of the [options] */
@Composable
private fun Choice(label: String, value: String, options: List<String>, onChoose: (index: Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        TextButton(onClick = { expanded = true }) {
            Text("$label: $value ▾", maxLines = 1)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEachIndexed { index, option ->
                DropdownMenuItem(onClick = {
                    expanded = false
                    onChoose(index)
                }) {
                    Text(option)
                }
            }
        }
    }
}
