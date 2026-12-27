package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.overlays.buildings.BuildingsOverlay
import de.westnordost.streetcomplete.overlays.surface.SurfaceOverlay
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Buildings3dTest {
    @Test fun `button label tells the current mode`() {
        assertEquals("3D", buildings3dButtonLabel(true))
        assertEquals("2D", buildings3dButtonLabel(false))
    }

    @Test fun `button is only shown for the buildings overlay`() {
        assertTrue(hasBuildings3dButton(BuildingsOverlay()))
        assertFalse(hasBuildings3dButton(SurfaceOverlay()))
        assertFalse(hasBuildings3dButton(null))
    }
}
