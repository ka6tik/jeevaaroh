package com.nivora.app.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.repository.MeasurementRepository
import com.nivora.app.data.repository.UserRepository
import com.nivora.app.domain.model.HealthProfile
import com.nivora.app.domain.model.Measurement
import com.nivora.app.domain.usecase.GetHealthProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    getHealthProfile: GetHealthProfileUseCase,
    private val userRepository: UserRepository,
    private val measurementRepository: MeasurementRepository
) : ViewModel() {
    val profile: StateFlow<HealthProfile?> = getHealthProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // All measurements for the current user — drives the monthly graph
    val measurements = profile
        .flatMapLatest { p ->
            if (p == null) flowOf(emptyList())
            else measurementRepository.observeForUser(p.user.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateProfile(
        name: String,
        avatarUri: String?,
        whatsapp: String?,
        instagram: String?,
        facebook: String?,
        youtube: String?,
        dateOfBirthEpochMs: Long? = null,
        heightCm: Double? = null
    ) {
        val current = profile.value?.user ?: return
        viewModelScope.launch {
            userRepository.save(
                current.copy(
                    name = name.ifBlank { current.name },
                    avatarUri = avatarUri,
                    whatsapp = whatsapp?.takeIf { it.isNotBlank() },
                    instagram = instagram?.takeIf { it.isNotBlank() },
                    facebook = facebook?.takeIf { it.isNotBlank() },
                    youtube = youtube?.takeIf { it.isNotBlank() },
                    dateOfBirthEpochMs = dateOfBirthEpochMs ?: current.dateOfBirthEpochMs,
                    heightCm = heightCm ?: current.heightCm
                ),
                isNew = false
            )
        }
    }

    fun saveMeasurement(weightKg: Double, waistCm: Double?, hipCm: Double?) {
        val userId = profile.value?.user?.id ?: return
        viewModelScope.launch {
            measurementRepository.save(
                Measurement(
                    id = UUID.randomUUID().toString(),
                    userId = userId,
                    weightKg = weightKg,
                    waistCm = waistCm,
                    hipCm = hipCm,
                    measuredAtEpochMs = System.currentTimeMillis(),
                    notes = null
                )
            )
        }
    }
}
