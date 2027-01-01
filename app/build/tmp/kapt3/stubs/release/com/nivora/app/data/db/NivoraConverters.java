package com.nivora.app.data.db;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverter;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;
import android.content.Context;
import com.nivora.app.data.db.entities.BadgeEntity;
import com.nivora.app.data.db.entities.ChallengeEntity;
import com.nivora.app.data.db.entities.DoctorEntity;
import com.nivora.app.data.db.entities.FoodItemEntity;
import com.nivora.app.data.db.entities.FoodLogEntity;
import com.nivora.app.data.db.entities.LabBiomarkerEntity;
import com.nivora.app.data.db.entities.LabReportEntity;
import com.nivora.app.data.db.entities.MeasurementEntity;
import com.nivora.app.data.db.entities.UserEntity;
import com.nivora.app.health.ActivityLevel;
import com.nivora.app.health.FitnessGoal;
import com.nivora.app.health.FoodPreference;
import com.nivora.app.health.Sex;
import net.sqlcipher.database.SupportFactory;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/nivora/app/data/db/NivoraConverters;", "", "()V", "activityToString", "", "v", "Lcom/nivora/app/health/ActivityLevel;", "foodPrefToString", "Lcom/nivora/app/health/FoodPreference;", "goalToString", "Lcom/nivora/app/health/FitnessGoal;", "sexToString", "Lcom/nivora/app/health/Sex;", "stringToActivity", "stringToFoodPref", "stringToGoal", "stringToSex", "app_release"})
public final class NivoraConverters {
    
    public NivoraConverters() {
        super();
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String sexToString(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.Sex stringToSex(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String activityToString(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.ActivityLevel stringToActivity(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String goalToString(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FitnessGoal v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.FitnessGoal stringToGoal(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String foodPrefToString(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FoodPreference v) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.health.FoodPreference stringToFoodPref(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
        return null;
    }
}