package com.nivora.app.domain.model

import com.nivora.app.health.BmiCategory
import com.nivora.app.health.CalorieTarget
import com.nivora.app.health.MacroTargets

data class HealthProfile(
    val user: User,
    val latestWeightKg: Double,
    val latestWaistCm: Double?,
    val latestHipCm: Double?,
    val bmi: Double,
    val bmiCategory: BmiCategory,
    val bmr: Double,
    val tdee: Double,
    val calorieTarget: CalorieTarget,
    val macros: MacroTargets,
    val waterTargetMl: Int
)
