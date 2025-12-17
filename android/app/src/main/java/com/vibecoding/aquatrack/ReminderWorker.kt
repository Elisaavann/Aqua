package com.vibecoding.aquatrack

import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.Worker
import androidx.work.WorkerParameters

class ReminderWorker(appContext: Context, params: WorkerParameters) : Worker(appContext, params) {
    override fun doWork(): Result {
        val notification = NotificationCompat.Builder(applicationContext, "aquatrack_reminders")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("AquaTrack")
            .setContentText("Пора выпить воды")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        NotificationManagerCompat.from(applicationContext).notify(1001, notification)
        return Result.success()
    }
}
