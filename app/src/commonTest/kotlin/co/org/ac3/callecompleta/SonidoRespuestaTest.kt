package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SonidoRespuestaTest {
    @Test fun `plays the chord when the sound is on`() {
        assertEquals("ac3_acorde.wav", answerSoundFile(true))
    }

    @Test fun `stays silent when the sound is off`() {
        assertNull(answerSoundFile(false))
    }

    @Test fun `only the answer sound ignores the touch sounds setting of the phone`() {
        assertTrue(playsRegardlessOfTouchSounds(ANSWER_SOUND_FILE))
        assertFalse(playsRegardlessOfTouchSounds("plop2.wav"))
        assertFalse(playsRegardlessOfTouchSounds("snip.wav"))
    }
}
