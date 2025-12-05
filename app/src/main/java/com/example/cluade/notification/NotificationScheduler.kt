package com.example.cluade.notification

import android.content.Context
import androidx.work.*
import com.example.cluade.worker.DailyReminderWorker
import com.example.cluade.worker.MotivationalNotificationWorker
import java.util.Calendar
import java.util.concurrent.TimeUnit

class NotificationScheduler(private val context: Context) {

    fun scheduleDailyReminderNotification(hour: Int = 9, minute: Int = 0) {
        val currentDate = Calendar.getInstance()
        val dueDate = Calendar.getInstance()

        // Configurar hora de notificación
        dueDate.set(Calendar.HOUR_OF_DAY, hour)
        dueDate.set(Calendar.MINUTE, minute)
        dueDate.set(Calendar.SECOND, 0)

        // Si la hora ya pasó hoy, programar para mañana
        if (dueDate.before(currentDate)) {
            dueDate.add(Calendar.HOUR_OF_DAY, 24)
        }

        val timeDiff = dueDate.timeInMillis - currentDate.timeInMillis

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .setRequiresBatteryNotLow(true)
            .build()

        val dailyWorkRequest = PeriodicWorkRequestBuilder<DailyReminderWorker>(
            24, TimeUnit.HOURS,
            15, TimeUnit.MINUTES // Ventana de flexibilidad
        )
            .setConstraints(constraints)
            .setInitialDelay(timeDiff, TimeUnit.MILLISECONDS)
            .addTag("daily_reminder")
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            DailyReminderWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.REPLACE,
            dailyWorkRequest
        )
    }

    fun cancelDailyReminderNotification() {
        WorkManager.getInstance(context).cancelUniqueWork(DailyReminderWorker.WORK_NAME)
    }

    fun scheduleMotivationalNotifications(intervalHours: Long = 6) {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .build()

        val motivationalWorkRequest = PeriodicWorkRequestBuilder<MotivationalNotificationWorker>(
            intervalHours, TimeUnit.HOURS,
            15, TimeUnit.MINUTES
        )
            .setConstraints(constraints)
            .setInitialDelay(1, TimeUnit.HOURS) // Primera notificación después de 1 hora
            .addTag("motivational")
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            MotivationalNotificationWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            motivationalWorkRequest
        )
    }

    fun cancelMotivationalNotification() {
        WorkManager.getInstance(context).cancelUniqueWork(MotivationalNotificationWorker.WORK_NAME)
    }

    fun cancelAllNotifications() {
        WorkManager.getInstance(context).cancelAllWork()
    }
}
