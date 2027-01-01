package com.nivora.app.domain.usecase;

import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.domain.model.HealthProfile;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0011\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0086\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;", "", "userRepository", "Lcom/nivora/app/data/repository/UserRepository;", "measurementRepository", "Lcom/nivora/app/data/repository/MeasurementRepository;", "calculateMetrics", "Lcom/nivora/app/domain/usecase/CalculateHealthMetricsUseCase;", "(Lcom/nivora/app/data/repository/UserRepository;Lcom/nivora/app/data/repository/MeasurementRepository;Lcom/nivora/app/domain/usecase/CalculateHealthMetricsUseCase;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/nivora/app/domain/model/HealthProfile;", "app_release"})
public final class GetHealthProfileUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.MeasurementRepository measurementRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase calculateMetrics = null;
    
    @javax.inject.Inject()
    public GetHealthProfileUseCase(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.MeasurementRepository measurementRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase calculateMetrics) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.nivora.app.domain.model.HealthProfile> invoke() {
        return null;
    }
}