package com.nivora.app.domain.usecase;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.domain.model.Measurement;
import com.nivora.app.domain.model.OnboardingState;
import com.nivora.app.domain.model.User;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086B\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/nivora/app/domain/usecase/SaveUserProfileUseCase;", "", "userRepository", "Lcom/nivora/app/data/repository/UserRepository;", "measurementRepository", "Lcom/nivora/app/data/repository/MeasurementRepository;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "(Lcom/nivora/app/data/repository/UserRepository;Lcom/nivora/app/data/repository/MeasurementRepository;Lcom/nivora/app/data/datastore/UserPreferences;)V", "invoke", "", "state", "Lcom/nivora/app/domain/model/OnboardingState;", "(Lcom/nivora/app/domain/model/OnboardingState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class SaveUserProfileUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.MeasurementRepository measurementRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences prefs = null;
    
    @javax.inject.Inject()
    public SaveUserProfileUseCase(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.MeasurementRepository measurementRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.OnboardingState state, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}