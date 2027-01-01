package com.nivora.app.health

/** Sex used for metabolic calculations. */
enum class Sex { MALE, FEMALE, PREFER_NOT_TO_SAY }

/**
 * Activity multipliers from Mifflin-St Jeor validation literature.
 * Labels match FAO/WHO/UNU 2004 physical activity levels.
 */
enum class ActivityLevel(val factor: Double, val label: String, val description: String) {
    SEDENTARY(1.2, "Sedentary", "Little or no exercise, desk job"),
    LIGHTLY_ACTIVE(1.375, "Lightly active", "Light exercise 1–3 days/week"),
    MODERATELY_ACTIVE(1.55, "Moderately active", "Moderate exercise 3–5 days/week"),
    VERY_ACTIVE(1.725, "Very active", "Hard exercise 6–7 days/week"),
    EXTRA_ACTIVE(1.9, "Extra active", "Very hard exercise, physical job, or 2× training")
}

enum class FitnessGoal(val label: String) {
    WEIGHT_LOSS("Weight loss"),
    WEIGHT_GAIN("Weight gain"),
    MAINTAIN("Maintain weight"),
    GENERAL_FITNESS("General fitness")
}

enum class FoodPreference { VEGETARIAN, NON_VEGETARIAN, VEGAN, EGGETARIAN }

sealed class BmiCategory(val label: String, val description: String) {
    // Asian-Pacific cutoffs endorsed by WHO for South Asian populations
    object Underweight : BmiCategory("Underweight", "BMI below 18.5")
    object Normal : BmiCategory("Normal weight", "BMI 18.5–22.9 (Asian cutoff)")
    object Overweight : BmiCategory("Overweight", "BMI 23.0–27.4 (Asian cutoff)")
    object ObeseI : BmiCategory("Obese class I", "BMI 27.5–32.4")
    object ObeseII : BmiCategory("Obese class II", "BMI 32.5 and above")
}

sealed class WhrCategory(val label: String) {
    object Low : WhrCategory("Low risk")
    object Moderate : WhrCategory("Moderate risk")
    object High : WhrCategory("High risk")
}

data class CalorieTarget(
    val calories: Int,
    val tdee: Int,
    val adjustment: Int, // negative = deficit, positive = surplus
    val goal: FitnessGoal
)

data class MacroTargets(
    val proteinG: Int,
    val carbsG: Int,
    val fatG: Int,
    val fibreG: Int,
    val calories: Int
)

data class HealthMetrics(
    val bmi: Double,
    val bmiCategory: BmiCategory,
    val bmr: Double,
    val tdee: Double,
    val calorieTarget: CalorieTarget,
    val macros: MacroTargets,
    val waterTargetMl: Int,
    val waistToHipRatio: Double?,
    val waistToHeightRatio: Double?
)

object HealthCalculator {

    const val DISCLAIMER_BMI =
        "BMI is a screening indicator, not a diagnostic tool. It does not directly " +
        "measure body fat and may not accurately reflect health for all body types, " +
        "ages, or ethnicities. Always consult a qualified healthcare provider for " +
        "personalised assessment."

    const val DISCLAIMER_CALORIE =
        "Calorie targets are estimates based on population averages. Individual " +
        "metabolic rates vary. Do not follow targets below 1200 kcal/day (women) " +
        "or 1500 kcal/day (men) without medical supervision."

    const val DISCLAIMER_MEDICAL =
        "This app does not provide medical advice, diagnosis, or treatment. " +
        "Always seek the guidance of a qualified health provider with questions " +
        "about your health or a medical condition."

    // Minimum safe calories per day (clinical guidelines)
    const val MIN_CALORIES_FEMALE = 1200
    const val MIN_CALORIES_MALE = 1500
    // Max safe deficit per day (0.5 kg/week ≈ 500 kcal)
    const val MAX_DEFICIT = 500
    // Max safe surplus per day for lean gain
    const val MAX_SURPLUS = 300

    /**
     * BMI = weight (kg) / height (m)²
     * Source: WHO 1995, updated for Asian-Pacific populations.
     */
    fun bmi(weightKg: Double, heightCm: Double): Double {
        require(weightKg > 0) { "Weight must be positive" }
        require(heightCm > 0) { "Height must be positive" }
        val heightM = heightCm / 100.0
        return weightKg / (heightM * heightM)
    }

