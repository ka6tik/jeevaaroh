package com.nivora.app.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.BuildConfig
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.repository.FoodRepository
import com.nivora.app.domain.model.HealthProfile
import com.nivora.app.domain.usecase.GetHealthProfileUseCase
import com.nivora.app.health.HealthConnectManager
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import javax.inject.Inject

data class HomeUiState(
    val profile: HealthProfile? = null,
    val caloriesConsumed: Int = 0,
    val proteinConsumedG: Int = 0,
    val carbsConsumedG: Int = 0,
    val fatConsumedG: Int = 0,
    val fibreConsumedG: Int = 0,
    val waterConsumedMl: Int = 0,
    val stepsToday: Int = 0,
    val workoutMinutes: Int = 0,
    val dailyTipIndex: Int = 0,
    val notifications: Int = 0,
    val updateAvailable: Boolean = false,
    val updateVersionName: String? = null,
    val showPasswordReminder: Boolean = false
)

private const val VERSION_CHECK_URL = "https://raw.githubusercontent.com/ka6tik/jeevaaroh/main/version.json"

@HiltViewModel
class HomeViewModel @Inject constructor(
    getHealthProfile: GetHealthProfileUseCase,
    private val userPreferences: UserPreferences,
    private val foodRepository: FoodRepository,
    private val healthConnect: HealthConnectManager,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        val dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        _uiState.value = _uiState.value.copy(dailyTipIndex = dayOfYear % DAILY_TIPS.size)

        getHealthProfile().onEach { profile ->
            _uiState.value = _uiState.value.copy(profile = profile)
        }.launchIn(viewModelScope)

        userPreferences.waterMl.onEach { ml ->
            _uiState.value = _uiState.value.copy(waterConsumedMl = ml)
        }.launchIn(viewModelScope)

        userPreferences.currentUserId.filterNotNull().flatMapLatest { uid ->
            combine(
                foodRepository.todayCalories(uid),
                foodRepository.todayProtein(uid),
                foodRepository.todayCarbs(uid),
                foodRepository.todayFat(uid),
                foodRepository.todayFibre(uid)
            ) { cal, pro, carb, fat, fibre ->
                listOf(cal, pro, carb, fat, fibre)
            }
        }.onEach { (cal, pro, carb, fat, fibre) ->
            _uiState.value = _uiState.value.copy(
                caloriesConsumed = cal.toInt(),
                proteinConsumedG = pro.toInt(),
                carbsConsumedG = carb.toInt(),
                fatConsumedG = fat.toInt(),
                fibreConsumedG = fibre.toInt()
            )
        }.launchIn(viewModelScope)

        // Manual steps/minutes from DataStore (updated in real time)
        combine(userPreferences.manualStepsToday, userPreferences.manualMinutesToday) { steps, mins ->
            steps to mins
        }.onEach { (steps, mins) ->
            _uiState.value = _uiState.value.copy(
                stepsToday     = healthConnect.runCatching { readTodaySteps().toInt() }.getOrDefault(0) + steps,
                workoutMinutes = healthConnect.runCatching { readTodayActiveMinutes().toInt() }.getOrDefault(0) + mins
            )
        }.launchIn(viewModelScope)

        // Poll Health Connect every 60s for sensor updates
        viewModelScope.launch {
            while (true) {
                delay(60_000)
                try {
                    val hcSteps = healthConnect.readTodaySteps().toInt()
                    val hcMins  = healthConnect.readTodayActiveMinutes().toInt()
                    val manualSteps = userPreferences.manualStepsToday.first()
                    val manualMins  = userPreferences.manualMinutesToday.first()
                    _uiState.value = _uiState.value.copy(
                        stepsToday     = hcSteps + manualSteps,
                        workoutMinutes = hcMins  + manualMins
                    )
                } catch (_: Exception) { }
            }
        }

        checkForUpdate()
        checkReminders()
    }

    private fun checkReminders() {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val ninetyDaysMs = 90L * 24 * 60 * 60 * 1000
            userPreferences.lastPasswordMs.collect { lastPw ->
                // Only remind if a password was recorded at least once AND it's old
                if (lastPw > 0L && (now - lastPw) > ninetyDaysMs) {
                    _uiState.value = _uiState.value.copy(showPasswordReminder = true)
                } else {
                    _uiState.value = _uiState.value.copy(showPasswordReminder = false)
                }
            }
        }
    }

    private fun checkForUpdate() {
        viewModelScope.launch {
            try {
                val json = withContext(Dispatchers.IO) {
                    URL(VERSION_CHECK_URL).openStream().bufferedReader().use { it.readText() }
                }
                val obj = JSONObject(json)
                val serverCode = obj.getInt("versionCode")
                val serverName = obj.getString("versionName")
                if (serverCode > BuildConfig.VERSION_CODE) {
                    _uiState.value = _uiState.value.copy(
                        updateAvailable = true,
                        updateVersionName = serverName
                    )
                }
            } catch (_: Exception) { /* network unavailable or same version — ignore */ }
        }
    }

    fun dismissUpdate() {
        _uiState.value = _uiState.value.copy(updateAvailable = false)
    }

    fun dismissPasswordReminder() {
        _uiState.value = _uiState.value.copy(showPasswordReminder = false)
    }

    fun addWater(ml: Int) {
        viewModelScope.launch { userPreferences.addWater(ml) }
    }

    companion object {
        val DAILY_TIPS = listOf(
            "Including one serving of dal (lentils) in your meal provides excellent protein and fibre.",
            "Fruit such as guava or papaya is an affordable, locally available source of vitamin C.",
            "Drinking water before a meal can help you feel more satisfied without eating more.",
            "A 20-minute walk after dinner is one of the most effective habits for blood sugar management.",
            "Replacing white rice with a small portion of millets like jowar or bajra adds useful fibre."
        )
    }
}

