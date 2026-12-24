package co.org.ac3.callecompleta

private const val SATURDAY = 6
private const val REMINDER_HOUR = 10
private const val MINUTES_PER_DAY = 24 * 60

/** Minutes to wait until the reminder to go out mapping again: until 10:00 of the next Saturday
 *  that is at least two days away. So after a mapping party on a weekend, the reminder comes on
 *  the following weekend.
 *
 *  @param isoDayOfWeek day of the week right now, 1 = Monday to 7 = Sunday */
fun minutesUntilWeekendReminder(isoDayOfWeek: Int, hour: Int, minute: Int): Long {
    require(isoDayOfWeek in 1..7)
    var days = (SATURDAY - isoDayOfWeek + 7) % 7
    if (days < 2) days += 7
    return days.toLong() * MINUTES_PER_DAY + REMINDER_HOUR * 60 - (hour * 60 + minute)
}
