package com.nivora.app.domain.usecase

import com.nivora.app.domain.model.HealthProfile
import com.nivora.app.domain.model.User
import com.nivora.app.health.HealthCalculator
import com.nivora.app.health.Sex
import java.util.Calendar
import javax.inject.Inject

class CalculateHealthMetricsUseCase @Inject constructor() {
    operator fun invoke(user: User, weightKg: Double, waistCm: Double?, hipCm: Double?): HealthProfile {
        val ageYears = ageFromEpochMs(user.dateOfBirthEpochMs)
        val bmr = HealthCalculator.bmrMifflinStJeor(weightKg, user.heightCm, ageYears, user.sex)
        val tdee = HealthCalculator.tdee(bmr, user.activityLevel)
        val calorieTarget = HealthCalculator.calorieTarget(tdee, user.fitnessGoal, user.sex)
        val macros = HealthCalculator.macroTargets(weightKg, calorieTarget.calories.toDouble(), user.sex, user.activityLevel)
        val waterMl = HealthCalculator.dailyWaterTarget(weightKg, user.activityLevel)
        val bmi = HealthCalculator.bmi(weightKg, user.heightCm)
        val bmiCat = HealthCalculator.bmiCategory(bmi)

        return HealthProfile(
            user = user,
            latestWeightKg = weightKg,
            latestWaistCm = waistCm,
            latestHipCm = hipCm,
            bmi = bmi,
            bmiCategory = bmiCat,
            bmr = bmr,
            tdee = tdee,
            calorieTarget = calorieTarget,
            macros = macros,
            waterTargetMl = waterMl
        )
    }

    private fun ageFromEpochMs(epochMs: Long): Int {
        val dob = Calendar.getInstance().apply { timeInMillis = epochMs }
        val now = Calendar.getInstance()
        var age = now.get(Calendar.YEAR) - dob.get(Calendar.YEAR)
        if (now.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) age--
        return maxOf(age, 1)
    }
}
