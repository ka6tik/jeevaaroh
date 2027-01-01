package com.nivora.app.health

import android.content.Context
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.SleepSessionRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.RestingHeartRateRecord
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.Instant
import java.time.temporal.ChronoUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HealthConnectManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val client by lazy { HealthConnectClient.getOrCreate(context) }

    val isAvailable: Boolean
        get() = HealthConnectClient.getSdkStatus(context) == HealthConnectClient.SDK_AVAILABLE

    val permissions = setOf(
        HealthPermission.getReadPermission(StepsRecord::class),
        HealthPermission.getReadPermission(ActiveCaloriesBurnedRecord::class),
        HealthPermission.getReadPermission(HeartRateRecord::class),
        HealthPermission.getReadPermission(RestingHeartRateRecord::class),
        HealthPermission.getReadPermission(SleepSessionRecord::class)
    )

    suspend fun hasPermissions(): Boolean {
        if (!isAvailable) return false
        return client.permissionController.getGrantedPermissions().containsAll(permissions)
    }

    suspend fun readTodaySteps(): Long {
        if (!isAvailable || !hasPermissions()) return 0L
        val now = Instant.now()
        val start = now.truncatedTo(ChronoUnit.DAYS)
        val response = client.readRecords(
            ReadRecordsRequest(StepsRecord::class, TimeRangeFilter.between(start, now))
        )
        return response.records.sumOf { it.count }
    }

    suspend fun readTodayActiveMinutes(): Long {
        if (!isAvailable || !hasPermissions()) return 0L
        val now = Instant.now()
        val start = now.truncatedTo(ChronoUnit.DAYS)
        val response = client.readRecords(
            ReadRecordsRequest(ActiveCaloriesBurnedRecord::class, TimeRangeFilter.between(start, now))
        )
        // rough estimate: 4 kcal/min active burn
        return response.records.sumOf { it.energy.inKilocalories.toLong() / 4 }
    }

    /** Returns latest heart rate sample in bpm, or null. */
    suspend fun readLatestHeartRate(): Int? {
        if (!isAvailable || !hasPermissions()) return null
        val now = Instant.now()
        val start = now.minus(24, ChronoUnit.HOURS)
        val response = client.readRecords(
            ReadRecordsRequest(HeartRateRecord::class, TimeRangeFilter.between(start, now))
        )
        return response.records.lastOrNull()?.samples?.lastOrNull()?.beatsPerMinute?.toInt()
    }

    /** Returns resting heart rate in bpm, or null. */
    suspend fun readRestingHeartRate(): Int? {
        if (!isAvailable || !hasPermissions()) return null
        val now = Instant.now()
        val start = now.minus(7, ChronoUnit.DAYS)
        val response = client.readRecords(
            ReadRecordsRequest(RestingHeartRateRecord::class, TimeRangeFilter.between(start, now))
        )
        return response.records.lastOrNull()?.beatsPerMinute?.toInt()
    }

    /** Returns last night's sleep in hours, or null. */
    suspend fun readLastNightSleepHours(): Double? {
        if (!isAvailable || !hasPermissions()) return null
        val now = Instant.now()
        val start = now.minus(24, ChronoUnit.HOURS)
        val response = client.readRecords(
            ReadRecordsRequest(SleepSessionRecord::class, TimeRangeFilter.between(start, now))
        )
        val totalMs = response.records.sumOf {
            it.endTime.toEpochMilli() - it.startTime.toEpochMilli()
        }
        return if (totalMs > 0) totalMs / 3_600_000.0 else null
    }
}
