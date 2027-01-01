package com.nivora.app.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.domain.model.OnboardingState
import com.nivora.app.domain.usecase.SaveUserProfileUseCase
import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.Sex
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val saveProfile: SaveUserProfileUseCase,
    prefs: UserPreferences
) : ViewModel() {

    val isOnboarded = prefs.isOnboarded.stateIn(viewModelScope, SharingStarted.Eagerly, false)

    private val _state = MutableStateFlow(OnboardingState())
    val state: StateFlow<OnboardingState> = _state.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    private val _saveError = MutableStateFlow<String?>(null)
    val saveError: StateFlow<String?> = _saveError.asStateFlow()

    fun updateName(v: String) = _state.update { it.copy(name = v) }
    fun updateEmail(v: String) = _state.update { it.copy(email = v) }
    fun updatePassword(v: String) = _state.update { it.copy(password = v) }
    fun updatePhone(v: String) = _state.update { it.copy(phone = v) }
    fun updateDob(epochMs: Long) = _state.update { it.copy(dateOfBirthEpochMs = epochMs) }
    fun updateSex(v: Sex) = _state.update { it.copy(sex = v) }
    fun updateGenderIdentity(v: String) = _state.update { it.copy(genderIdentity = v) }
    fun updateState(v: String) = _state.update { it.copy(state = v) }
    fun updateCity(v: String) = _state.update { it.copy(city = v) }
    fun updateHeightCm(v: Double?) = _state.update { it.copy(heightCm = v) }
    fun updateWeightKg(v: Double?) = _state.update { it.copy(weightKg = v) }
    fun updateWaistCm(v: Double?) = _state.update { it.copy(waistCm = v) }
    fun updateHipCm(v: Double?) = _state.update { it.copy(hipCm = v) }
    fun updateFoodPreference(v: FoodPreference) = _state.update { it.copy(foodPreference = v) }
    fun updateAllergies(v: List<String>) = _state.update { it.copy(allergies = v) }
    fun updateActivityLevel(v: ActivityLevel) = _state.update { it.copy(activityLevel = v) }
    fun updateFitnessGoal(v: FitnessGoal) = _state.update { it.copy(fitnessGoal = v) }

    fun completeOnboarding(onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isSaving.value = true
            _saveError.value = null
            runCatching { saveProfile(_state.value) }
                .onSuccess { onSuccess() }
                .onFailure { _saveError.value = it.message ?: "Failed to save profile" }
            _isSaving.value = false
        }
    }
}
