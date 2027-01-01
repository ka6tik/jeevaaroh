package com.nivora.app.di;

import android.content.Context;
import com.nivora.app.data.db.ChallengeDao;
import com.nivora.app.data.db.DoctorDao;
import com.nivora.app.data.db.FoodItemDao;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.db.LabReportDao;
import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.db.NivoraDatabase;
import com.nivora.app.data.db.UserDao;
import com.nivora.app.security.KeystoreKeyManager;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0016"}, d2 = {"Lcom/nivora/app/di/DatabaseModule;", "", "()V", "provideChallengeDao", "Lcom/nivora/app/data/db/ChallengeDao;", "db", "Lcom/nivora/app/data/db/NivoraDatabase;", "provideDatabase", "context", "Landroid/content/Context;", "provideDoctorDao", "Lcom/nivora/app/data/db/DoctorDao;", "provideFoodItemDao", "Lcom/nivora/app/data/db/FoodItemDao;", "provideFoodLogDao", "Lcom/nivora/app/data/db/FoodLogDao;", "provideLabReportDao", "Lcom/nivora/app/data/db/LabReportDao;", "provideMeasurementDao", "Lcom/nivora/app/data/db/MeasurementDao;", "provideUserDao", "Lcom/nivora/app/data/db/UserDao;", "app_release"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class DatabaseModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.di.DatabaseModule INSTANCE = null;
    
    private DatabaseModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.NivoraDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.UserDao provideUserDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.MeasurementDao provideMeasurementDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.FoodItemDao provideFoodItemDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.FoodLogDao provideFoodLogDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.LabReportDao provideLabReportDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.ChallengeDao provideChallengeDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.db.DoctorDao provideDoctorDao(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.NivoraDatabase db) {
        return null;
    }
}