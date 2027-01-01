package com.nivora.app.ui.food

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.db.entities.FoodItemEntity
import com.nivora.app.data.db.entities.FoodLogEntity
import com.nivora.app.data.repository.FoodRepository
import com.nivora.app.domain.usecase.GetHealthProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class FoodUiState(
    val searchQuery: String = "",
    val searchResults: List<FoodItemEntity> = emptyList(),
    val todayLogs: List<FoodLogEntity> = emptyList(),
    val selectedMealType: String = "BREAKFAST",
    val totalCaloriesToday: Float = 0f,
    val totalProteinToday: Float = 0f,
    val totalCarbsToday: Float = 0f,
    val totalFatToday: Float = 0f,
    val totalFibreToday: Float = 0f,
    val proteinTargetG: Int = 100,
    val carbsTargetG: Int = 180,
    val fatTargetG: Int = 60,
    val fibreTargetG: Int = 30
)

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class FoodViewModel @Inject constructor(
    private val foodRepository: FoodRepository,
    private val userPreferences: UserPreferences,
    private val getHealthProfile: GetHealthProfileUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(FoodUiState())
    val uiState: StateFlow<FoodUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    private var currentUserId: String? = null

    init {
        userPreferences.currentUserId.onEach { currentUserId = it }.launchIn(viewModelScope)

        // Populate macro targets from health profile
        getHealthProfile().filterNotNull().onEach { profile ->
            _uiState.value = _uiState.value.copy(
                proteinTargetG = profile.macros.proteinG,
                carbsTargetG = profile.macros.carbsG,
                fatTargetG = profile.macros.fatG,
                fibreTargetG = profile.macros.fibreG
            )
        }.launchIn(viewModelScope)

        _searchQuery.debounce(300).flatMapLatest { q ->
            foodRepository.searchFoods(q)
        }.onEach { results ->
            _uiState.value = _uiState.value.copy(searchResults = results)
        }.launchIn(viewModelScope)

        userPreferences.currentUserId.filterNotNull().flatMapLatest { uid ->
            combine(
                foodRepository.todayLogs(uid),
                foodRepository.todayCalories(uid),
                foodRepository.todayProtein(uid),
                foodRepository.todayCarbs(uid),
                foodRepository.todayFat(uid),
                foodRepository.todayFibre(uid)
            ) { arr ->
                val logs = @Suppress("UNCHECKED_CAST") (arr[0] as List<FoodLogEntity>)
                val cal = arr[1] as Float
                val pro = arr[2] as Float
                val carb = arr[3] as Float
                val fat = arr[4] as Float
                val fibre = arr[5] as Float
                _uiState.value.copy(
                    todayLogs = logs,
                    totalCaloriesToday = cal,
                    totalProteinToday = pro,
                    totalCarbsToday = carb,
                    totalFatToday = fat,
                    totalFibreToday = fibre
                )
            }
        }.onEach { newState ->
            _uiState.value = newState
        }.launchIn(viewModelScope)
    }

    fun search(q: String) {
        _uiState.value = _uiState.value.copy(searchQuery = q, searchResults = if (q.isEmpty()) emptyList() else _uiState.value.searchResults)
        _searchQuery.value = q
    }

    fun selectMealType(type: String) {
        _uiState.value = _uiState.value.copy(selectedMealType = type)
    }

    fun logFood(item: FoodItemEntity, servings: Float = 1f) {
        val uid = currentUserId ?: return
        viewModelScope.launch {
            foodRepository.logFood(uid, item, _uiState.value.selectedMealType, servings)
        }
    }

    fun logScannedFood(detected: DetectedFood) {
        val uid = currentUserId ?: return
        viewModelScope.launch {
            val log = FoodLogEntity(
                id = UUID.randomUUID().toString(),
                userId = uid,
                foodItemId = "SCAN_${UUID.randomUUID()}",
                foodName = detected.name,
                mealType = _uiState.value.selectedMealType,
                servings = 1f,
                servingSizeG = detected.estimatedWeightG,
                caloriesKcal = detected.caloriesKcal,
                proteinG = detected.proteinG,
                carbsG = detected.carbsG,
                fatG = detected.fatG,
                fibreG = 2f, // AI scan doesn't return fibre; use safe default
                loggedAt = System.currentTimeMillis()
            )
            foodRepository.insertLog(log)
        }
    }

    fun deleteLog(log: FoodLogEntity) {
        viewModelScope.launch { foodRepository.deleteLog(log) }
    }
}
