package com.example.dreamCycle.worker

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

class ReminderScheduler(private val context: Context) {

    private val workManager = WorkManager.getInstance(context)

    fun scheduleBedtimeReminder(hour: Int, minute: Int) {
        val bedtimeRequest = createBedtimeWorkRequest(hour, minute)

        workManager.enqueueUniquePeriodicWork(
            "dreamcycle_bedtime_reminder",
            ExistingPeriodicWorkPolicy.REPLACE,
            bedtimeRequest
        )
    }

    fun scheduleWakeupReminder(hour: Int, minute: Int) {
        val wakeupRequest = createWakeupWorkRequest(hour, minute)

        workManager.enqueueUniquePeriodicWork(
            "dreamcycle_wakeup_reminder",
            ExistingPeriodicWorkPolicy.REPLACE,
            wakeupRequest
        )
    }

    fun scheduleSmartWakeup(bedtime: Long, minSleepHours: Int = 6) {
        val smartWakeupRequest = createSmartWakeupWorkRequest(bedtime, minSleepHours)

        workManager.enqueueUniqueWork(
            "dreamcycle_smart_wakeup",
            ExistingWorkPolicy.REPLACE,
            smartWakeupRequest
        )
    }

    fun cancelAllReminders() {
        workManager.cancelUniqueWork("dreamcycle_bedtime_reminder")
        workManager.cancelUniqueWork("dreamcycle_wakeup_reminder")
        workManager.cancelUniqueWork("dreamcycle_smart_wakeup")
    }

    private fun createBedtimeWorkRequest(hour: Int, minute: Int): PeriodicWorkRequest {
        return PeriodicWorkRequestBuilder<BedtimeReminderWorker>(
            repeatInterval = 1, TimeUnit.DAYS
        ).setInitialDelay(
            calculateInitialDelay(hour, minute),
            TimeUnit.MILLISECONDS
        ).setConstraints(
            Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()
        ).build()
    }

    private fun createWakeupWorkRequest(hour: Int, minute: Int): PeriodicWorkRequest {
        return PeriodicWorkRequestBuilder<WakeupReminderWorker>(
            repeatInterval = 1, TimeUnit.DAYS
        ).setInitialDelay(
            calculateInitialDelay(hour, minute),
            TimeUnit.MILLISECONDS
        ).build()
    }

    private fun createSmartWakeupWorkRequest(bedtime: Long, minSleepHours: Int): OneTimeWorkRequest {
        val inputData = workDataOf(
            "bedtime" to bedtime,
            "min_sleep_hours" to minSleepHours
        )

        return OneTimeWorkRequestBuilder<SmartWakeupWorker>()
            .setInitialDelay(calculateSmartWakeupDelay(bedtime, minSleepHours), TimeUnit.MILLISECONDS)
            .setInputData(inputData)
            .build()
    }

    private fun calculateInitialDelay(hour: Int, minute: Int): Long {
        val now = System.currentTimeMillis()
        val calendar = java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.HOUR_OF_DAY, hour)
            set(java.util.Calendar.MINUTE, minute)
            set(java.util.Calendar.SECOND, 0)
        }

        var triggerTime = calendar.timeInMillis
        if (triggerTime < now) {
            triggerTime += 24 * 60 * 60 * 1000 // Add 24 hours
        }

        return triggerTime - now
    }

    private fun calculateSmartWakeupDelay(bedtime: Long, minSleepHours: Int): Long {
        val minSleepTime = bedtime + (minSleepHours * 60 * 60 * 1000)
        val now = System.currentTimeMillis()

        return if (minSleepTime > now) minSleepTime - now else 0
    }
}