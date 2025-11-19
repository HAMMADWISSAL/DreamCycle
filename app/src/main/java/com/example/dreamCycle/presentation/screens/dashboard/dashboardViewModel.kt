package com.example.dreamcycle.presentation.screens.dashboard

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dreamcycle.domain.model.SleepSession
import com.example.dreamcycle.domain.model.WeeklySleepData
import com.example.dreamcycle.domain.repository.SleepRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.TemporalQueries.localDate
import javax.inject.Inject

// 1. Defines the data structure that the UI will observe.
data class DashboardUiState(
    val sleepSessions: List<SleepSession> = emptyList(),
    val weeklyData: List<WeeklySleepData> = emptyList(),
    val isLoading: Boolean = false
)

// 2. The ViewModel, responsible for preparing and managing data for the DashboardScreen.
@RequiresApi(Build.VERSION_CODES.O) // Needed because of LocalDateTime and LocalDate
@HiltViewModel
class DashboardViewModel @Inject constructor(
    // Hilt will provide the instance of your SleepRepository.
    private val sleepRepository: SleepRepository
) : ViewModel() {

    // 3. Exposes the UI state to the screen in a lifecycle-aware manner.
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState = _uiState.asStateFlow()

    // 4. The init block is called when the ViewModel is first created.
    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            // Set loading state to true so the UI can show a spinner if needed.
            _uiState.value = DashboardUiState(isLoading = true)

            // --- Placeholder Data Logic ---
            // This section creates fake data. In the future, you will replace this
            // with calls to your sleepRepository to get real data from the database.
            // For example: `val realSessions = sleepRepository.getAllSessions()`

            // Placeholder for a single sleep session.
            val placeholderSessions = listOf(
                SleepSession(
                    id = 1,
                    startTime = LocalDateTime.now().minusHours(8),
                    endTime = LocalDateTime.now(),
                    duration = 480, // 8 hours in minutes
                    quality = 4,
                )
            )

            // Placeholder for the weekly chart data.
            val placeholderWeeklyData = listOf(
                WeeklySleepData(dayOfWeek = "Mon", duration = 450, quality = 4, deepSleepPercent = 25, date = localDate()),
                WeeklySleepData(dayOfWeek = "Tue", duration = 420, quality = 3, deepSleepPercent = 20, date = localDate()),
                WeeklySleepData(dayOfWeek = "Wed", duration = 480, quality = 5, deepSleepPercent = 30, date = localDate()),
                WeeklySleepData(dayOfWeek = "Thu", duration = 460, quality = 4, deepSleepPercent = 25, date = localDate()),
                WeeklySleepData(dayOfWeek = "Fri", duration = 500, quality = 5, deepSleepPercent = 35, date = localDate()),
                WeeklySleepData(dayOfWeek = "Sat", duration = 360, quality = 2, deepSleepPercent = 15, date = localDate()),
                WeeklySleepData(dayOfWeek = "Sun", duration = 470, quality = 4, deepSleepPercent = 28, date = localDate())
            )

            // Update the UI state with the generated placeholder data.
            _uiState.value = DashboardUiState(
                sleepSessions = placeholderSessions,
                weeklyData = placeholderWeeklyData,
                isLoading = false
            )
        }
    }
}
