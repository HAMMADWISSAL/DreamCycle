package com.example.dreamcycle.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "sleep_sessions")
data class SleepSessionEntity(
    @PrimaryKey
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