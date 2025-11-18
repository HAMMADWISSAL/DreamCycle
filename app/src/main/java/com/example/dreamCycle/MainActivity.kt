package com.example.dreamCycle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.dreamCycle.ui.theme.DreamCycleTheme
import com.example.dreamCycle.presentation.navigation.DreamCycleNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize notification channels
        initializeNotificationChannels()

        setContent {
            DreamCycleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    DreamCycleNavHost(navController = navController)
                }
            }
        }
    }

    private fun initializeNotificationChannels() {
        // This will be handled by DreamCycleNotificationManager
        // Channels are created when the first notification is shown
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clean up any resources if needed
    }
}