package de.westnordost.streetcomplete.osm

import de.westnordost.streetcomplete.data.osm.geometry.ElementGeometry
import de.westnordost.streetcomplete.data.osm.geometry.ElementPolylinesGeometry
import de.westnordost.streetcomplete.data.osm.mapdata.Element
import de.westnordost.streetcomplete.util.ktx.isSplittable
import de.westnordost.streetcomplete.util.math.measuredLength

/** Calle Completa: ways longer than this often do not have the same properties along their whole
 *  length, so the mapper is reminded that the way can be split. */
const val LONG_WAY_REMINDER_MIN_LENGTH = 150.0

/** Whether to remind the mapper that the answer may differ along the way and it can be split */
fun shouldRemindToSplitWay(element: Element, geometry: ElementGeometry?): Boolean {
    if (!element.isSplittable()) return false
    if (geometry !is ElementPolylinesGeometry) return false
    return geometry.polylines.sumOf { it.measuredLength() } > LONG_WAY_REMINDER_MIN_LENGTH
}
