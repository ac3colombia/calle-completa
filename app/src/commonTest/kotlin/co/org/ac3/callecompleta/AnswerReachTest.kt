package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.mapdata.LatLon
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class AnswerReachTest {
    private val here = LatLon(4.6, -74.08)
    // one ten-thousandth of a degree of latitude is about 11 m
    private val fiveMetersAway = LatLon(4.60005, -74.08)
    private val twentyMetersAway = LatLon(4.6002, -74.08)
    private val fiftyMetersAway = LatLon(4.60045, -74.08)

    @Test fun `without a position there is no center`() {
        assertNull(answerReachCenter(null, null))
        assertNull(answerReachCenter(here, null))
    }

    @Test fun `the first position is the center`() {
        assertEquals(here, answerReachCenter(null, here))
    }

    @Test fun `the center stays while the user has hardly moved`() {
        assertEquals(here, answerReachCenter(here, fiveMetersAway))
    }

    @Test fun `the center follows when the user has moved`() {
        assertEquals(twentyMetersAway, answerReachCenter(here, twentyMetersAway))
    }

    @Test fun `questions within reach are drawn fully`() {
        assertEquals(1f, pinOpacity(here, AnswerReach(here, 30.0)))
        assertEquals(1f, pinOpacity(twentyMetersAway, AnswerReach(here, 30.0)))
        assertEquals(1f, pinOpacity(fiftyMetersAway, AnswerReach(here, 100.0)))
    }

    @Test fun `questions out of reach are drawn faded`() {
        assertEquals(OUT_OF_REACH_OPACITY, pinOpacity(fiftyMetersAway, AnswerReach(here, 30.0)))
    }

    @Test fun `without a limit all questions are drawn fully`() {
        assertEquals(1f, pinOpacity(fiftyMetersAway, null))
    }
}