    /**
     * Asian-Pacific BMI cutoffs recommended by WHO Regional Office for the Western Pacific
     * and International Obesity Task Force (2000).
     * These are lower than standard WHO cutoffs to reflect higher metabolic risk at
     * lower BMI in South Asian populations.
     */
    fun bmiCategory(bmi: Double): BmiCategory = when {
        bmi < 18.5 -> BmiCategory.Underweight
        bmi < 23.0 -> BmiCategory.Normal
        bmi < 27.5 -> BmiCategory.Overweight
        bmi < 32.5 -> BmiCategory.ObeseI
        else       -> BmiCategory.ObeseII
    }

    /**
     * WHR = waist (cm) / hip (cm)
     * Risk thresholds: WHO 2008 technical report.
     * Male: low <0.90, moderate 0.90–0.99, high ≥1.0
     * Female: low <0.80, moderate 0.80–0.84, high ≥0.85
     */
    fun waistToHipRatio(waistCm: Double, hipCm: Double): Double {
        require(waistCm > 0 && hipCm > 0) { "Measurements must be positive" }
        return waistCm / hipCm
    }

    fun waistToHipCategory(ratio: Double, sex: Sex): WhrCategory = when (sex) {
        Sex.MALE, Sex.PREFER_NOT_TO_SAY -> when {
            ratio < 0.90 -> WhrCategory.Low
            ratio < 1.00 -> WhrCategory.Moderate
            else         -> WhrCategory.High
        }
        Sex.FEMALE -> when {
            ratio < 0.80 -> WhrCategory.Low
            ratio < 0.85 -> WhrCategory.Moderate
            else         -> WhrCategory.High
        }
    }

    /**
     * WtHR = waist (cm) / height (cm)
     * Universal cutoff: >0.5 indicates increased cardiometabolic risk.
     * Source: Ashwell & Hsieh (2005), Browning et al. (2010).
     */
    fun waistToHeightRatio(waistCm: Double, heightCm: Double): Double {
        require(waistCm > 0 && heightCm > 0) { "Measurements must be positive" }
        return waistCm / heightCm
    }

    /**
     * Mifflin-St Jeor equation (1990).
     * Validated as more accurate than Harris-Benedict for predicting RMR
     * in diverse modern populations. Source: Mifflin MD et al., Am J Clin Nutr 1990.
     *
     * Male:   BMR = (10 × weight kg) + (6.25 × height cm) − (5 × age) + 5
     * Female: BMR = (10 × weight kg) + (6.25 × height cm) − (5 × age) − 161
     * Unit: kcal/day
     */
    fun bmrMifflinStJeor(weightKg: Double, heightCm: Double, ageYears: Int, sex: Sex): Double {
        require(weightKg > 0) { "Weight must be positive" }
        require(heightCm > 0) { "Height must be positive" }
        require(ageYears in 1..120) { "Age must be between 1 and 120" }
        val base = (10.0 * weightKg) + (6.25 * heightCm) - (5.0 * ageYears)
        return when (sex) {
            Sex.MALE, Sex.PREFER_NOT_TO_SAY -> base + 5.0
            Sex.FEMALE                       -> base - 161.0
        }
    }

    /**
     * TDEE = BMR × activity factor (Harris-Benedict activity multipliers).
     * Unit: kcal/day
     */
    fun tdee(bmr: Double, activityLevel: ActivityLevel): Double {
        require(bmr > 0) { "BMR must be positive" }
        return bmr * activityLevel.factor
    }

    /**
     * Calorie target with safety bounds.
     * Deficit capped at 500 kcal/day (≈0.5 kg/week loss, evidence-based safe rate).
     * Surplus capped at 300 kcal/day (lean muscle gain without excess fat).
     * Never below sex-specific minimum safe intake.
     */
    fun calorieTarget(tdee: Double, goal: FitnessGoal, sex: Sex = Sex.PREFER_NOT_TO_SAY): CalorieTarget {
        require(tdee > 0) { "TDEE must be positive" }
        val minCalories = if (sex == Sex.FEMALE) MIN_CALORIES_FEMALE else MIN_CALORIES_MALE
        val rawCalories = when (goal) {
            FitnessGoal.WEIGHT_LOSS   -> tdee - MAX_DEFICIT
            FitnessGoal.WEIGHT_GAIN   -> tdee + MAX_SURPLUS
            FitnessGoal.MAINTAIN,
            FitnessGoal.GENERAL_FITNESS -> tdee
        }
        val safeCalories = maxOf(rawCalories, minCalories.toDouble()).toInt()
        val adjustment = safeCalories - tdee.toInt()
        return CalorieTarget(
            calories = safeCalories,
            tdee = tdee.toInt(),
            adjustment = adjustment,
            goal = goal
        )
    }

