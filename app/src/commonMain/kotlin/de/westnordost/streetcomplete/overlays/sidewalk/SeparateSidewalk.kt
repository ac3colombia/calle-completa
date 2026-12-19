package de.westnordost.streetcomplete.overlays.sidewalk

import de.westnordost.streetcomplete.data.osm.mapdata.Element
import de.westnordost.streetcomplete.data.osm.mapdata.Way

/** Calle Completa: whether the element is a sidewalk mapped as its own line next to the road
 *  (highway=footway + footway=sidewalk), as opposed to a sidewalk=* tag on the road. */
fun Element.isSeparatelyMappedSidewalk(): Boolean =
    this is Way &&
    tags["highway"] == "footway" &&
    tags["footway"] == "sidewalk" &&
    tags["area"] != "yes"
