package com.nivora.app.data.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// ── M6: Challenges ─────────────────────────────────────────────────────────

@Entity(tableName = "challenges")
data class ChallengeEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val type: String,          // HYDRATION | STEPS | CALORIES | SLEEP | STREAK
    val targetValue: Double,
    val unit: String,
    val durationDays: Int,
    val startedAtMs: Long,
    val completedAtMs: Long?,
    val currentProgress: Double,
    val isActive: Boolean,
    val badgeId: String?
)

@Entity(tableName = "badges")
data class BadgeEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val iconEmoji: String,
    val earnedAtMs: Long,
    val category: String       // HYDRATION | NUTRITION | FITNESS | STREAK | HEALTH
)

// ── M7: Doctors ─────────────────────────────────────────────────────────────

@Entity(tableName = "doctors")
data class DoctorEntity(
    @PrimaryKey val id: String,
    val name: String,
    val specialty: String,
    val clinicName: String,
    val city: String,
    val phone: String,
    val isVerified: Boolean,
    val rating: Float,
    val reviewCount: Int,
    val consultationFee: Int,  // INR
    val availableOnline: Boolean,
    val languages: String,     // comma-separated
    val isFavorite: Boolean
)