    /**
     * Macro distribution:
     * 1. Protein: 1.6g/kg active (VERY_ACTIVE/EXTRA_ACTIVE), 1.2g/kg otherwise.
     *    Evidence: Morton et al. (2018) meta-analysis for muscle protein synthesis.
     * 2. Fat: 28% of total calories ÷ 9 kcal/g.
     * 3. Carbs: remainder ÷ 4 kcal/g.
     * 4. Fibre: 14g per 1000 kcal, floored at sex-specific minimum.
     *    Source: Institute of Medicine Dietary Reference Intakes 2002.
     */
    fun macroTargets(
        weightKg: Double,
        calorieTarget: Double,
        sex: Sex,
        activityLevel: ActivityLevel
    ): MacroTargets {
        require(weightKg > 0) { "Weight must be positive" }
        require(calorieTarget > 0) { "Calorie target must be positive" }

        val proteinGPerKg = if (activityLevel in listOf(ActivityLevel.VERY_ACTIVE, ActivityLevel.EXTRA_ACTIVE)) 1.6 else 1.2
        val proteinG = (weightKg * proteinGPerKg).toInt()
        val proteinKcal = proteinG * 4

        val fatKcal = calorieTarget * 0.28
        val fatG = (fatKcal / 9.0).toInt()

        val carbsKcal = calorieTarget - proteinKcal - fatKcal
        val carbsG = maxOf((carbsKcal / 4.0).toInt(), 0)

        val fibreFromCalories = (calorieTarget / 1000.0 * 14.0).toInt()
        val fibreMin = if (sex == Sex.FEMALE) 25 else 38
        val fibreG = maxOf(fibreFromCalories, fibreMin)

        return MacroTargets(
            proteinG = proteinG,
            carbsG = carbsG,
            fatG = fatG,
            fibreG = fibreG,
            calories = calorieTarget.toInt()
        )
    }

    /**
     * Daily water target.
     * Base: 35 ml/kg body weight (European Food Safety Authority 2010 guideline).
     * Activity adjustment: +500 ml for moderate activity, +750 ml for high.
     * Unit: ml
     */
    fun dailyWaterTarget(weightKg: Double, activityLevel: ActivityLevel): Int {
        require(weightKg > 0) { "Weight must be positive" }
        val base = (weightKg * 35).toInt()
        val activityBonus = when (activityLevel) {
            ActivityLevel.SEDENTARY, ActivityLevel.LIGHTLY_ACTIVE -> 0
            ActivityLevel.MODERATELY_ACTIVE                        -> 500
            ActivityLevel.VERY_ACTIVE, ActivityLevel.EXTRA_ACTIVE  -> 750
        }
        return base + activityBonus
    }

    /**
     * Ideal body weight range using Hamwi method (1964).
     * Shown as reference only with disclaimer — not a target.
     * Male: 48 kg + 2.7 kg per cm over 152 cm
     * Female: 45.5 kg + 2.2 kg per cm over 152 cm
     * Returns (lower, upper) as ±10% of the Hamwi value.
     */
    fun idealWeightRange(heightCm: Double, sex: Sex): Pair<Double, Double> {
        require(heightCm > 0) { "Height must be positive" }
        val baseHeight = 152.0
        val cmOver = maxOf(heightCm - baseHeight, 0.0)
        val ibw = when (sex) {
            Sex.MALE, Sex.PREFER_NOT_TO_SAY -> 48.0 + 2.7 * cmOver
            Sex.FEMALE                       -> 45.5 + 2.2 * cmOver
        }
        return Pair(ibw * 0.9, ibw * 1.1)
    }

    /** Converts lbs to kg. */
    fun lbsToKg(lbs: Double): Double = lbs * 0.453592

    /** Converts kg to lbs. */
    fun kgToLbs(kg: Double): Double = kg / 0.453592

    /** Converts feet+inches to cm. */
    fun feetInchesToCm(feet: Int, inches: Double): Double = (feet * 30.48) + (inches * 2.54)

    /** Converts cm to feet and inches. Returns Pair(feet, inches). */
    fun cmToFeetInches(cm: Double): Pair<Int, Double> {
        val totalInches = cm / 2.54
        val feet = (totalInches / 12).toInt()
        val inches = totalInches % 12
        return Pair(feet, inches)
    }
}
