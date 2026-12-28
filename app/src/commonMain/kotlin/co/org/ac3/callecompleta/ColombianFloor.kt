package co.org.ac3.callecompleta

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_level_basement
import de.westnordost.streetcomplete.resources.ac3_level_between
import de.westnordost.streetcomplete.resources.ac3_level_both
import de.westnordost.streetcomplete.resources.ac3_level_floor
import de.westnordost.streetcomplete.util.ktx.toShortString
import org.jetbrains.compose.resources.stringResource
import kotlin.math.ceil
import kotlin.math.floor

/** How a storey is called in Colombia. In OpenStreetMap, the storey at street level is level 0;
 *  in Colombia it is the first floor ("piso 1"). */
sealed interface ColombianFloor {
    /** "Piso [number]": 1 is at street level */
    data class Floor(val number: Int) : ColombianFloor
    /** "Sótano [number]": 1 is the first one below street level */
    data class Basement(val number: Int) : ColombianFloor
    /** A storey in between two others, e.g. a mezzanine */
    data class Between(val lower: ColombianFloor, val upper: ColombianFloor) : ColombianFloor
}

/** How the storey with the given OpenStreetMap [level] is called in Colombia: level 0 is floor
 *  1, level 1 is floor 2, level -1 is basement 1. Null if there is no level. */
fun colombianFloorOf(level: Double?): ColombianFloor? {
    if (level == null || level.isNaN() || level.isInfinite()) return null
    val lower = floor(level)
    if (lower != level) {
        return ColombianFloor.Between(wholeFloor(lower.toInt()), wholeFloor(ceil(level).toInt()))
    }
    return wholeFloor(lower.toInt())
}

private fun wholeFloor(level: Int): ColombianFloor =
    if (level >= 0) ColombianFloor.Floor(level + 1) else ColombianFloor.Basement(-level)

@Composable
private fun ColombianFloor.name(): String = when (this) {
    is ColombianFloor.Floor -> stringResource(Res.string.ac3_level_floor, number.toString())
    is ColombianFloor.Basement -> stringResource(Res.string.ac3_level_basement, number.toString())
    is ColombianFloor.Between -> stringResource(Res.string.ac3_level_between, lower.name(), upper.name())
}

/** Line below the input of a level that tells both values: the one written to OpenStreetMap and
 *  how that storey is called in Colombia. Nothing while no level is entered. */
@Composable
fun ColombianFloorLabel(level: Double?, modifier: Modifier = Modifier) {
    val floor = colombianFloorOf(level) ?: return
    Text(
        text = stringResource(Res.string.ac3_level_both, level!!.toShortString(), floor.name()),
        modifier = modifier,
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.body2,
    )
}
