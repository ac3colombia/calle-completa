package co.org.ac3.callecompleta

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import de.westnordost.streetcomplete.data.preferences.Preferences
import de.westnordost.streetcomplete.screens.main.map.toGeometry
import de.westnordost.streetcomplete.util.math.flatDistanceTo
import org.koin.compose.koinInject
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.meters
import org.maplibre.compose.expressions.value.CirclePitchAlignment
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.util.MaplibreComposable

/** The area around the user within which questions can be opened: a circle around [center] with
 *  the radius [meters]. */
data class AnswerReach(val center: LatLon, val meters: Double)

/** How far the user must have moved for the questions on the map to be checked again for whether
 *  they are within reach. Not on every step: there may be thousands of them. */
const val ANSWER_REACH_MIN_MOVE_METERS = 8.0

/** How opaque a question out of reach is drawn on the map */
const val OUT_OF_REACH_OPACITY = 0.35f

/** The position from which the reach is measured after the user moved to [current]: [previous]
 *  as long as the user has not moved far enough from it. */
fun answerReachCenter(previous: LatLon?, current: LatLon?): LatLon? = when {
    current == null -> null
    previous == null -> current
    previous.flatDistanceTo(current) >= ANSWER_REACH_MIN_MOVE_METERS -> current
    else -> previous
}

/** How opaque the question at [position] is drawn on the map: fully if it is within [reach] or
 *  if there is no limit ([reach] is null) */
fun pinOpacity(position: LatLon, reach: AnswerReach?): Float =
    if (reach == null || position.flatDistanceTo(reach.center) <= reach.meters) 1f
    else OUT_OF_REACH_OPACITY

/** The reach of the user at [position] with the distance chosen in the settings. Null if any
 *  distance is allowed there, or if the position is not known. */
@Composable
fun rememberAnswerReach(position: LatLon?, prefs: Preferences = koinInject()): AnswerReach? {
    // read each time: the setting may have been changed in the meantime
    val meters = AnswerDistance.of(prefs.answerDistance).maxMeters
    var center by remember { mutableStateOf<LatLon?>(null) }
    val newCenter = answerReachCenter(center, position)
    if (newCenter != center) center = newCenter
    val c = newCenter
    return remember(c, meters) { if (c != null && meters != null) AnswerReach(c, meters) else null }
}

/** Circle on the map that shows up to where questions can be opened */
@Composable @MaplibreComposable
fun AnswerReachLayer(position: LatLon, meters: Double) {
    val source = rememberGeoJsonSource(GeoJsonData.Features(position.toGeometry()))
    CircleLayer(
        id = "ac3-answer-reach",
        source = source,
        opacity = const(0f),
        color = const(Color.Black),
        radius = const(meters.toFloat()).meters,
        strokeOpacity = const(0.6f),
        strokeColor = const(Color(0xFF1A237E)),
        strokeWidth = const(2.dp),
        pitchAlignment = const(CirclePitchAlignment.Map),
    )
}
