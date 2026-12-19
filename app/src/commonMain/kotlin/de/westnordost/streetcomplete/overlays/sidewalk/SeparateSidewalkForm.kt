package de.westnordost.streetcomplete.overlays.sidewalk

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.data.overlays.Action
import de.westnordost.streetcomplete.data.overlays.OverlayAction
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_separate_sidewalk_message
import de.westnordost.streetcomplete.resources.split_way
import de.westnordost.streetcomplete.ui.common.overlay.OverlayForm
import org.jetbrains.compose.resources.stringResource

/** Calle Completa: minimal form for a sidewalk that is mapped as its own line. Its only purpose
 *  is to make such a sidewalk selectable so that it can be split (or a note be left). */
@Composable
fun SeparateSidewalkForm(on: (OverlayAction) -> Unit) {
    OverlayForm(
        on = on,
        isComplete = false,
        hasChanges = false,
        onClickOk = {},
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(stringResource(Res.string.ac3_separate_sidewalk_message))
            Button(onClick = { on(Action.SplitWay) }) {
                Text(stringResource(Res.string.split_way))
            }
        }
    }
}
