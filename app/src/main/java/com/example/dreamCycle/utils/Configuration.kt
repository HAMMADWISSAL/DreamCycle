package com.example.dreamCycle.utils

import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import androidx.compose.ui.unit.LayoutDirection

object ConfigurationUtils {

    fun isRTL(): Boolean {
        val config = Resources.getSystem().configuration
        return config.layoutDirection == View.LAYOUT_DIRECTION_RTL
    }

    fun getAppLanguage(): String {
        return Resources.getSystem().configuration.locales[0].language
    }

    fun isDarkModeEnabled(): Boolean {
        return Resources.getSystem().configuration.uiMode and
                Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
    }
}

object DateUtils {

    fun formatSleepDuration(minutes: Long): String {
        val hours = minutes / 60
        val remainingMinutes = minutes % 60
        return "${hours}h ${remainingMinutes}m"
    }

    fun calculateSleepQualityScore(
        duration: Long,
        deepSleep: Int,
        remSleep: Int,
        interruptions: Int = 0
    ): Int {
        val durationScore = (duration.coerceIn(360, 540) - 360) / 18 // 0-10 points
        val deepSleepScore = (deepSleep.coerceIn(0, 120) * 10) / 120 // 0-10 points
        val remSleepScore = (remSleep.coerceIn(0, 120) * 10) / 120 // 0-10 points
        val interruptionScore = 10 - (interruptions.coerceIn(0, 10))

        return ((durationScore + deepSleepScore + remSleepScore + interruptionScore) / 4).toInt()
    }
}

object NotificationUtils {

    const val BEDTIME_CHANNEL_ID = "dreamcycle_bedtime"
    const val WAKEUP_CHANNEL_ID = "dreamcycle_wakeup"
    const val REMINDER_CHANNEL_ID = "dreamcycle_reminders"

    fun createNotificationId(): Int {
        return System.currentTimeMillis().toInt()
    }
}