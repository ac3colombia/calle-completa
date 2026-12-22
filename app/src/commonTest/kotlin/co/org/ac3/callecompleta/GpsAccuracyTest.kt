package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class GpsAccuracyTest {
    @Test fun `rounds to whole meters`() {
        assertEquals("±4 m", formatGpsAccuracy(3.8f))
        assertEquals("±12 m", formatGpsAccuracy(12.4f))
    }

    @Test fun `never claims less than one meter`() {
        assertEquals("±1 m", formatGpsAccuracy(0.2f))
    }

    @Test fun `no text when the accuracy is unknown`() {
        assertNull(formatGpsAccuracy(null))
        assertNull(formatGpsAccuracy(0f))
        assertNull(formatGpsAccuracy(-1f))
        assertNull(formatGpsAccuracy(Float.NaN))
        assertNull(formatGpsAccuracy(Float.POSITIVE_INFINITY))
    }
}
