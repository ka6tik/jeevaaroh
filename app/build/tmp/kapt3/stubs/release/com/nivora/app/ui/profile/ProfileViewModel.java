package com.nivora.app.ui.profile;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.domain.model.HealthProfile;
import com.nivora.app.domain.model.Measurement;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\'\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0002\u0010\u0018J]\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0002\u0010$R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/nivora/app/ui/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "getHealthProfile", "Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;", "userRepository", "Lcom/nivora/app/data/repository/UserRepository;", "measurementRepository", "Lcom/nivora/app/data/repository/MeasurementRepository;", "(Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;Lcom/nivora/app/data/repository/UserRepository;Lcom/nivora/app/data/repository/MeasurementRepository;)V", "measurements", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/nivora/app/domain/model/Measurement;", "getMeasurements", "()Lkotlinx/coroutines/flow/StateFlow;", "profile", "Lcom/nivora/app/domain/model/HealthProfile;", "getProfile", "saveMeasurement", "", "weightKg", "", "waistCm", "hipCm", "(DLjava/lang/Double;Ljava/lang/Double;)V", "updateProfile", "name", "", "avatarUri", "whatsapp", "instagram", "facebook", "youtube", "dateOfBirthEpochMs", "", "heightCm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Double;)V", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.MeasurementRepository measurementRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.domain.model.HealthProfile> profile = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.domain.model.Measurement>> measurements = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.GetHealthProfileUseCase getHealthProfile, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.MeasurementRepository measurementRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.domain.model.HealthProfile> getProfile() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.domain.model.Measurement>> getMeasurements() {
        return null;
    }
    
    public final void updateProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.lang.String avatarUri, @org.jetbrains.annotations.Nullable()
    java.lang.String whatsapp, @org.jetbrains.annotations.Nullable()
    java.lang.String instagram, @org.jetbrains.annotations.Nullable()
    java.lang.String facebook, @org.jetbrains.annotations.Nullable()
    java.lang.String youtube, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateOfBirthEpochMs, @org.jetbrains.annotations.Nullable()
    java.lang.Double heightCm) {
    }
    
    public final void saveMeasurement(double weightKg, @org.jetbrains.annotations.Nullable()
    java.lang.Double waistCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double hipCm) {
    }
}