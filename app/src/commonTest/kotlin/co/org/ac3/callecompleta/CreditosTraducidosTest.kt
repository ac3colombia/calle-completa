package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CreditosTraducidosTest {
    private val english = "<a href=\"https://github.com/ENT8R/\">ENT8R</a> created the original map stylesheet for StreetComplete"

    @Test fun `translates known line to Spanish`() {
        val result = translateCreditLine(english, "es")
        assertTrue(result.contains("creó el estilo original"))
        assertTrue(result.contains("https://github.com/ENT8R/"))
    }

    @Test fun `keeps line in other languages`() {
        assertEquals(english, translateCreditLine(english, "en"))
        assertEquals(english, translateCreditLine(english, "de"))
    }

    @Test fun `keeps unknown line unchanged`() {
        assertEquals("Somebody new did something", translateCreditLine("Somebody new did something", "es"))
    }
}
