package com.nivora.app.health;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\tH\u00c6\u0003J\t\u0010&\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\'\u001a\u00020\rH\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJl\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u00020\rH\u00d6\u0001J\t\u00100\u001a\u000201H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u00062"}, d2 = {"Lcom/nivora/app/health/HealthMetrics;", "", "bmi", "", "bmiCategory", "Lcom/nivora/app/health/BmiCategory;", "bmr", "tdee", "calorieTarget", "Lcom/nivora/app/health/CalorieTarget;", "macros", "Lcom/nivora/app/health/MacroTargets;", "waterTargetMl", "", "waistToHipRatio", "waistToHeightRatio", "(DLcom/nivora/app/health/BmiCategory;DDLcom/nivora/app/health/CalorieTarget;Lcom/nivora/app/health/MacroTargets;ILjava/lang/Double;Ljava/lang/Double;)V", "getBmi", "()D", "getBmiCategory", "()Lcom/nivora/app/health/BmiCategory;", "getBmr", "getCalorieTarget", "()Lcom/nivora/app/health/CalorieTarget;", "getMacros", "()Lcom/nivora/app/health/MacroTargets;", "getTdee", "getWaistToHeightRatio", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getWaistToHipRatio", "getWaterTargetMl", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(DLcom/nivora/app/health/BmiCategory;DDLcom/nivora/app/health/CalorieTarget;Lcom/nivora/app/health/MacroTargets;ILjava/lang/Double;Ljava/lang/Double;)Lcom/nivora/app/health/HealthMetrics;", "equals", "", "other", "hashCode", "toString", "", "app_release"})
public final class HealthMetrics {
    private final double bmi = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.BmiCategory bmiCategory = null;
    private final double bmr = 0.0;
    private final double tdee = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.CalorieTarget calorieTarget = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.MacroTargets macros = null;
    private final int waterTargetMl = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double waistToHipRatio = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double waistToHeightRatio = null;
    
    public HealthMetrics(double bmi, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.BmiCategory bmiCategory, double bmr, double tdee, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.CalorieTarget calorieTarget, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.MacroTargets macros, int waterTargetMl, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistToHipRatio, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistToHeightRatio) {
        super();
    }
    
    public final double getBmi() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.BmiCategory getBmiCategory() {
        return null;
    }
    
    public final double getBmr() {
        return 0.0;
    }
    
    public final double getTdee() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.CalorieTarget getCalorieTarget() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.MacroTargets getMacros() {
        return null;
    }
    
    public final int getWaterTargetMl() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getWaistToHipRatio() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getWaistToHeightRatio() {
        return null;
    }
    
    public final double component1() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.BmiCategory component2() {
        return null;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.CalorieTarget component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.MacroTargets component6() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.HealthMetrics copy(double bmi, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.BmiCategory bmiCategory, double bmr, double tdee, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.CalorieTarget calorieTarget, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.MacroTargets macros, int waterTargetMl, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistToHipRatio, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistToHeightRatio) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}