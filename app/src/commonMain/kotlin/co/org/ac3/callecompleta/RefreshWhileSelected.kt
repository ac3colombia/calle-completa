package co.org.ac3.callecompleta

import kotlin.concurrent.Volatile
import kotlin.math.max

/** Whether a quest, an element or anything else is currently open on the main screen. Set by the
 *  main screen, read when deciding whether to download automatically. */
object MapSelection {
    @Volatile var isSomethingSelected: Boolean = false
}

/** Returns the time (epoch milliseconds) before which downloaded data counts as too old when
 *  deciding whether to download automatically.
 *
 *  Data is refreshed automatically once it is older than [refreshAfter]. While the user has
 *  something open, data of any age counts as present (0 is returned), so that what they are
 *  looking at is not replaced under their fingers. The refresh is done on the next automatic
 *  check after they closed it. Areas that were never downloaded are still downloaded. */
fun ignoreDownloadsOlderThan(now: Long, refreshAfter: Long, isSomethingSelected: Boolean): Long =
    if (isSomethingSelected) 0L else max(0L, now - refreshAfter)
