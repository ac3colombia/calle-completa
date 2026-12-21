package co.org.ac3.callecompleta

/** How long after the last answer that was not uploaded the reminder notification is shown */
const val UNSYNCED_REMINDER_DELAY_MINUTES = 60L

/** Whether to remind the user that there are answers which have not been uploaded yet */
fun shouldShowUnsyncedReminder(unsyncedCount: Int, notificationsEnabled: Boolean): Boolean =
    unsyncedCount > 0 && notificationsEnabled
