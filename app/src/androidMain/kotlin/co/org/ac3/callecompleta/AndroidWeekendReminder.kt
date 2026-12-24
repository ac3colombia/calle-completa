package co.org.ac3.callecompleta

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.NotificationManagerCompat.IMPORTANCE_LOW
import androidx.core.app.PendingIntentCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import de.westnordost.streetcomplete.R
import de.westnordost.streetcomplete.data.UnsyncedChangesCountSource
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_weekend_notification_text
import de.westnordost.streetcomplete.resources.ac3_weekend_notification_title
import org.jetbrains.compose.resources.getString
import java.util.Calendar
import java.util.concurrent.TimeUnit

private const val WORK_NAME = "WeekendReminder"
private const val CHANNEL_ID = "weekend_reminder"
private const val NOTIFICATION_ID = 3

/** Schedules one notification that invites the user to go out mapping again on the weekend after
 *  the last time they answered something. Each new answer moves it; after it was shown, nothing
 *  more is scheduled until the user answers something again. */
class AndroidWeekendReminder(
    private val context: Context,
    unsyncedChangesCountSource: UnsyncedChangesCountSource,
) {
    init {
        unsyncedChangesCountSource.addListener(object : UnsyncedChangesCountSource.Listener {
            override fun onIncreased() { schedule() }
            override fun onDecreased() {}
        })
    }

    private fun schedule() {
        val now = Calendar.getInstance()
        // Calendar counts from Sunday = 1 to Saturday = 7
        val isoDayOfWeek = (now.get(Calendar.DAY_OF_WEEK) + 5) % 7 + 1
        val delay = minutesUntilWeekendReminder(
            isoDayOfWeek = isoDayOfWeek,
            hour = now.get(Calendar.HOUR_OF_DAY),
            minute = now.get(Calendar.MINUTE)
        )
        WorkManager.getInstance(context).enqueueUniqueWork(
            WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            OneTimeWorkRequest.Builder(WeekendReminderWorker::class.java)
                .setInitialDelay(delay, TimeUnit.MINUTES)
                .build()
        )
    }
}

class WeekendReminderWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    // the permission is checked with areNotificationsEnabled()
    @SuppressLint("MissingPermission")
    override suspend fun doWork(): Result {
        val manager = NotificationManagerCompat.from(context)
        if (!manager.areNotificationsEnabled()) return Result.success()

        if (manager.getNotificationChannelCompat(CHANNEL_ID) == null) {
            manager.createNotificationChannel(
                NotificationChannelCompat.Builder(CHANNEL_ID, IMPORTANCE_LOW)
                    .setName(getString(Res.string.ac3_weekend_notification_title))
                    .build()
            )
        }
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)?.also {
            it.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openApp = intent?.let { PendingIntentCompat.getActivity(context, 0, it, 0, true) }

        val text = getString(Res.string.ac3_weekend_notification_text)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_app_notification)
            .setContentTitle(getString(Res.string.ac3_weekend_notification_title))
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setAutoCancel(true)
            .setContentIntent(openApp)
            .build()
        manager.notify(NOTIFICATION_ID, notification)
        return Result.success()
    }
}
