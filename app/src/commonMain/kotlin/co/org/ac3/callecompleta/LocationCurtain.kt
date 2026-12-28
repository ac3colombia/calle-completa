package co.org.ac3.callecompleta

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_location_curtain_continue
import de.westnordost.streetcomplete.resources.ac3_location_curtain_off
import de.westnordost.streetcomplete.resources.ac3_location_curtain_searching
import de.westnordost.streetcomplete.resources.ac3_location_curtain_turn_on
import de.westnordost.streetcomplete.screens.main.controls.LocationState
import org.jetbrains.compose.resources.stringResource

/** Whether the grey curtain over the map is shown: from the start of the app until the position
 *  of the user is known for the first time, or until the user chooses to go on without it. */
fun showsLocationCurtain(hasLocation: Boolean, wasLifted: Boolean): Boolean =
    !hasLocation && !wasLifted

/** Whether the phone cannot find the position as things are: the app has no permission for it or
 *  the location of the phone is turned off. Then waiting does not help, the user has to act. */
fun isLocationTurnedOff(locationState: LocationState?): Boolean =
    locationState == LocationState.DENIED || locationState == LocationState.ALLOWED

/** Grey curtain over the whole map screen while the position of the user is not known yet, so
 *  that nobody answers questions on a map that shows another place. It goes away by itself with
 *  the first position, and the user can always lift it with a button. */
@Composable
fun LocationCurtain(
    hasLocation: Boolean,
    locationState: LocationState?,
    onClickTurnOnLocation: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var wasLifted by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(hasLocation) { if (hasLocation) wasLifted = true }
    if (!showsLocationCurtain(hasLocation, wasLifted)) return

    val isOff = isLocationTurnedOff(locationState)
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xE6606060))
            // nothing below the curtain may be touched
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        awaitPointerEvent().changes.forEach { it.consume() }
                    }
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (!isOff) CircularProgressIndicator(color = Color.White)
            Text(
                text = stringResource(
                    if (isOff) Res.string.ac3_location_curtain_off
                    else Res.string.ac3_location_curtain_searching
                ),
                color = Color.White,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.h6,
            )
            if (isOff) {
                Button(onClick = onClickTurnOnLocation) {
                    Text(stringResource(Res.string.ac3_location_curtain_turn_on))
                }
            }
            OutlinedButton(onClick = { wasLifted = true }) {
                Text(stringResource(Res.string.ac3_location_curtain_continue))
            }
        }
    }
}
