package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.screens.main.controls.LocationState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LocationCurtainTest {
    @Test fun `the curtain is shown while there is no position yet`() {
        assertTrue(showsLocationCurtain(hasLocation = false, wasLifted = false))
    }

    @Test fun `the curtain goes away with a position`() {
        assertFalse(showsLocationCurtain(hasLocation = true, wasLifted = false))
        assertFalse(showsLocationCurtain(hasLocation = true, wasLifted = true))
    }

    @Test fun `the curtain does not come back when the position is lost later`() {
        assertFalse(showsLocationCurtain(hasLocation = false, wasLifted = true))
    }

    @Test fun `the location counts as turned off without permission or with the location of the phone off`() {
        assertTrue(isLocationTurnedOff(LocationState.DENIED))
        assertTrue(isLocationTurnedOff(LocationState.ALLOWED))
    }

    @Test fun `the location does not count as turned off while it is being searched or not known yet`() {
        assertFalse(isLocationTurnedOff(null))
        assertFalse(isLocationTurnedOff(LocationState.ENABLED))
        assertFalse(isLocationTurnedOff(LocationState.SEARCHING))
        assertFalse(isLocationTurnedOff(LocationState.UPDATING))
    }
}
