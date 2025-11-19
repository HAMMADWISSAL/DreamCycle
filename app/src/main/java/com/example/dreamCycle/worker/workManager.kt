package com.example.dreamcycle.worker

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.dreamcycle.notification.DreamCycleNotificationManager
import com.example.dreamcycle.domain.repository.SleepRepository // <-- IMPORT
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay

// Note: Simple workers without dependencies don't strictly need to be HiltWorkers,
// but it's good practice for consistency.

@HiltWorker
class BedtimeReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        return try {
            DreamCycleNotificationManager(applicationContext).showBedtimeReminder()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}

@HiltWorker
class WakeupReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        return try {
            DreamCycleNotificationManager(applicationContext).showWakeupReminder()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}


@HiltWorker
class SmartWakeupWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {

    // You could also inject the repository here if the calculation
    // needs to check historical sleep data.

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        // ... (The logic inside doWork remains the same)
        return try {
            val bedtime = inputData.getLong("bedtime", 0L)
            val minSleepHours = inputData.getInt("min_sleep_hours", 6)

            val optimalWakeupTime = calculateOptimalWakeupTime(bedtime, minSleepHours)
            val now = System.currentTimeMillis()
            if (optimalWakeupTime > now) {
                delay(optimalWakeupTime - now)
            }

            DreamCycleNotificationManager(applicationContext).showSmartWakeup()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    // ... (calculateOptimalWakeupTime logic remains the same)
    private fun calculateOptimalWakeupTime(bedtime: Long, minSleepHours: Int): Long {
        val minSleepMillis = minSleepHours * 60 * 60 * 1000L
        val cycleDuration = 90 * 60 * 1000L
        val completeCycles = (minSleepMillis / cycleDuration).toInt()
        return bedtime + (completeCycles * cycleDuration)
    }
}

@HiltWorker
class SleepAnalysisWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    // FIXED: Inject the repository
    private val repository: SleepRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            // FIXED: Call the repository's analysis function
            repository.analyzeSleepPatterns()
            Result.success()
        } catch (e: Exception) {
            // It's often better to fail here so the work isn't retried indefinitely
            // if there's a persistent data issue.
            Result.failure()
        }
    }
    // The local analyzeSleepPatterns function is no longer needed
}
