package com.nivora.app.health

import com.google.common.truth.Truth.assertThat
import org.junit.Test
import kotlin.math.abs

class HealthCalculatorTest {

    // ── BMI ──────────────────────────────────────────────────────────────────

    @Test
    fun `bmi standard case`() {
        // 70 kg, 175 cm → 70 / 1.75² = 22.857
        val result = HealthCalculator.bmi(70.0, 175.0)
        assertThat(result).isWithin(0.01).of(22.86)
    }

    @Test
    fun `bmi category normal Asian cutoff`() {
        assertThat(HealthCalculator.bmiCategory(20.0)).isInstanceOf(BmiCategory.Normal::class.java)
    }

    @Test
    fun `bmi category overweight Asian cutoff at 23`() {
        // Asian cutoff: overweight starts at 23, not 25
        assertThat(HealthCalculator.bmiCategory(23.0)).isInstanceOf(BmiCategory.Overweight::class.java)
    }

    @Test
    fun `bmi category obese I at 27_5`() {
        assertThat(HealthCalculator.bmiCategory(27.5)).isInstanceOf(BmiCategory.ObeseI::class.java)
    }

    @Test
    fun `bmi category underweight`() {
        assertThat(HealthCalculator.bmiCategory(17.9)).isInstanceOf(BmiCategory.Underweight::class.java)
    }

    @Test
    fun `bmi category obese II at 32_5`() {
        assertThat(HealthCalculator.bmiCategory(32.5)).isInstanceOf(BmiCategory.ObeseII::class.java)
    }

    // ── WHR ──────────────────────────────────────────────────────────────────

    @Test
    fun `whr basic calculation`() {
        val result = HealthCalculator.waistToHipRatio(80.0, 100.0)
        assertThat(result).isWithin(0.001).of(0.80)
    }

    @Test
    fun `whr category male low risk`() {
        val cat = HealthCalculator.waistToHipCategory(0.85, Sex.MALE)
        assertThat(cat).isInstanceOf(WhrCategory.Low::class.java)
    }

    @Test
    fun `whr category male high risk`() {
        val cat = HealthCalculator.waistToHipCategory(1.05, Sex.MALE)
        assertThat(cat).isInstanceOf(WhrCategory.High::class.java)
    }

    @Test
    fun `whr category female moderate risk`() {
        val cat = HealthCalculator.waistToHipCategory(0.82, Sex.FEMALE)
        assertThat(cat).isInstanceOf(WhrCategory.Moderate::class.java)
    }

    // ── Waist-to-height ratio ─────────────────────────────────────────────────

    @Test
    fun `waist to height ratio`() {
        val result = HealthCalculator.waistToHeightRatio(80.0, 160.0)
        assertThat(result).isWithin(0.001).of(0.5)
    }

    // ── BMR ──────────────────────────────────────────────────────────────────

    @Test
    fun `bmr male Mifflin-St Jeor known value`() {
        // Male 80kg 180cm 30yrs → (10×80)+(6.25×180)-(5×30)+5 = 800+1125-150+5 = 1780
        val result = HealthCalculator.bmrMifflinStJeor(80.0, 180.0, 30, Sex.MALE)
        assertThat(result).isWithin(0.1).of(1780.0)
    }

    @Test
    fun `bmr female Mifflin-St Jeor known value`() {
        // Female 60kg 165cm 28yrs → (10×60)+(6.25×165)-(5×28)-161 = 600+1031.25-140-161 = 1330.25
        val result = HealthCalculator.bmrMifflinStJeor(60.0, 165.0, 28, Sex.FEMALE)
        assertThat(result).isWithin(0.1).of(1330.25)
    }

    @Test
    fun `bmr male and female differ for same inputs`() {
        val male = HealthCalculator.bmrMifflinStJeor(70.0, 170.0, 35, Sex.MALE)
        val female = HealthCalculator.bmrMifflinStJeor(70.0, 170.0, 35, Sex.FEMALE)
        // Female BMR should be 166 kcal lower (5 + 161)
        assertThat(male - female).isWithin(0.1).of(166.0)
    }

    // ── TDEE ─────────────────────────────────────────────────────────────────

    @Test
    fun `tdee sedentary multiplier`() {
        val bmr = 1500.0
        val result = HealthCalculator.tdee(bmr, ActivityLevel.SEDENTARY)
        assertThat(result).isWithin(0.1).of(1800.0) // 1500 × 1.2
    }

