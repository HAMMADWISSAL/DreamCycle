package com.example.dreamcycle.notification

//noinspection SuspiciousImport
import android.R
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

class DreamCycleNotificationManager(private val context: Context) {

    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    init {
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        val bedtimeChannel = NotificationChannel(
            "dreamcycle_bedtime",
            "Rappels dreamCycle",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Rappels pour votre cycle de sommeil"
        }

        val wakeupChannel = NotificationChannel(
            "dreamcycle_wakeup",
            "Réveils dreamCycle",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Réveils optimaux dreamCycle"
        }

        notificationManager.createNotificationChannels(
            listOf(bedtimeChannel, wakeupChannel)
        )
    }

    fun showBedtimeReminder() {
        val notification = NotificationCompat.Builder(context, "dreamcycle_bedtime")
            .setSmallIcon(R.drawable.ic_lock_idle_alarm)
            .setContentTitle("🌙 dreamCycle - Cycle optimal")
            .setContentText("Votre cycle de sommeil commence bientôt")
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1, notification)
    }

    fun showSmartWakeup() {
        val notification = NotificationCompat.Builder(context, "dreamcycle_wakeup")
            .setSmallIcon(R.drawable.ic_lock_idle_alarm)
            .setContentTitle("☀️ dreamCycle - Réveil optimal!")
            .setContentText("Réveillez-vous en pleine forme!")
            .setAutoCancel(true)
            .build()

        notificationManager.notify(2, notification)
    }
}