package de.westnordost.streetcomplete.util

import kotlin.test.Test
import kotlin.test.assertEquals

class SortKeyTest {
    @Test fun `ignores case and accents`() {
        assertEquals("arabe", "Árabe".toSortKey())
        assertEquals("espanol", "Español".toSortKey())
        assertEquals("portugues", "PORTUGUÉS".toSortKey())
    }

    @Test fun `leaves other scripts untouched`() {
        assertEquals("日本語", "日本語".toSortKey())
    }

    @Test fun `accented names sort among the unaccented ones`() {
        assertEquals(
            listOf("Alemán", "Árabe", "Chino", "Español", "Húngaro", "Inglés", "Zulú"),
            listOf("Zulú", "Inglés", "Árabe", "Húngaro", "Español", "Chino", "Alemán")
                .sortedBy { it.toSortKey() }
        )
    }
}
