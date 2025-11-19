package com.example.dreamcycle.presentation.viewModel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dreamcycle.domain.model.*
import com.example.dreamcycle.domain.repository.SleepRepository
import com.example.dreamCycle.worker.ReminderScheduler
import com.example.dreamcycle.domain.model.DreamCycleState
import com.example.dreamcycle.domain.model.SleepGoal
import com.example.dreamcycle.domain.model.SleepSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.ZoneOffset
import javax.inject.Inject

@HiltViewModel
class DreamCycleViewModel @Inject constructor(
    private val repository: SleepRepository,
    private val reminderScheduler: ReminderScheduler
) : ViewModel() {

    private val _uiState = MutableStateFlow(DreamCycleState())
    val uiState: StateFlow<DreamCycleState> = _uiState.asStateFlow()

    private val _navigationEvent = MutableStateFlow<String?>(null)
    val navigationEvent: StateFlow<String?> = _navigationEvent.asStateFlow()

    init {
        loadSleepData()
        loadSleepInsights()
    }

    private fun loadSleepData() {
        viewModelScope.launch {
            repository.getSleepSessions().collect { sessions ->
                _uiState.update { it.copy(sleepSessions = sessions) }
            }
        }

        viewModelScope.launch {
            repository.getWeeklySleepData().collect { weeklyData ->
                _uiState.update { it.copy(weeklyData = weeklyData) }
            }
        }

        viewModelScope.launch {
            repository.getCurrentGoal().collect { goal ->
                _uiState.update { it.copy(currentGoal = goal) }
            }
        }
    }

    private fun loadSleepInsights() {
        viewModelScope.launch {
            repository.getSleepInsights().collect { insights ->
                _uiState.update { it.copy(insights = insights) }
            }
        }
    }

    fun addSleepSession(session: SleepSession) {
        viewModelScope.launch {
            repository.addSleepSession(session)
        }
    }

    fun updateSleepSession(session: SleepSession) {
        viewModelScope.launch {
            repository.updateSleepSession(session)
        }
    }

    fun deleteSleepSession(sessionId: String) {
        viewModelScope.launch {
            repository.deleteSleepSession(sessionId)
        }
    }

    fun setSleepGoal(goal: SleepGoal) {
        viewModelScope.launch {
            repository.setSleepGoal(goal)
        }
    }

    fun scheduleBedtimeReminder(hour: Int, minute: Int) {
        reminderScheduler.scheduleBedtimeReminder(hour, minute)
    }

    fun scheduleWakeupReminder(hour: Int, minute: Int) {
        reminderScheduler.scheduleWakeupReminder(hour, minute)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun scheduleSmartWakeup(bedtime: LocalDateTime, minSleepHours: Int = 6) {
        reminderScheduler.scheduleSmartWakeup(bedtime.toEpochSecond(ZoneOffset.UTC) * 1000, minSleepHours)
    }

    fun calculateOptimalWakeup(bedtime: LocalDateTime): LocalDateTime {
        return repository.getOptimalWakeupTime(bedtime)
    }

    fun analyzeSleepPatterns() {
        viewModelScope.launch {
            repository.analyzeSleepPatterns()
        }
    }

    fun clearNavigationEvent() {
        _navigationEvent.value = null
    }

    fun navigateTo(destination: String) {
        _navigationEvent.value = destination
    }
}