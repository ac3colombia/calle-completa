package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SonidoRespuestaTest {
    @Test fun `plays the chord when the sound is on`() {
        assertEquals("ac3_acorde.wav", answerSoundFile(true))
    }

    @Test fun `stays silent when the sound is off`() {
        assertNull(answerSoundFile(false))
    }
}
