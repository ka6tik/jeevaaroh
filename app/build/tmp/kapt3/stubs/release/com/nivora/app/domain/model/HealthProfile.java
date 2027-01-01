package com.nivora.app.domain.model;

import com.nivora.app.health.BmiCategory;
import com.nivora.app.health.CalorieTarget;
import com.nivora.app.health.MacroTargets;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0010H\u00c6\u0003J\t\u0010)\u001a\u00020\u0012H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\nH\u00c6\u0003J\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J\t\u00100\u001a\u00020\u0005H\u00c6\u0003J\t\u00101\u001a\u00020\u000eH\u00c6\u0003J\u0080\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001\u00a2\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00107\u001a\u00020\u0012H\u00d6\u0001J\t\u00108\u001a\u000209H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&\u00a8\u0006:"}, d2 = {"Lcom/nivora/app/domain/model/HealthProfile;", "", "user", "Lcom/nivora/app/domain/model/User;", "latestWeightKg", "", "latestWaistCm", "latestHipCm", "bmi", "bmiCategory", "Lcom/nivora/app/health/BmiCategory;", "bmr", "tdee", "calorieTarget", "Lcom/nivora/app/health/CalorieTarget;", "macros", "Lcom/nivora/app/health/MacroTargets;", "waterTargetMl", "", "(Lcom/nivora/app/domain/model/User;DLjava/lang/Double;Ljava/lang/Double;DLcom/nivora/app/health/BmiCategory;DDLcom/nivora/app/health/CalorieTarget;Lcom/nivora/app/health/MacroTargets;I)V", "getBmi", "()D", "getBmiCategory", "()Lcom/nivora/app/health/BmiCategory;", "getBmr", "getCalorieTarget", "()Lcom/nivora/app/health/CalorieTarget;", "getLatestHipCm", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLatestWaistCm", "getLatestWeightKg", "getMacros", "()Lcom/nivora/app/health/MacroTargets;", "getTdee", "getUser", "()Lcom/nivora/app/domain/model/User;", "getWaterTargetMl", "()I", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/nivora/app/domain/model/User;DLjava/lang/Double;Ljava/lang/Double;DLcom/nivora/app/health/BmiCategory;DDLcom/nivora/app/health/CalorieTarget;Lcom/nivora/app/health/MacroTargets;I)Lcom/nivora/app/domain/model/HealthProfile;", "equals", "", "other", "hashCode", "toString", "", "app_release"})
public final class HealthProfile {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.model.User user = null;
    private final double latestWeightKg = 0.0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double latestWaistCm = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double latestHipCm = null;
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
    
    public HealthProfile(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.User user, double latestWeightKg, @org.jetbrains.annotations.Nullable()
    java.lang.Double latestWaistCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double latestHipCm, double bmi, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.BmiCategory bmiCategory, double bmr, double tdee, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.CalorieTarget calorieTarget, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.MacroTargets macros, int waterTargetMl) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.User getUser() {
        return null;
    }
    
    public final double getLatestWeightKg() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getLatestWaistCm() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getLatestHipCm() {
        return null;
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
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.User component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.MacroTargets component10() {
        return null;
    }
    
    public final int component11() {
        return 0;
    }
    
    public final double component2() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component4() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.BmiCategory component6() {
        return null;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final double component8() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.CalorieTarget component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.HealthProfile copy(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.User user, double latestWeightKg, @org.jetbrains.annotations.Nullable()
    java.lang.Double latestWaistCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double latestHipCm, double bmi, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.BmiCategory bmiCategory, double bmr, double tdee, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.CalorieTarget calorieTarget, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.MacroTargets macros, int waterTargetMl) {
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