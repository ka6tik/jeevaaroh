package com.nivora.app.domain.usecase

import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.repository.MeasurementRepository
import com.nivora.app.data.repository.UserRepository
import com.nivora.app.domain.model.Measurement
import com.nivora.app.domain.model.OnboardingState
import com.nivora.app.domain.model.User
import java.util.UUID
import javax.inject.Inject

class SaveUserProfileUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val measurementRepository: MeasurementRepository,
    private val prefs: UserPreferences
) {
    suspend operator fun invoke(state: OnboardingState) {
        val userId = UUID.randomUUID().toString()
        val user = User(
            id = userId,
            name = state.name,
            email = state.email,
            phone = state.phone.takeIf { it.isNotBlank() },
            dateOfBirthEpochMs = state.dateOfBirthEpochMs ?: System.currentTimeMillis(),
            sex = state.sex,
            genderIdentity = state.genderIdentity.takeIf { it.isNotBlank() },
            heightCm = state.heightCm ?: 170.0,
            country = state.country,
            state = state.state,
            city = state.city.takeIf { it.isNotBlank() },
            foodPreference = state.foodPreference,
            allergies = state.allergies,
            activityLevel = state.activityLevel,
            fitnessGoal = state.fitnessGoal
        )
        userRepository.save(user, isNew = true)

        val weightKg = state.weightKg
        if (weightKg != null) {
            measurementRepository.save(
                Measurement(
                    id = UUID.randomUUID().toString(),
                    userId = userId,
                    weightKg = weightKg,
                    waistCm = state.waistCm,
                    hipCm = state.hipCm,
                    measuredAtEpochMs = System.currentTimeMillis(),
                    notes = null
                )
            )
        }

        prefs.setOnboarded(true)
        prefs.recordPasswordChanged()  // seeds the 90-day password reminder clock
    }
}
