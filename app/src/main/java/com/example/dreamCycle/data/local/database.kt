package com.example.dreamcycle.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.dreamcycle.data.local.entity.SleepSessionEntity
import com.example.dreamcycle.data.local.doa.SleepSessionDao

@Database(
    entities = [SleepSessionEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class DreamCycleDatabase : RoomDatabase() {
    abstract fun sleepSessionDao(): SleepSessionDao

    companion object {
        @Volatile
        private var INSTANCE: DreamCycleDatabase? = null

        fun getInstance(context: Context): DreamCycleDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DreamCycleDatabase::class.java,
                    "dream_cycle_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}