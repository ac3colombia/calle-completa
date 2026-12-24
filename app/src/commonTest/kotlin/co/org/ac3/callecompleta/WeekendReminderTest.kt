package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class WeekendReminderTest {
    private val day = 24 * 60L

    @Test fun `on a weekday it is the coming Saturday at ten`() {
        // Monday 10:00 -> Saturday 10:00
        assertEquals(5 * day, minutesUntilWeekendReminder(1, 10, 0))
        // Thursday 18:30 -> Saturday 10:00
        assertEquals(2 * day - 8 * 60 - 30, minutesUntilWeekendReminder(4, 18, 30))
    }

    @Test fun `on a Friday it is the Saturday of next week`() {
        assertEquals(8 * day, minutesUntilWeekendReminder(5, 10, 0))
    }

    @Test fun `on a weekend it is the following weekend`() {
        // Saturday 15:00 -> next Saturday 10:00
        assertEquals(7 * day - 5 * 60, minutesUntilWeekendReminder(6, 15, 0))
        // Sunday 9:00 -> next Saturday 10:00
        assertEquals(6 * day + 60, minutesUntilWeekendReminder(7, 9, 0))
    }

    @Test fun `is always at least a day and a half away`() {
        for (dayOfWeek in 1..7) {
            for (hour in 0..23) {
                val minutes = minutesUntilWeekendReminder(dayOfWeek, hour, 59)
                assertTrue(minutes >= 34 * 60, "day $dayOfWeek, hour $hour: $minutes")
                assertTrue(minutes <= 9 * day)
            }
        }
    }

    @Test fun `rejects an invalid day of the week`() {
        assertFailsWith<IllegalArgumentException> { minutesUntilWeekendReminder(0, 10, 0) }
        assertFailsWith<IllegalArgumentException> { minutesUntilWeekendReminder(8, 10, 0) }
    }
}
