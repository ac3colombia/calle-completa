package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.screens.main.controls.LocationState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LocationCurtainTest {
    @Test fun `the curtain is shown while there has been no position yet`() {
        assertTrue(showsLocationCurtain(hasLocation = false, hadLocation = false, isTurnedOff = false))
        assertTrue(showsLocationCurtain(hasLocation = false, hadLocation = false, isTurnedOff = true))
    }

    @Test fun `the curtain goes away with a position`() {
        assertFalse(showsLocationCurtain(hasLocation = true, hadLocation = false, isTurnedOff = false))
        assertFalse(showsLocationCurtain(hasLocation = true, hadLocation = true, isTurnedOff = false))
    }

    @Test fun `the curtain does not come back when the signal is lost for a moment`() {
        assertFalse(showsLocationCurtain(hasLocation = false, hadLocation = true, isTurnedOff = false))
    }

    @Test fun `the curtain comes back when the location is turned off`() {
        assertTrue(showsLocationCurtain(hasLocation = false, hadLocation = true, isTurnedOff = true))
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
