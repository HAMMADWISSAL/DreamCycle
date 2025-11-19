package com.example.dreamcycle

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class DreamCycleApplication : Application(), Configuration.Provider {

    // Inject the HiltWorkerFactory
    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    // Provide the Hilt-enabled configuration to WorkManager
    override fun getWorkManagerConfiguration(): Configuration =
        Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
}
