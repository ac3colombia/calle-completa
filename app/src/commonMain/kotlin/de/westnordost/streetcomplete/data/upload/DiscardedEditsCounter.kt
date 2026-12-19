package de.westnordost.streetcomplete.data.upload

import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

/** Calle Completa: counts the edits that were dropped during upload because of a conflict (e.g.
 *  the element was deleted or changed too much in the meantime) and that the user has not been
 *  told about yet. Without this, a dropped answer disappears silently. */
class DiscardedEditsCounter : UploadProgressSource.Listener {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> get() = _count

    override fun onDiscarded(editType: String, at: LatLon) {
        _count.update { it + 1 }
    }

    /** The user has seen the notice */
    fun acknowledge() {
        _count.value = 0
    }
}
