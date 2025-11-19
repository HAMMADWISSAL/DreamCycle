package com.example.dreamcycle.domain.repository

import com.example.dreamcycle.domain.model.SleepGoal
import com.example.dreamcycle.domain.model.SleepSession
import com.example.dreamcycle.domain.model.WeeklySleepData
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

interface SleepRepository {
    // Sleep Sessions
    fun getSleepSessions(): Flow<List<SleepSession>>
    fun getSleepSessionById(sessionId: String): Flow<SleepSession?>
    fun getSessionsBetweenDates(start: LocalDateTime, end: LocalDateTime): Flow<List<SleepSession>>
    suspend fun addSleepSession(session: SleepSession)
    suspend fun updateSleepSession(session: SleepSession)
    suspend fun deleteSleepSession(sessionId: String)

    // Weekly Data
    fun getWeeklySleepData(): Flow<List<WeeklySleepData>>
    fun getMonthlySleepData(): Flow<List<WeeklySleepData>>

    // Goals
    fun getCurrentGoal(): Flow<SleepGoal?>
    suspend fun setSleepGoal(goal: SleepGoal)
    suspend fun deleteSleepGoal(goalId: String)

    // Analysis
    fun getSleepInsights(): Flow<List<SleepInsight>>
    suspend fun analyzeSleepPatterns()

    // Smart Features
    fun getOptimalWakeupTime(bedtime: LocalDateTime): LocalDateTime
    fun calculateSleepQuality(session: SleepSession): Int
    fun getSleepTrends(): Flow<SleepTrends>
}

data class SleepInsight(
    val type: InsightType,
    val message: String,
    val severity: InsightSeverity,
    val date: LocalDateTime
)

data class SleepTrends(
    val averageDuration: Long,
    val averageQuality: Float,
    val consistencyScore: Int,
    val improvementAreas: List<String>
)

enum class InsightType {
    DURATION, QUALITY, CONSISTENCY, WAKEUP_TIME, BEDTIME
}

enum class InsightSeverity {
    INFO, WARNING, CRITICAL
}