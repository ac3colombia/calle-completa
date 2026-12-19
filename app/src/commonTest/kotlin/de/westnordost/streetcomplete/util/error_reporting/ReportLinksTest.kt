package de.westnordost.streetcomplete.util.error_reporting

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ReportLinksTest {
    private val version = "65.1-ac3"
    private val device = "samsung  a54x, Android 14"
    private val language = "es-CO"

    @Test fun `technical info contains version, device and language`() {
        assertEquals(
            "Calle Completa: v65.1-ac3\nDispositivo: samsung  a54x, Android 14\nIdioma: es-CO",
            ReportLinks.technicalInfo(version, device, language)
        )
    }

    @Test fun `mailto is addressed and has an encoded subject and body`() {
        val link = ReportLinks.mailto("contacto@ac3.org.co", version, device, language)
        assertTrue(link.startsWith("mailto:contacto@ac3.org.co?subject="))
        assertTrue(link.contains("&body="))
        assertFalse(link.contains(" "))
        assertFalse(link.contains("\n"))
        assertTrue(link.contains("Android%2014"))
    }

    @Test fun `github link opens a new issue in the reports repository`() {
        val link = ReportLinks.githubIssue("https://github.com/x/y", version, device, language)
        assertTrue(link.startsWith("https://github.com/x/y/issues/new?body="))
        assertFalse(link.contains(" "))
        assertFalse(link.contains("\n"))
        assertTrue(link.contains("es-CO"))
    }

    @Test fun `body ends with the technical info`() {
        assertTrue(
            ReportLinks.body(version, device, language)
                .endsWith(ReportLinks.technicalInfo(version, device, language))
        )
    }
}
