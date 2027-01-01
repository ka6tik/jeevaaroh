package com.nivora.app.data.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "measurements",
    foreignKeys = [ForeignKey(
        entity = UserEntity::class,
        parentColumns = ["id"],
        childColumns = ["userId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("userId"), Index("measuredAt")]
)
data class MeasurementEntity(
    @PrimaryKey val id: String,               // UUID string
    val userId: String,
    val weightKg: Double,
    val waistCm: Double?,
    val hipCm: Double?,
    val measuredAt: Long,                     // epoch millis
    val notes: String?
)
