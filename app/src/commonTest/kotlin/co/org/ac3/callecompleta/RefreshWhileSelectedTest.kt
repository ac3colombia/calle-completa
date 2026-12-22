package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals

class RefreshWhileSelectedTest {
    private val halfHour = 30L * 60 * 1000

    @Test fun `data older than the refresh time is too old when nothing is selected`() {
        assertEquals(10_000_000L - halfHour, ignoreDownloadsOlderThan(10_000_000L, halfHour, false))
    }

    @Test fun `data of any age is kept while something is selected`() {
        assertEquals(0L, ignoreDownloadsOlderThan(10_000_000L, halfHour, true))
    }

    @Test fun `never returns a negative time`() {
        assertEquals(0L, ignoreDownloadsOlderThan(1000L, halfHour, false))
    }
}
