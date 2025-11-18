package com.example.dreamCycle.presentation.screens.dashboard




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
import com.example.dreamCycle.presentation.viewModel.SleepTrackerViewModel

@Composable
fun DashboardScreen(
    viewModel: SleepTrackerViewModel = hiltViewModel(),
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
                // En-tête
                Text(
                    text = "Tableau de bord",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Résumé quotidien
                DailySummaryCard(uiState.sleepSessions.firstOrNull())

                Spacer(modifier = Modifier.height(16.dp))

                // Graphique durée hebdomadaire
                WeeklySleepChartCard(uiState.weeklyData)

                Spacer(modifier = Modifier.height(16.dp))

                // Graphique qualité
                SleepQualityChartCard(uiState.weeklyData)

                Spacer(modifier = Modifier.height(16.dp))

                // Insights
                InsightsCard(uiState.weeklyData)
            }
        }

        // Bouton flottant
        FloatingActionButton(
            onClick = {
                // Ouvrir dialog pour ajouter session
            },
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

            WeeklySleepDurationChart(
                weeklyData = weeklyData,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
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

            SleepQualityTrendChart(
                weeklyData = weeklyData,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }
    }
}