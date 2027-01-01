package com.nivora.app.di;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.FoodItemDao;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.db.UserDao;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/nivora/app/di/RepositoryModule;", "", "()V", "provideFoodRepository", "Lcom/nivora/app/data/repository/FoodRepository;", "foodItemDao", "Lcom/nivora/app/data/db/FoodItemDao;", "foodLogDao", "Lcom/nivora/app/data/db/FoodLogDao;", "provideMeasurementRepository", "Lcom/nivora/app/data/repository/MeasurementRepository;", "dao", "Lcom/nivora/app/data/db/MeasurementDao;", "provideUserRepository", "Lcom/nivora/app/data/repository/UserRepository;", "Lcom/nivora/app/data/db/UserDao;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "app_release"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class RepositoryModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.di.RepositoryModule INSTANCE = null;
    
    private RepositoryModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.repository.UserRepository provideUserRepository(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.UserDao dao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.repository.MeasurementRepository provideMeasurementRepository(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.MeasurementDao dao) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.data.repository.FoodRepository provideFoodRepository(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.FoodItemDao foodItemDao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.FoodLogDao foodLogDao) {
        return null;
    }
}