package com.nivora.app.di;

import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import com.nivora.app.domain.usecase.SaveUserProfileUseCase;
import com.nivora.app.data.datastore.UserPreferences;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J \u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u00a8\u0006\u0010"}, d2 = {"Lcom/nivora/app/di/UseCaseModule;", "", "()V", "provideCalculateMetrics", "Lcom/nivora/app/domain/usecase/CalculateHealthMetricsUseCase;", "provideGetHealthProfile", "Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;", "userRepo", "Lcom/nivora/app/data/repository/UserRepository;", "measurementRepo", "Lcom/nivora/app/data/repository/MeasurementRepository;", "calculate", "provideSaveUserProfile", "Lcom/nivora/app/domain/usecase/SaveUserProfileUseCase;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "app_release"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class UseCaseModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.di.UseCaseModule INSTANCE = null;
    
    private UseCaseModule() {
        super();
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase provideCalculateMetrics() {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.usecase.GetHealthProfileUseCase provideGetHealthProfile(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.UserRepository userRepo, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.MeasurementRepository measurementRepo, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase calculate) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.usecase.SaveUserProfileUseCase provideSaveUserProfile(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.UserRepository userRepo, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.MeasurementRepository measurementRepo, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs) {
        return null;
    }
}