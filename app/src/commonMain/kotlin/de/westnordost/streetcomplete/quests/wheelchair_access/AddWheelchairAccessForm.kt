package de.westnordost.streetcomplete.quests.wheelchair_access

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.org.ac3.callecompleta.getWheelchairDescriptionKeySuffixes
import de.westnordost.streetcomplete.data.meta.CountryInfo
import de.westnordost.streetcomplete.resources.ac3_wheelchair_description_answer
import de.westnordost.streetcomplete.resources.ac3_wheelchair_description_no_language
import de.westnordost.streetcomplete.resources.ac3_wheelchair_description_title
import de.westnordost.streetcomplete.resources.cancel
import de.westnordost.streetcomplete.resources.ok
import de.westnordost.streetcomplete.ui.common.TextField2
import de.westnordost.streetcomplete.ui.common.dialogs.ScrollableAlertDialog
import de.westnordost.streetcomplete.ui.common.quest.LocalElement
import androidx.compose.runtime.Composable
import de.westnordost.streetcomplete.data.osm.osmquests.Answer
import de.westnordost.streetcomplete.data.osm.osmquests.QuestAction
import de.westnordost.streetcomplete.quests.wheelchair_access.WheelchairAccess.*
import de.westnordost.streetcomplete.resources.*
import de.westnordost.streetcomplete.ui.common.quest.AnswerItem
import de.westnordost.streetcomplete.ui.common.quest.QuestForm
import org.jetbrains.compose.resources.stringResource

@Composable
fun AddWheelchairAccessForm(
    on: (QuestAction<WheelchairAccess>) -> Unit,
    countryInfo: CountryInfo,
) {
    // Calle Completa: optional description of the accessibility, ported from SCEE (Helium314)
    val element = LocalElement.current
    var descriptions by remember { mutableStateOf(
        getWheelchairDescriptionKeySuffixes(countryInfo.officialLanguages).associateWith {
            element?.tags?.get("wheelchair:description$it") ?: ""
        }
    ) }
    var descriptionsChanged by remember { mutableStateOf(false) }
    var showDescriptionDialog by remember { mutableStateOf(false) }

    fun answer(access: WheelchairAccess) {
        access.updatedDescriptions = if (descriptionsChanged) descriptions else null
        on(Answer(access))
    }

    QuestForm(
        on = on,
        answers = listOf(
            AnswerItem(stringResource(Res.string.quest_generic_hasFeature_no)) { answer(NO) },
            AnswerItem(stringResource(Res.string.quest_wheelchairAccess_limited)) { answer(LIMITED) },
            AnswerItem(stringResource(Res.string.quest_generic_hasFeature_yes)) { answer(YES) },
        ),
        otherAnswers = { listOf(
            AnswerItem(stringResource(Res.string.ac3_wheelchair_description_answer)) { showDescriptionDialog = true }
        ) },
    )

    if (showDescriptionDialog) {
        var edited by remember { mutableStateOf(descriptions) }
        ScrollableAlertDialog(
            onDismissRequest = { showDescriptionDialog = false },
            title = { Text(stringResource(Res.string.ac3_wheelchair_description_title)) },
            content = {
                for ((suffix, text) in edited) {
                    val label = suffix.substringAfter(':')
                        .ifEmpty { stringResource(Res.string.ac3_wheelchair_description_no_language) }
                    TextField2(
                        value = text,
                        onValueChange = { edited = edited + (suffix to it) },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 4.dp),
                        label = { Text(label) },
                    )
                }
            },
            buttonRow = {
                TextButton(onClick = { showDescriptionDialog = false }) {
                    Text(stringResource(Res.string.cancel))
                }
                TextButton(onClick = {
                    descriptions = edited
                    descriptionsChanged = true
                    showDescriptionDialog = false
                }) {
                    Text(stringResource(Res.string.ok))
                }
            },
        )
    }
}
