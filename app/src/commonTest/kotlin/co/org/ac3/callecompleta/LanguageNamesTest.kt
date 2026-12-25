package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals

class LanguageNamesTest {
    @Test fun `capitalizes first letter only`() {
        assertEquals("Español (Colombia)", capitalizeLanguageName("español (Colombia)"))
        assertEquals("Français", capitalizeLanguageName("français"))
        assertEquals("Íslenska", capitalizeLanguageName("íslenska"))
        assertEquals("Ελληνικά", capitalizeLanguageName("ελληνικά"))
    }

    @Test fun `leaves other names as they are`() {
        assertEquals("Deutsch", capitalizeLanguageName("Deutsch"))
        assertEquals("日本語", capitalizeLanguageName("日本語"))
        assertEquals("中文 (中国)", capitalizeLanguageName("中文 (中国)"))
        assertEquals("", capitalizeLanguageName(""))
    }
}
