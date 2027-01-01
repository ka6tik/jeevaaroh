package com.nivora.app.data.db.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.Sex

@Entity(
    tableName = "users",
    indices = [Index(value = ["email"], unique = true)]
)
data class UserEntity(
    @PrimaryKey val id: String,               // UUID string
    val name: String,
    val email: String,
    val phone: String?,
    val dateOfBirth: Long,                    // epoch millis
    val sex: Sex,
    val genderIdentity: String?,
    val heightCm: Double,
    val country: String,
    val state: String,
    val city: String?,
    val foodPreference: FoodPreference,
    val allergies: String,                    // JSON array of strings
    val activityLevel: ActivityLevel,
    val fitnessGoal: FitnessGoal,
    val createdAt: Long,
    val updatedAt: Long,
    val avatarUri: String? = null,
    val whatsapp: String? = null,
    val instagram: String? = null,
    val facebook: String? = null,
    val youtube: String? = null
)
