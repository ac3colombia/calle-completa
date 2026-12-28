package co.org.ac3.callecompleta

import co.org.ac3.callecompleta.ColombianFloor.Basement
import co.org.ac3.callecompleta.ColombianFloor.Between
import co.org.ac3.callecompleta.ColombianFloor.Floor
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ColombianFloorTest {
    @Test fun `no level, no floor`() {
        assertNull(colombianFloorOf(null))
        assertNull(colombianFloorOf(Double.NaN))
    }

    @Test fun `level 0 is the first floor`() {
        assertEquals(Floor(1), colombianFloorOf(0.0))
    }

    @Test fun `levels above are one floor more`() {
        assertEquals(Floor(2), colombianFloorOf(1.0))
        assertEquals(Floor(11), colombianFloorOf(10.0))
    }

    @Test fun `levels below are basements`() {
        assertEquals(Basement(1), colombianFloorOf(-1.0))
        assertEquals(Basement(3), colombianFloorOf(-3.0))
    }

    @Test fun `levels in between are between two floors`() {
        assertEquals(Between(Floor(1), Floor(2)), colombianFloorOf(0.5))
        assertEquals(Between(Basement(1), Floor(1)), colombianFloorOf(-0.5))
        assertEquals(Between(Basement(2), Basement(1)), colombianFloorOf(-1.5))
    }
}
