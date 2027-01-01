package com.nivora.app.domain.model;

import com.nivora.app.health.ActivityLevel;
import com.nivora.app.health.FitnessGoal;
import com.nivora.app.health.FoodPreference;
import com.nivora.app.health.Sex;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00dd\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\u0002\u0010 J\t\u0010A\u001a\u00020\u0003H\u00c6\u0003J\t\u0010B\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u00102J\u0010\u0010D\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u00102J\u0010\u0010E\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u00102J\u0010\u0010F\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u00102J\t\u0010G\u001a\u00020\u0015H\u00c6\u0003J\t\u0010H\u001a\u00020\u0017H\u00c6\u0003J\t\u0010I\u001a\u00020\u0019H\u00c6\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u00c6\u0003J\t\u0010K\u001a\u00020\u001dH\u00c6\u0003J\t\u0010L\u001a\u00020\u0003H\u00c6\u0003J\t\u0010M\u001a\u00020\u001fH\u00c6\u0003J\t\u0010N\u001a\u00020\u0003H\u00c6\u0003J\t\u0010O\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010)J\t\u0010Q\u001a\u00020\nH\u00c6\u0003J\t\u0010R\u001a\u00020\u0003H\u00c6\u0003J\t\u0010S\u001a\u00020\u0003H\u00c6\u0003J\t\u0010T\u001a\u00020\u0003H\u00c6\u0003J\u00e6\u0001\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u00c6\u0001\u00a2\u0006\u0002\u0010VJ\u0013\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010Z\u001a\u00020[H\u00d6\u0001J\t\u0010\\\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010&R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b6\u00102R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b=\u00102R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b>\u00102R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010@\u00a8\u0006]"}, d2 = {"Lcom/nivora/app/domain/model/OnboardingState;", "", "name", "", "email", "password", "phone", "dateOfBirthEpochMs", "", "sex", "Lcom/nivora/app/health/Sex;", "genderIdentity", "country", "state", "city", "heightCm", "", "weightKg", "waistCm", "hipCm", "heightUnit", "Lcom/nivora/app/domain/model/HeightUnit;", "weightUnit", "Lcom/nivora/app/domain/model/WeightUnit;", "foodPreference", "Lcom/nivora/app/health/FoodPreference;", "allergies", "", "activityLevel", "Lcom/nivora/app/health/ActivityLevel;", "fitnessGoal", "Lcom/nivora/app/health/FitnessGoal;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/nivora/app/health/Sex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/nivora/app/domain/model/HeightUnit;Lcom/nivora/app/domain/model/WeightUnit;Lcom/nivora/app/health/FoodPreference;Ljava/util/List;Lcom/nivora/app/health/ActivityLevel;Lcom/nivora/app/health/FitnessGoal;)V", "getActivityLevel", "()Lcom/nivora/app/health/ActivityLevel;", "getAllergies", "()Ljava/util/List;", "getCity", "()Ljava/lang/String;", "getCountry", "getDateOfBirthEpochMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEmail", "getFitnessGoal", "()Lcom/nivora/app/health/FitnessGoal;", "getFoodPreference", "()Lcom/nivora/app/health/FoodPreference;", "getGenderIdentity", "getHeightCm", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getHeightUnit", "()Lcom/nivora/app/domain/model/HeightUnit;", "getHipCm", "getName", "getPassword", "getPhone", "getSex", "()Lcom/nivora/app/health/Sex;", "getState", "getWaistCm", "getWeightKg", "getWeightUnit", "()Lcom/nivora/app/domain/model/WeightUnit;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/nivora/app/health/Sex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/nivora/app/domain/model/HeightUnit;Lcom/nivora/app/domain/model/WeightUnit;Lcom/nivora/app/health/FoodPreference;Ljava/util/List;Lcom/nivora/app/health/ActivityLevel;Lcom/nivora/app/health/FitnessGoal;)Lcom/nivora/app/domain/model/OnboardingState;", "equals", "", "other", "hashCode", "", "toString", "app_release"})
public final class OnboardingState {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String name = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String email = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String password = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String phone = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long dateOfBirthEpochMs = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.Sex sex = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String genderIdentity = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String country = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String state = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String city = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double heightCm = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double weightKg = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double waistCm = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double hipCm = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.model.HeightUnit heightUnit = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.model.WeightUnit weightUnit = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.FoodPreference foodPreference = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> allergies = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.ActivityLevel activityLevel = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.FitnessGoal fitnessGoal = null;
    
    public OnboardingState(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    java.lang.String phone, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateOfBirthEpochMs, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex, @org.jetbrains.annotations.NotNull()
    java.lang.String genderIdentity, @org.jetbrains.annotations.NotNull()
    java.lang.String country, @org.jetbrains.annotations.NotNull()
    java.lang.String state, @org.jetbrains.annotations.NotNull()
    java.lang.String city, @org.jetbrains.annotations.Nullable()
    java.lang.Double heightCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double weightKg, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double hipCm, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.HeightUnit heightUnit, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.WeightUnit weightUnit, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FoodPreference foodPreference, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> allergies, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel activityLevel, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FitnessGoal fitnessGoal) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEmail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPassword() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPhone() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getDateOfBirthEpochMs() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.Sex getSex() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getGenderIdentity() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCountry() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCity() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getHeightCm() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getWeightKg() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getWaistCm() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getHipCm() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.HeightUnit getHeightUnit() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.WeightUnit getWeightUnit() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.FoodPreference getFoodPreference() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getAllergies() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.ActivityLevel getActivityLevel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.FitnessGoal getFitnessGoal() {
        return null;
    }
    
    public OnboardingState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component14() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.HeightUnit component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.WeightUnit component16() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.FoodPreference component17() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component18() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.ActivityLevel component19() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.FitnessGoal component20() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.Sex component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.OnboardingState copy(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    java.lang.String phone, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateOfBirthEpochMs, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex sex, @org.jetbrains.annotations.NotNull()
    java.lang.String genderIdentity, @org.jetbrains.annotations.NotNull()
    java.lang.String country, @org.jetbrains.annotations.NotNull()
    java.lang.String state, @org.jetbrains.annotations.NotNull()
    java.lang.String city, @org.jetbrains.annotations.Nullable()
    java.lang.Double heightCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double weightKg, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double hipCm, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.HeightUnit heightUnit, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.WeightUnit weightUnit, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FoodPreference foodPreference, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> allergies, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel activityLevel, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FitnessGoal fitnessGoal) {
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