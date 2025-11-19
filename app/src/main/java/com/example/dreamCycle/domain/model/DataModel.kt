package com.example.dreamcycle.domain.model

import java.time.LocalDate
import java.time.LocalDateTime

data class SleepSession(
    val id: String,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val duration: Long,
    val quality: Int,
    val deepSleepMinutes: Int = 0,
    val remSleepMinutes: Int = 0,
    val lightSleepMinutes: Int = 0,
    val notes: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now()
)

data class SleepGoal(
    val targetDuration: Int,
    val targetQuality: Int,
    val startDate: LocalDate,
    val endDate: LocalDate? = null
)

data class WeeklySleepData(
    val date: LocalDate,
    val duration: Long,
    val quality: Float,
    val deepSleepPercent: Float
)

data class DreamCycleState(
    val sleepSessions: List<SleepSession> = emptyList(),
    val weeklyData: List<WeeklySleepData> = emptyList(),
    val currentGoal: SleepGoal? = null,
    val isLoading: Boolean = false
)

enum class SleepQuality {
    POOR, FAIR, GOOD, VERY_GOOD, EXCELLENT
}

enum class WakeupMoment {
    DEEP_PHASE, LIGHT_PHASE, OPTIMAL, FORCED
}