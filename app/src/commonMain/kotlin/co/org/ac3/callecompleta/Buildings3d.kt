package co.org.ac3.callecompleta

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import de.westnordost.streetcomplete.data.overlays.Overlay
import de.westnordost.streetcomplete.data.preferences.Preferences
import de.westnordost.streetcomplete.overlays.buildings.BuildingsOverlay
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_buildings_3d_button
import de.westnordost.streetcomplete.screens.main.controls.MapButton
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

/** Whether the buildings overlay draws the buildings with their height (3D) or flat (2D).
 *  Flat unless the user chooses otherwise; remembered between starts of the app. */
class Buildings3dState(private val prefs: Preferences) {
    var is3d: Boolean by mutableStateOf(prefs.buildings3d)
        private set

    fun toggle() {
        is3d = !is3d
        prefs.buildings3d = is3d
    }
}

@Composable
fun rememberBuildings3dState(prefs: Preferences = koinInject()): Buildings3dState =
    remember(prefs) { Buildings3dState(prefs) }

/** Whether the 2D/3D button is shown: only the buildings overlay draws anything in 3D */
fun hasBuildings3dButton(selectedOverlay: Overlay?): Boolean =
    selectedOverlay is BuildingsOverlay

/** Text on the 2D/3D button: it tells how the buildings are drawn right now */
fun buildings3dButtonLabel(is3d: Boolean): String = if (is3d) "3D" else "2D"

/** Map button that switches the buildings overlay between flat and with height */
@Composable
fun Buildings3dButton(is3d: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val description = stringResource(Res.string.ac3_buildings_3d_button)
    MapButton(
        onClick = onClick,
        modifier = modifier.semantics { contentDescription = description },
    ) {
        Text(buildings3dButtonLabel(is3d), fontWeight = FontWeight.Bold)
    }
}
