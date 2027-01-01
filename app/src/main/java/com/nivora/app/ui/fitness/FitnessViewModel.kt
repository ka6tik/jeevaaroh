package com.nivora.app.ui.fitness

import androidx.activity.result.ActivityResultLauncher
import androidx.health.connect.client.PermissionController
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.health.HealthConnectManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FitnessUiState(
    val stepsToday: Long = 0,
    val stepGoal: Int = 10000,
    val activeMinutes: Long = 0,
    val activeGoal: Int = 30,
    val heartRateBpm: Int? = null,
    val restingHeartRateBpm: Int? = null,
    val sleepHours: Double? = null,
    val isHealthConnectAvailable: Boolean = false,
    val hasPermissions: Boolean = false
)

@HiltViewModel
class FitnessViewModel @Inject constructor(
    private val healthConnect: HealthConnectManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(FitnessUiState())
    val uiState: StateFlow<FitnessUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val available = healthConnect.isAvailable
            val perms = if (available) healthConnect.hasPermissions() else false
            _uiState.value = _uiState.value.copy(
                isHealthConnectAvailable = available,
                hasPermissions = perms
            )
            if (perms) refresh()
        }
    }

    fun refresh() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(
                    stepsToday          = healthConnect.readTodaySteps(),
                    activeMinutes       = healthConnect.readTodayActiveMinutes(),
                    heartRateBpm        = healthConnect.readLatestHeartRate(),
                    restingHeartRateBpm = healthConnect.readRestingHeartRate(),
                    sleepHours          = healthConnect.readLastNightSleepHours(),
                    hasPermissions      = true
                )
            } catch (_: Exception) {}
        }
    }

    fun requestPermissions(launcher: ActivityResultLauncher<Set<String>>) {
        launcher.launch(healthConnect.permissions)
    }

    fun onPermissionsResult() {
        viewModelScope.launch {
            val granted = healthConnect.hasPermissions()
            _uiState.value = _uiState.value.copy(hasPermissions = granted)
            if (granted) refresh()
        }
    }
}
