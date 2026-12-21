package co.org.ac3.callecompleta

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.NotificationManagerCompat.IMPORTANCE_DEFAULT
import androidx.core.app.PendingIntentCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import de.westnordost.streetcomplete.ApplicationConstants
import de.westnordost.streetcomplete.R
import de.westnordost.streetcomplete.data.UnsyncedChangesCountSource
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_unsynced_notification_text
import de.westnordost.streetcomplete.resources.ac3_unsynced_notification_title
import org.jetbrains.compose.resources.getString
import java.util.concurrent.TimeUnit

private const val WORK_NAME = "UnsyncedReminder"
private const val CHANNEL_ID = "unsynced_reminder"
private const val NOTIFICATION_ID = 2

/** Schedules a notification that reminds the user of answers that were not uploaded. Each new
 *  answer that is not uploaded restarts the countdown; when it elapses, the notification is only
 *  shown if there still is something to upload. */
class AndroidUnsyncedReminder(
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
        WorkManager.getInstance(context).enqueueUniqueWork(
            WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            OneTimeWorkRequest.Builder(UnsyncedReminderWorker::class.java)
                .setInitialDelay(UNSYNCED_REMINDER_DELAY_MINUTES, TimeUnit.MINUTES)
                .build()
        )
    }
}

class UnsyncedReminderWorker(
    private val unsyncedChangesCountSource: UnsyncedChangesCountSource,
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    // the permission is checked with areNotificationsEnabled()
    @SuppressLint("MissingPermission")
    override suspend fun doWork(): Result {
        val manager = NotificationManagerCompat.from(context)
        val count = unsyncedChangesCountSource.getCount()
        if (!shouldShowUnsyncedReminder(count, manager.areNotificationsEnabled())) {
            return Result.success()
        }
        if (manager.getNotificationChannelCompat(CHANNEL_ID) == null) {
            manager.createNotificationChannel(
                NotificationChannelCompat.Builder(CHANNEL_ID, IMPORTANCE_DEFAULT)
                    .setName(getString(Res.string.ac3_unsynced_notification_title))
                    .build()
            )
        }
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)?.also {
            it.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openApp = intent?.let { PendingIntentCompat.getActivity(context, 0, it, 0, true) }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_app_notification)
            .setContentTitle(getString(Res.string.ac3_unsynced_notification_title))
            .setContentText(getString(Res.string.ac3_unsynced_notification_text, count))
            .setAutoCancel(true)
            .setContentIntent(openApp)
            .build()
        manager.notify(NOTIFICATION_ID, notification)
        return Result.success()
    }
}
