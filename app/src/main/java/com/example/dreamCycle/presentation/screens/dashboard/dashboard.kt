package com.example.dreamcycle.presentation.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dreamcycle.domain.model.SleepSession
import com.example.dreamcycle.domain.model.WeeklySleepData
// CORRECTED: Import the chart composables from the correct package
import com.example.dreamcycle.presentation.compenent.charts.SleepDurationChart
import com.example.dreamcycle.presentation.compenent.charts.SleepQualityChart

@Composable
fun DashboardScreen(
    viewModel: Modifier = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Text(
                    text = "Tableau de bord",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                DailySummaryCard(uiState.sleepSessions.firstOrNull())
                Spacer(modifier = Modifier.height(16.dp))
                WeeklySleepChartCard(uiState.weeklyData)
                Spacer(modifier = Modifier.height(16.dp))
                SleepQualityChartCard(uiState.weeklyData)
                Spacer(modifier = Modifier.height(16.dp))
                InsightsCard(uiState.weeklyData)
            }
        }

        FloatingActionButton(
            onClick = { /* TODO: Open dialog to add session */ },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(Icons.Default.Add, contentDescription = "Ajouter session")
        }
    }
}

@Composable
fun WeeklySleepChartCard(weeklyData: List<WeeklySleepData>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Durée de sommeil (heures)",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            // CORRECTED: Use the correct composable name
            SleepDurationChart(
                weeklyData = weeklyData,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }
    }
}

@Composable
fun DailySummaryCard(sleepSession: SleepSession?) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Résumé Quotidien", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            if (sleepSession != null) {
                // CORRECTED: Convert duration to hours for display
                val durationInHours = sleepSession.duration / 60.0
                Text(text = "Dernière session : ${String.format("%.1f", durationInHours)} heures")
                Text(text = "Qualité : ${sleepSession.quality}/5")
            } else {
                Text(text = "Aucune session de sommeil enregistrée.")
            }
        }
    }
}

@Composable
fun InsightsCard(weeklyData: List<WeeklySleepData>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Analyses", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            val averageSleep = if (weeklyData.isNotEmpty()) {
                weeklyData.sumOf { it.duration } / weeklyData.size / 60.0
            } else {
                0.0
            }
            Text(text = "Vous dormez en moyenne ${String.format("%.1f", averageSleep)} heures par nuit cette semaine.")
        }
    }
}

@Composable
fun SleepQualityChartCard(weeklyData: List<WeeklySleepData>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Qualité de sommeil",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            // CORRECTED: Use the correct composable name
            SleepQualityChart(
                weeklyData = weeklyData,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }
    }
}
