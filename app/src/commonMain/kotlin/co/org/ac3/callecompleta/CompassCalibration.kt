package co.org.ac3.callecompleta

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_compass_uncalibrated
import de.westnordost.streetcomplete.resources.ac3_compass_uncalibrated_howto
import de.westnordost.streetcomplete.ui.common.dialogs.InfoDialog
import org.jetbrains.compose.resources.stringResource

/** Estimated error of the compass (in degrees) from which on it counts as not calibrated */
const val COMPASS_UNCALIBRATED_FROM_DEGREES = 30.0

/** Estimated error of the compass (in degrees) up to which it counts as calibrated again. Lower
 *  than [COMPASS_UNCALIBRATED_FROM_DEGREES] so that the warning does not flicker. */
const val COMPASS_CALIBRATED_UP_TO_DEGREES = 20.0

/** Whether the compass counts as not calibrated after a new reading of the sensor.
 *
 *  [wasUncalibrated] is the result for the previous reading, [accuracyDegrees] the estimated
 *  error of the new reading (null if the sensor does not tell) and [unreliable] whether the sensor
 *  itself reported that the reading cannot be trusted. */
fun isCompassUncalibrated(
    wasUncalibrated: Boolean,
    accuracyDegrees: Double?,
    unreliable: Boolean,
): Boolean {
    if (unreliable) return true
    if (accuracyDegrees == null || accuracyDegrees.isNaN()) return false
    if (accuracyDegrees >= COMPASS_UNCALIBRATED_FROM_DEGREES) return true
    if (accuracyDegrees <= COMPASS_CALIBRATED_UP_TO_DEGREES) return false
    return wasUncalibrated
}

/** Small warning shown next to the location button while the compass is not calibrated. Tapping
 *  it explains how to calibrate the compass. */
@Composable
fun CompassUncalibratedLabel(isUncalibrated: Boolean, modifier: Modifier = Modifier) {
    var showHowTo by remember { mutableStateOf(false) }

    if (isUncalibrated) {
        Text(
            text = stringResource(Res.string.ac3_compass_uncalibrated),
            modifier = modifier
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colors.surface.copy(alpha = 0.85f))
                .clickable { showHowTo = true }
                .padding(horizontal = 6.dp, vertical = 2.dp),
            color = MaterialTheme.colors.error,
            style = MaterialTheme.typography.caption,
        )
    }
    if (showHowTo) {
        InfoDialog(
            onDismissRequest = { showHowTo = false },
            title = { Text(stringResource(Res.string.ac3_compass_uncalibrated)) },
            text = { Text(stringResource(Res.string.ac3_compass_uncalibrated_howto)) },
        )
    }
}
