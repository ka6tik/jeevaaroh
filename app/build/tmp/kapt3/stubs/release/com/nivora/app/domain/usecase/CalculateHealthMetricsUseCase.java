package com.nivora.app.domain.usecase;

import com.nivora.app.domain.model.HealthProfile;
import com.nivora.app.domain.model.User;
import com.nivora.app.health.HealthCalculator;
import com.nivora.app.health.Sex;
import java.util.Calendar;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J2\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\u0002\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/nivora/app/domain/usecase/CalculateHealthMetricsUseCase;", "", "()V", "ageFromEpochMs", "", "epochMs", "", "invoke", "Lcom/nivora/app/domain/model/HealthProfile;", "user", "Lcom/nivora/app/domain/model/User;", "weightKg", "", "waistCm", "hipCm", "(Lcom/nivora/app/domain/model/User;DLjava/lang/Double;Ljava/lang/Double;)Lcom/nivora/app/domain/model/HealthProfile;", "app_release"})
public final class CalculateHealthMetricsUseCase {
    
    @javax.inject.Inject()
    public CalculateHealthMetricsUseCase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.domain.model.HealthProfile invoke(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.User user, double weightKg, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double hipCm) {
        return null;
    }
    
    private final int ageFromEpochMs(long epochMs) {
        return 0;
    }
}