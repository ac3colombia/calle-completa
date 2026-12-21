package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class UnsyncedReminderTest {
    @Test fun `reminds when there are unsynced answers`() {
        assertTrue(shouldShowUnsyncedReminder(1, true))
        assertTrue(shouldShowUnsyncedReminder(25, true))
    }

    @Test fun `does not remind when everything is uploaded`() {
        assertFalse(shouldShowUnsyncedReminder(0, true))
    }

    @Test fun `does not remind when notifications are disabled`() {
        assertFalse(shouldShowUnsyncedReminder(3, false))
    }
}
