package com.nivora.app.data.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "lab_reports",
    foreignKeys = [ForeignKey(
        entity     = UserEntity::class,
        parentColumns = ["id"],
        childColumns  = ["userId"],
        onDelete   = ForeignKey.CASCADE
    )],
    indices = [Index("userId")]
)
data class LabReportEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val reportName: String,      // e.g. "CBC 2027-01-01"
    val reportDateMs: Long,
    val labName: String,
    val uploadedAtMs: Long,
    // File stored in app private files dir — never in external storage
    val localFilePath: String,
    val ocrText: String,         // raw extracted text (trimmed, no PII beyond what user uploaded)
    val status: String           // PENDING | PARSED | ERROR
)

@Entity(
    tableName = "lab_biomarkers",
    foreignKeys = [ForeignKey(
        entity     = LabReportEntity::class,
        parentColumns = ["id"],
        childColumns  = ["reportId"],
        onDelete   = ForeignKey.CASCADE
    )],
    indices = [Index("reportId")]
)
data class LabBiomarkerEntity(
    @PrimaryKey val id: String,
    val reportId: String,
    val name: String,            // "Haemoglobin"
    val value: Double,
    val unit: String,            // "g/dL"
    val refLow: Double?,
    val refHigh: Double?,
    val status: String,          // LOW | NORMAL | HIGH | CRITICAL_LOW | CRITICAL_HIGH
    val interpretation: String   // plain-language explanation (non-diagnostic)
)
