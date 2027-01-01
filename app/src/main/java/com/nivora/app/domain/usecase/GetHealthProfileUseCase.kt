package com.nivora.app.domain.usecase

import com.nivora.app.data.repository.MeasurementRepository
import com.nivora.app.data.repository.UserRepository
import com.nivora.app.domain.model.HealthProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetHealthProfileUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val measurementRepository: MeasurementRepository,
    private val calculateMetrics: CalculateHealthMetricsUseCase
) {
    operator fun invoke(): Flow<HealthProfile?> =
        userRepository.currentUser.flatMapLatest { user ->
            if (user == null) {
                // Fall back to first user in DB in case currentUserId pref wasn't set
                return@flatMapLatest userRepository.observeFirst().flatMapLatest { fallback ->
                    if (fallback == null) return@flatMapLatest flowOf(null)
                    measurementRepository.observeForUser(fallback.id).map { measurements ->
                        val latest = measurements.firstOrNull()
                        val weight = latest?.weightKg ?: 70.0
                        calculateMetrics(fallback, weight, latest?.waistCm, latest?.hipCm)
                    }
                }
            }
            measurementRepository.observeForUser(user.id).map { measurements ->
                val latest = measurements.firstOrNull()
                // Use 70 kg default so profile always renders after onboarding
                val weight = latest?.weightKg ?: 70.0
                calculateMetrics(user, weight, latest?.waistCm, latest?.hipCm)
            }
        }
}