    @Test
    fun `tdee very active multiplier`() {
        val bmr = 1500.0
        val result = HealthCalculator.tdee(bmr, ActivityLevel.VERY_ACTIVE)
        assertThat(result).isWithin(0.1).of(2587.5) // 1500 × 1.725
    }

    // ── Calorie target safety bounds ──────────────────────────────────────────

    @Test
    fun `calorie deficit capped at 500`() {
        val target = HealthCalculator.calorieTarget(2000.0, FitnessGoal.WEIGHT_LOSS)
        assertThat(target.calories).isEqualTo(1500)
        assertThat(abs(target.adjustment)).isAtMost(HealthCalculator.MAX_DEFICIT)
    }

    @Test
    fun `calorie surplus capped at 300`() {
        val target = HealthCalculator.calorieTarget(2000.0, FitnessGoal.WEIGHT_GAIN)
        assertThat(target.calories).isEqualTo(2300)
        assertThat(target.adjustment).isAtMost(HealthCalculator.MAX_SURPLUS)
    }

    @Test
    fun `calorie target never below female minimum`() {
        // TDEE of 1100 would give 600 after deficit — must floor at 1200
        val target = HealthCalculator.calorieTarget(1100.0, FitnessGoal.WEIGHT_LOSS, Sex.FEMALE)
        assertThat(target.calories).isAtLeast(HealthCalculator.MIN_CALORIES_FEMALE)
    }

    @Test
    fun `calorie maintain equals TDEE`() {
        val target = HealthCalculator.calorieTarget(2200.0, FitnessGoal.MAINTAIN)
        assertThat(target.calories).isEqualTo(2200)
    }

    // ── Macros ────────────────────────────────────────────────────────────────

    @Test
    fun `macro totals roughly match calorie target`() {
        val macros = HealthCalculator.macroTargets(70.0, 2000.0, Sex.MALE, ActivityLevel.MODERATELY_ACTIVE)
        val estimated = (macros.proteinG * 4) + (macros.carbsG * 4) + (macros.fatG * 9)
        // Allow ±50 kcal rounding error from integer truncation
        assertThat(estimated.toDouble()).isWithin(50.0).of(2000.0)
    }

    @Test
    fun `macro protein higher for very active`() {
        val active = HealthCalculator.macroTargets(70.0, 2200.0, Sex.MALE, ActivityLevel.VERY_ACTIVE)
        val sedentary = HealthCalculator.macroTargets(70.0, 2000.0, Sex.MALE, ActivityLevel.SEDENTARY)
        // 1.6g/kg vs 1.2g/kg for 70kg → 112g vs 84g
        assertThat(active.proteinG).isGreaterThan(sedentary.proteinG)
    }

    @Test
    fun `fibre floored at minimum female 25g`() {
        // Low calorie target (1200 kcal → 14g * 1.2 = 16.8g) must be floored at 25g
        val macros = HealthCalculator.macroTargets(50.0, 1200.0, Sex.FEMALE, ActivityLevel.SEDENTARY)
        assertThat(macros.fibreG).isAtLeast(25)
    }

    @Test
    fun `fibre floored at minimum male 38g`() {
        val macros = HealthCalculator.macroTargets(60.0, 1500.0, Sex.MALE, ActivityLevel.SEDENTARY)
        assertThat(macros.fibreG).isAtLeast(38)
    }

    // ── Water target ──────────────────────────────────────────────────────────

    @Test
    fun `water target base 35ml per kg`() {
        val result = HealthCalculator.dailyWaterTarget(70.0, ActivityLevel.SEDENTARY)
        assertThat(result).isEqualTo(2450) // 70 × 35
    }

    @Test
    fun `water target higher for active`() {
        val sedentary = HealthCalculator.dailyWaterTarget(70.0, ActivityLevel.SEDENTARY)
        val active = HealthCalculator.dailyWaterTarget(70.0, ActivityLevel.VERY_ACTIVE)
        assertThat(active).isGreaterThan(sedentary)
    }

    // ── Unit conversions ──────────────────────────────────────────────────────

    @Test
    fun `lbs to kg conversion`() {
        assertThat(HealthCalculator.lbsToKg(154.0)).isWithin(0.1).of(69.85)
    }

    @Test
    fun `feet inches to cm`() {
        // 5'9" = 175.26 cm
        assertThat(HealthCalculator.feetInchesToCm(5, 9.0)).isWithin(0.1).of(175.26)
    }
}
