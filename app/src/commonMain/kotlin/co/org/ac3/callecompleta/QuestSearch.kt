package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.osmquests.OsmElementQuestType
import de.westnordost.streetcomplete.data.osm.osmquests.OsmFilterQuestType
import de.westnordost.streetcomplete.data.quest.QuestType

/** The text in which the search of the list of question types looks for the words typed, in
 *  lower case: the title of the question and what tells which OpenStreetMap keys and values it
 *  is about. That is the name of the question type, its page in the OpenStreetMap wiki (e.g.
 *  "Key:kerb"), the comment of its changesets and the filter for the elements it is asked for. */
fun buildQuestSearchText(
    title: String?,
    name: String,
    wikiLink: String?,
    changesetComment: String?,
    elementFilter: String?,
): String =
    listOfNotNull(title, name, wikiLink, changesetComment, elementFilter)
        .joinToString(" ") { it.trim().replace(Regex("\\s+"), " ") }
        .lowercase()

/** The text in which the search looks for the words typed, for [questType] with the given
 *  [title] */
fun questSearchText(title: String?, questType: QuestType): String = buildQuestSearchText(
    title = title,
    name = questType.name,
    wikiLink = questType.wikiLink,
    changesetComment = (questType as? OsmElementQuestType<*>)?.changesetComment,
    elementFilter = (questType as? OsmFilterQuestType<*>)?.elementFilterText,
)
