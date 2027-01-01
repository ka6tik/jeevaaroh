package com.nivora.app.data.repository

import com.nivora.app.data.db.MeasurementDao
import com.nivora.app.data.db.entities.MeasurementEntity
import com.nivora.app.domain.model.Measurement
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MeasurementRepository @Inject constructor(
    private val measurementDao: MeasurementDao
) {
    fun observeForUser(userId: String): Flow<List<Measurement>> =
        measurementDao.observeForUser(userId).map { list -> list.map { it.toDomain() } }

    suspend fun getLatest(userId: String): Measurement? =
        measurementDao.getLatestForUser(userId)?.toDomain()

    suspend fun save(measurement: Measurement) {
        measurementDao.insert(measurement.toEntity())
    }
}

private fun MeasurementEntity.toDomain() = Measurement(
    id = id, userId = userId, weightKg = weightKg,
    waistCm = waistCm, hipCm = hipCm,
    measuredAtEpochMs = measuredAt, notes = notes
)

private fun Measurement.toEntity() = MeasurementEntity(
    id = id, userId = userId, weightKg = weightKg,
    waistCm = waistCm, hipCm = hipCm,
    measuredAt = measuredAtEpochMs, notes = notes
)
