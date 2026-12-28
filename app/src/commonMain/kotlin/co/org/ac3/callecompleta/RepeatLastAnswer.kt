package co.org.ac3.callecompleta

import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.material.Text
import androidx.compose.material.OutlinedButton
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapChangesBuilder
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryAdd
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryChange
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryDelete
import de.westnordost.streetcomplete.data.osm.edits.update_tags.StringMapEntryModify
import de.westnordost.streetcomplete.data.osm.geometry.ElementGeometry
import de.westnordost.streetcomplete.data.osm.mapdata.Element
import de.westnordost.streetcomplete.data.osm.osmquests.Answer
import de.westnordost.streetcomplete.data.osm.osmquests.OsmElementQuestType
import de.westnordost.streetcomplete.data.osm.osmquests.QuestAction
import de.westnordost.streetcomplete.ui.common.quest.AnswerItem

/** Remembers the last answer given to each type of question, to offer to repeat it on the next
 *  question of the same type. Only kept while the app is running: what was common yesterday in
 *  another street should not be suggested today. */
class LastAnswers {
    private val answers = HashMap<String, Any?>()

    fun put(questTypeName: String, answer: Any?) { answers[questTypeName] = answer }

    fun has(questTypeName: String): Boolean = answers.containsKey(questTypeName)

    fun get(questTypeName: String): Any? = answers[questTypeName]

    companion object {
        /** The answers given since the app was started */
        val ofThisSession = LastAnswers()
    }
}

const val REPEAT_ANSWER_SUMMARY_MAX_LENGTH = 36

/** Short text that tells what repeating an answer would write, e.g. "surface=asphalt". The date of
 *  the survey is left out unless it is the only thing that is written. Null if nothing would be
 *  written. */
fun summarizeTagChanges(
    changes: Collection<StringMapEntryChange>,
    maxLength: Int = REPEAT_ANSWER_SUMMARY_MAX_LENGTH,
): String? {
    if (changes.isEmpty()) return null
    val withoutDates = changes.filter { !it.key.startsWith("check_date") }
    val text = withoutDates.ifEmpty { changes }
        .map {
            when (it) {
                is StringMapEntryAdd -> it.key + "=" + it.value
                is StringMapEntryModify -> it.key + "=" + it.value
                is StringMapEntryDelete -> "−" + it.key
            }
        }
        .sorted()
        .joinToString(", ")
    return if (text.length <= maxLength) text else text.take(maxLength - 1) + "…"
}

/** The button that repeats the last answer in the form of the current question, if there is one */
val LocalRepeatLastAnswer = compositionLocalOf<AnswerItem?> { null }

/** Creates the button that repeats the last answer given to [questType] for [element]. Its text
 *  tells what will be written. Null if there is no such answer yet, or if that answer cannot be
 *  applied to this element. */
@Composable
fun <T> rememberRepeatLastAnswer(
    questType: OsmElementQuestType<T>,
    element: Element,
    geometry: ElementGeometry,
    on: (QuestAction<T>) -> Unit,
    lastAnswers: LastAnswers = LastAnswers.ofThisSession,
): AnswerItem? {
    val currentOn by rememberUpdatedState(on)
    return remember(questType, element) {
        createRepeatLastAnswer(questType, element, geometry, lastAnswers) { currentOn(it) }
    }
}

private fun <T> createRepeatLastAnswer(
    questType: OsmElementQuestType<T>,
    element: Element,
    geometry: ElementGeometry,
    lastAnswers: LastAnswers,
    on: (QuestAction<T>) -> Unit,
): AnswerItem? {
    if (!lastAnswers.has(questType.name)) return null
    @Suppress("UNCHECKED_CAST")
    val answer = lastAnswers.get(questType.name) as T
    val summary = try {
        val builder = StringMapChangesBuilder(element.tags)
        questType.applyAnswerTo(answer, builder, geometry, element.timestampEdited)
        summarizeTagChanges(builder.create().changes)
    } catch (e: Exception) {
        null
    }
    return summary?.let { AnswerItem("↻ $it") { on(Answer(answer)) } }
}

/** Button at the top of the form of a question that repeats the last answer. Nothing if there is
 *  no last answer ([item] is null). */
@Composable
fun RepeatLastAnswerButton(item: AnswerItem?, modifier: Modifier = Modifier) {
    if (item == null) return
    OutlinedButton(
        onClick = item.action,
        modifier = modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp),
    ) {
        Text(item.text, maxLines = 1)
    }
}
