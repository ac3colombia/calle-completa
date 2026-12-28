package co.org.ac3.callecompleta

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import de.westnordost.streetcomplete.data.osm.geometry.ElementGeometry
import de.westnordost.streetcomplete.data.osm.geometry.ElementPolygonsGeometry
import de.westnordost.streetcomplete.data.osm.geometry.ElementPolylinesGeometry
import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import de.westnordost.streetcomplete.data.preferences.Preferences
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_answer_distance_any
import de.westnordost.streetcomplete.resources.ac3_answer_distance_medium
import de.westnordost.streetcomplete.resources.ac3_answer_distance_near
import de.westnordost.streetcomplete.resources.ac3_pref_answer_distance
import de.westnordost.streetcomplete.resources.ac3_pref_answer_distance_description
import de.westnordost.streetcomplete.ui.common.settings.Preference
import de.westnordost.streetcomplete.util.math.flatDistanceToArcs
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

/** How close the user must be to a question to be allowed to open (and thus answer) it.
 *  [maxMeters] is null if the distance does not matter. */
enum class AnswerDistance(val maxMeters: Double?) {
    NEAR(30.0),
    MEDIUM(100.0),
    ANY(null);

    /** The level that comes after this one when stepping through them in the settings */
    val next: AnswerDistance get() = entries[(ordinal + 1) % entries.size]

    companion object {
        /** Calle Completa is for surveying on site, so only what is near can be answered
         *  unless the user chooses otherwise */
        val DEFAULT = NEAR

        /** The level stored under [name], [DEFAULT] if there is none or it is not known */
        fun of(name: String?): AnswerDistance = entries.find { it.name == name } ?: DEFAULT
    }
}

val AnswerDistance.title: StringResource get() = when (this) {
    AnswerDistance.NEAR -> Res.string.ac3_answer_distance_near
    AnswerDistance.MEDIUM -> Res.string.ac3_answer_distance_medium
    AnswerDistance.ANY -> Res.string.ac3_answer_distance_any
}

/** Distance in meters from [position] to the nearest point of the outline of [geometry] */
fun distanceToGeometry(position: LatLon, geometry: ElementGeometry): Double {
    val lines = when (geometry) {
        is ElementPolylinesGeometry -> geometry.polylines
        is ElementPolygonsGeometry -> geometry.polygons
        else -> listOf(listOf(geometry.center))
    }
    return lines.filter { it.isNotEmpty() }.minOfOrNull { position.flatDistanceToArcs(it) }
        ?: position.flatDistanceToArcs(listOf(geometry.center))
}

/** Whether a question that is [distanceMeters] away from the user may be opened with the given
 *  [level]. The imprecision of the GPS position counts in favour of the user. Without a known
 *  position ([distanceMeters] is null), only the level without a limit allows it. */
fun isCloseEnoughToAnswer(level: AnswerDistance, distanceMeters: Double?, accuracyMeters: Float?): Boolean {
    val max = level.maxMeters ?: return true
    if (distanceMeters == null) return false
    val accuracy = accuracyMeters?.takeIf { it.isFinite() && it > 0f } ?: 0f
    return distanceMeters <= max + accuracy
}

/** Checks whether the user may open a question, according to the level chosen in the settings.
 *  The setting is read on each call, so a change takes effect at once. */
class AnswerDistanceCheck(private val prefs: Preferences) {
    /** Whether the distance matters at all with the level chosen right now */
    val isLimited: Boolean get() = AnswerDistance.of(prefs.answerDistance).maxMeters != null

    fun isCloseEnough(userPosition: LatLon?, accuracyMeters: Float?, geometry: ElementGeometry): Boolean {
        val level = AnswerDistance.of(prefs.answerDistance)
        if (level.maxMeters == null) return true
        val distance = userPosition?.let { distanceToGeometry(it, geometry) }
        return isCloseEnoughToAnswer(level, distance, accuracyMeters)
    }
}

@Composable
fun rememberAnswerDistanceCheck(prefs: Preferences = koinInject()): AnswerDistanceCheck =
    remember(prefs) { AnswerDistanceCheck(prefs) }

/** Setting to choose how close one must be to a question to open it. Each tap goes to the next
 *  level. */
@Composable
fun AnswerDistancePreference(prefs: Preferences = koinInject()) {
    var level by remember { mutableStateOf(AnswerDistance.of(prefs.answerDistance)) }
    Preference(
        name = stringResource(Res.string.ac3_pref_answer_distance),
        onClick = {
            level = level.next
            prefs.answerDistance = level.name
        },
        description = stringResource(Res.string.ac3_pref_answer_distance_description),
    ) {
        Text(stringResource(level.title))
    }
}
