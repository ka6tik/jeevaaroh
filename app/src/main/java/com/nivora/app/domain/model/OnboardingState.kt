package com.nivora.app.domain.model

import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.Sex

data class OnboardingState(
    // Step 1: Registration
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val phone: String = "",

    // Step 2: Profile
    val dateOfBirthEpochMs: Long? = null,
    val sex: Sex = Sex.PREFER_NOT_TO_SAY,
    val genderIdentity: String = "",
    val country: String = "India",
    val state: String = "",
    val city: String = "",

    // Step 3: Measurements
    val heightCm: Double? = null,
    val weightKg: Double? = null,
    val waistCm: Double? = null,
    val hipCm: Double? = null,
    val heightUnit: HeightUnit = HeightUnit.CM,
    val weightUnit: WeightUnit = WeightUnit.KG,

    // Step 4: Goals
    val foodPreference: FoodPreference = FoodPreference.VEGETARIAN,
    val allergies: List<String> = emptyList(),
    val activityLevel: ActivityLevel = ActivityLevel.SEDENTARY,
    val fitnessGoal: FitnessGoal = FitnessGoal.MAINTAIN
)

enum class HeightUnit { CM, FEET_INCHES }
enum class WeightUnit { KG, LBS }
