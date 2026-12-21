package co.org.ac3.callecompleta

import androidx.compose.runtime.compositionLocalOf
import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import de.westnordost.streetcomplete.util.math.distanceTo
import de.westnordost.streetcomplete.util.math.nearestPointOf

/** Up to which distance (in meters) from the way it is offered to cut it where the user stands */
const val SPLIT_AT_USER_POSITION_MAX_DISTANCE = 30.0

/** The last known position of the user, if any */
val LocalUserPosition = compositionLocalOf<LatLon?> { null }

/** Callback to move the map so that the crosshair of the open form is at the given position */
val LocalMoveMapTo = compositionLocalOf<((LatLon) -> Unit)?> { null }

/** Returns the point on the [way] closest to the [userPosition] if the user is at most
 *  [maxDistance] meters away from the way, otherwise null. */
fun getSplitPositionNearUser(
    userPosition: LatLon?,
    way: List<LatLon>,
    maxDistance: Double = SPLIT_AT_USER_POSITION_MAX_DISTANCE,
): LatLon? {
    if (userPosition == null || way.size < 2) return null
    val nearest = userPosition.nearestPointOf(way)
    return if (userPosition.distanceTo(nearest) <= maxDistance) nearest else null
}
