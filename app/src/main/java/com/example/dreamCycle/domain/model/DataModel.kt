package com.example.dreamcycle.domain.model

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dreamcycle.domain.repository.SleepInsight
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.TemporalQuery

data class SleepSession @RequiresApi(Build.VERSION_CODES.O) constructor(
    val id: Int,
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
    val date: TemporalQuery<LocalDate?>?,
    val dayOfWeek: String,
    val duration: Long,
    val quality: Int,
    val deepSleepPercent: Int
)

data class DreamCycleState(
    val sleepSessions: List<SleepSession> = emptyList(),
    val weeklyData: List<WeeklySleepData> = emptyList(),
    val currentGoal: SleepGoal? = null,
    val isLoading: Boolean = false,
    val insights: List<SleepInsight> = emptyList()
)

enum class SleepQuality {
    POOR, FAIR, GOOD, VERY_GOOD, EXCELLENT
}

enum class WakeupMoment {
    DEEP_PHASE, LIGHT_PHASE, OPTIMAL, FORCED
}

// ... other code

@Composable
fun DailySummaryCard(sleepSession: SleepSession?) {
    // TODO: Implement the UI for the daily summary card
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Résumé Quotidien", style = MaterialTheme.typography.titleMedium)
            if (sleepSession != null) {
                Text(text = "Dernière session: ${sleepSession.duration} heures")
            } else {
                Text(text = "Aucune session de sommeil enregistrée.")
            }
        }
    }
}

@Composable
fun WeeklySleepDurationChart(weeklyData: List<WeeklySleepData>, modifier: Modifier = Modifier) {
    // TODO: Implement the actual chart using MPAndroidChart or another library
    Box(modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        Text("Graphique de la durée du sommeil", modifier = Modifier.align(
            Alignment.Center
        ))
    }
}

@Composable
fun SleepQualityTrendChart(weeklyData: List<WeeklySleepData>, modifier: Modifier = Modifier) {
    // TODO: Implement the actual chart
    Box(modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        Text("Graphique de la qualité du sommeil", modifier = Modifier.align(
            Alignment.Center
        ))
    }
}

@Composable
fun InsightsCard(weeklyData: List<WeeklySleepData>) {
    // TODO: Implement the UI for insights
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Analyses", style = MaterialTheme.typography.titleMedium)
            Text(text = "Vous dormez en moyenne X heures par nuit.")
        }
    }
}
