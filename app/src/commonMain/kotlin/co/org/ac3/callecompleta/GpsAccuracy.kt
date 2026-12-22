package co.org.ac3.callecompleta

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

/** Text that tells how precise the current GPS position is, e.g. "±4 m". Null if the accuracy is
 *  not known. Accuracies below one meter are shown as one meter: no phone is that precise. */
fun formatGpsAccuracy(accuracyMeters: Float?): String? {
    if (accuracyMeters == null || accuracyMeters.isNaN() || accuracyMeters <= 0f) return null
    if (accuracyMeters.isInfinite()) return null
    return "±" + accuracyMeters.roundToInt().coerceAtLeast(1) + " m"
}

/** Small label with the accuracy of the GPS position, shown next to the location button */
@Composable
fun GpsAccuracyLabel(accuracyMeters: Float?, modifier: Modifier = Modifier) {
    val text = formatGpsAccuracy(accuracyMeters) ?: return
    Text(
        text = text,
        modifier = modifier
            .background(MaterialTheme.colors.surface.copy(alpha = 0.85f), RoundedCornerShape(8.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp),
        color = MaterialTheme.colors.onSurface,
        style = MaterialTheme.typography.caption,
    )
}
