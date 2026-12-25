package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CompassCalibrationTest {
    @Test fun `unreliable sensor is uncalibrated`() {
        assertTrue(isCompassUncalibrated(false, null, unreliable = true))
        assertTrue(isCompassUncalibrated(false, 5.0, unreliable = true))
    }

    @Test fun `unknown accuracy does not warn`() {
        assertFalse(isCompassUncalibrated(false, null, unreliable = false))
        assertFalse(isCompassUncalibrated(true, null, unreliable = false))
        assertFalse(isCompassUncalibrated(true, Double.NaN, unreliable = false))
    }

    @Test fun `large error is uncalibrated`() {
        assertTrue(isCompassUncalibrated(false, 30.0, unreliable = false))
        assertTrue(isCompassUncalibrated(false, 90.0, unreliable = false))
    }

    @Test fun `small error is calibrated`() {
        assertFalse(isCompassUncalibrated(true, 20.0, unreliable = false))
        assertFalse(isCompassUncalibrated(true, 3.0, unreliable = false))
    }

    @Test fun `error in between keeps the previous result`() {
        assertTrue(isCompassUncalibrated(true, 25.0, unreliable = false))
        assertFalse(isCompassUncalibrated(false, 25.0, unreliable = false))
    }
}
