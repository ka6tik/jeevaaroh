package com.nivora.app.domain.model

import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.Sex

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String?,
    val dateOfBirthEpochMs: Long,
    val sex: Sex,
    val genderIdentity: String?,
    val heightCm: Double,
    val country: String,
    val state: String,
    val city: String?,
    val foodPreference: FoodPreference,
    val allergies: List<String>,
    val activityLevel: ActivityLevel,
    val fitnessGoal: FitnessGoal,
    val avatarUri: String? = null,
    val whatsapp: String? = null,
    val instagram: String? = null,
    val facebook: String? = null,
    val youtube: String? = null
)
