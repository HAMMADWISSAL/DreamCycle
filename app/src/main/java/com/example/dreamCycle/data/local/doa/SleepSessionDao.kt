package com.example.dreamCycle.data.local.dao

import androidx.room.*
import com.example.dreamCycle.data.local.entity.SleepSessionEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

@Dao
interface SleepSessionDao {
    @Query("SELECT * FROM sleep_sessions ORDER BY startTime DESC")
    fun getAllSessions(): Flow<List<SleepSessionEntity>>

    @Query("SELECT * FROM sleep_sessions WHERE startTime BETWEEN :startDate AND :endDate ORDER BY startTime DESC")
    fun getSessionsBetweenDates(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<SleepSessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: SleepSessionEntity)

    @Update
    suspend fun updateSession(session: SleepSessionEntity)

    @Query("DELETE FROM sleep_sessions WHERE id = :sessionId")
    suspend fun deleteSessionById(sessionId: String)
}