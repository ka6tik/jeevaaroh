package com.nivora.app.health;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ&\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010\u001d\u001a\u00020\rJ\u0016\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\rJ\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\rJ\u000e\u0010\'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\rJ&\u0010)\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010\u0018\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u00101\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u00102\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2 = {"Lcom/nivora/app/health/HealthCalculator;", "", "()V", "DISCLAIMER_BMI", "", "DISCLAIMER_CALORIE", "DISCLAIMER_MEDICAL", "MAX_DEFICIT", "", "MAX_SURPLUS", "MIN_CALORIES_FEMALE", "MIN_CALORIES_MALE", "bmi", "", "weightKg", "heightCm", "bmiCategory", "Lcom/nivora/app/health/BmiCategory;", "bmrMifflinStJeor", "ageYears", "sex", "Lcom/nivora/app/health/Sex;", "calorieTarget", "Lcom/nivora/app/health/CalorieTarget;", "tdee", "goal", "Lcom/nivora/app/health/FitnessGoal;", "cmToFeetInches", "Lkotlin/Pair;", "cm", "dailyWaterTarget", "activityLevel", "Lcom/nivora/app/health/ActivityLevel;", "feetInchesToCm", "feet", "inches", "idealWeightRange", "kgToLbs", "kg", "lbsToKg", "lbs", "macroTargets", "Lcom/nivora/app/health/MacroTargets;", "bmr", "waistToHeightRatio", "waistCm", "waistToHipCategory", "Lcom/nivora/app/health/WhrCategory;", "ratio", "waistToHipRatio", "hipCm", "app_release"})
public final class HealthCalculator {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DISCLAIMER_BMI = "BMI is a screening indicator, not a diagnostic tool. It does not directly measure body fat and may not accurately reflect health for all body types, ages, or ethnicities. Always consult a qualified healthcare provider for personalised assessment.";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DISCLAIMER_CALORIE = "Calorie targets are estimates based on population averages. Individual metabolic rates vary. Do not follow targets below 1200 kcal/day (women) or 1500 kcal/day (men) without medical supervision.";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DISCLAIMER_MEDICAL = "This app does not provide medical advice, diagnosis, or treatment. Always seek the guidance of a qualified health provider with questions about your health or a medical condition.";
    public static final int MIN_CALORIES_FEMALE = 1200;
    public static final int MIN_CALORIES_MALE = 1500;
    public static final int MAX_DEFICIT = 500;
    public static final int MAX_SURPLUS = 300;
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.health.HealthCalculator INSTANCE = null;
    
    private HealthCalculator() {
        super();
    }
    
    /**
     * BMI = weight (kg) / height (m)²
     * Source: WHO 1995, updated for Asian-Pacific populations.
     */
    public final double bmi(double weightKg, double heightCm) {
        return 0.0;
    }
    
    /**
     * Asian-Pacific BMI cutoffs recommended by WHO Regional Office for the Western Pacific
     * and International Obesity Task Force (2000).
     * These are lower than standard WHO cutoffs to reflect higher metabolic risk at
     * lower BMI in South Asian populations.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.BmiCategory bmiCategory(double bmi) {
        return null;
    }
    
    /**
     * WHR = waist (cm) / hip (cm)
     * Risk thresholds: WHO 2008 technical report.
     * Male: low <0.90, moderate 0.90–0.99, high ≥1.0
     * Female: low <0.80, moderate 0.80–0.84, high ≥0.85
     */
    public final double waistToHipRatio(double waistCm, double hipCm) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.WhrCategory waistToHipCategory(double ratio, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex) {
        return null;
    }
    
    /**
     * WtHR = waist (cm) / height (cm)
     * Universal cutoff: >0.5 indicates increased cardiometabolic risk.
     * Source: Ashwell & Hsieh (2005), Browning et al. (2010).
     */
    public final double waistToHeightRatio(double waistCm, double heightCm) {
        return 0.0;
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
    public final double bmrMifflinStJeor(double weightKg, double heightCm, int ageYears, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex) {
        return 0.0;
    }
    
    /**
     * TDEE = BMR × activity factor (Harris-Benedict activity multipliers).
     * Unit: kcal/day
     */
    public final double tdee(double bmr, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel activityLevel) {
        return 0.0;
    }
    
    /**
     * Calorie target with safety bounds.
     * Deficit capped at 500 kcal/day (≈0.5 kg/week loss, evidence-based safe rate).
     * Surplus capped at 300 kcal/day (lean muscle gain without excess fat).
     * Never below sex-specific minimum safe intake.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.CalorieTarget calorieTarget(double tdee, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FitnessGoal goal, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex) {
        return null;
    }
    
    /**
     * Macro distribution:
     * 1. Protein: 1.6g/kg active (VERY_ACTIVE/EXTRA_ACTIVE), 1.2g/kg otherwise.
     *   Evidence: Morton et al. (2018) meta-analysis for muscle protein synthesis.
     * 2. Fat: 28% of total calories ÷ 9 kcal/g.
     * 3. Carbs: remainder ÷ 4 kcal/g.
     * 4. Fibre: 14g per 1000 kcal, floored at sex-specific minimum.
     *   Source: Institute of Medicine Dietary Reference Intakes 2002.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.MacroTargets macroTargets(double weightKg, double calorieTarget, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel activityLevel) {
        return null;
    }
    
    /**
     * Daily water target.
     * Base: 35 ml/kg body weight (European Food Safety Authority 2010 guideline).
     * Activity adjustment: +500 ml for moderate activity, +750 ml for high.
     * Unit: ml
     */
    public final int dailyWaterTarget(double weightKg, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel activityLevel) {
        return 0;
    }
    
    /**
     * Ideal body weight range using Hamwi method (1964).
     * Shown as reference only with disclaimer — not a target.
     * Male: 48 kg + 2.7 kg per cm over 152 cm
     * Female: 45.5 kg + 2.2 kg per cm over 152 cm
     * Returns (lower, upper) as ±10% of the Hamwi value.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Pair<java.lang.Double, java.lang.Double> idealWeightRange(double heightCm, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex) {
        return null;
    }
    
    /**
     * Converts lbs to kg.
     */
    public final double lbsToKg(double lbs) {
        return 0.0;
    }
    
    /**
     * Converts kg to lbs.
     */
    public final double kgToLbs(double kg) {
        return 0.0;
    }
    
    /**
     * Converts feet+inches to cm.
     */
    public final double feetInchesToCm(int feet, double inches) {
        return 0.0;
    }
    
    /**
     * Converts cm to feet and inches. Returns Pair(feet, inches).
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Pair<java.lang.Integer, java.lang.Double> cmToFeetInches(double cm) {
        return null;
    }
}