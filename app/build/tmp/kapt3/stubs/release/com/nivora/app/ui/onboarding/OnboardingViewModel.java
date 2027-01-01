package com.nivora.app.ui.onboarding;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.domain.model.OnboardingState;
import com.nivora.app.domain.usecase.SaveUserProfileUseCase;
import com.nivora.app.health.ActivityLevel;
import com.nivora.app.health.FitnessGoal;
import com.nivora.app.health.FoodPreference;
import com.nivora.app.health.Sex;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001eJ\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u000e\u0010$\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\'J\u000e\u0010(\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u0015\u0010)\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010*\u00a2\u0006\u0002\u0010+J\u0015\u0010,\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010*\u00a2\u0006\u0002\u0010+J\u000e\u0010-\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u000e\u0010.\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u000e\u0010/\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u000e\u00100\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u000201J\u000e\u00102\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000bJ\u0015\u00103\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010*\u00a2\u0006\u0002\u0010+J\u0015\u00104\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010*\u00a2\u0006\u0002\u0010+R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u00065"}, d2 = {"Lcom/nivora/app/ui/onboarding/OnboardingViewModel;", "Landroidx/lifecycle/ViewModel;", "saveProfile", "Lcom/nivora/app/domain/usecase/SaveUserProfileUseCase;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "(Lcom/nivora/app/domain/usecase/SaveUserProfileUseCase;Lcom/nivora/app/data/datastore/UserPreferences;)V", "_isSaving", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_saveError", "", "_state", "Lcom/nivora/app/domain/model/OnboardingState;", "isOnboarded", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "isSaving", "saveError", "getSaveError", "state", "getState", "completeOnboarding", "", "onSuccess", "Lkotlin/Function0;", "updateActivityLevel", "v", "Lcom/nivora/app/health/ActivityLevel;", "updateAllergies", "", "updateCity", "updateDob", "epochMs", "", "updateEmail", "updateFitnessGoal", "Lcom/nivora/app/health/FitnessGoal;", "updateFoodPreference", "Lcom/nivora/app/health/FoodPreference;", "updateGenderIdentity", "updateHeightCm", "", "(Ljava/lang/Double;)V", "updateHipCm", "updateName", "updatePassword", "updatePhone", "updateSex", "Lcom/nivora/app/health/Sex;", "updateState", "updateWaistCm", "updateWeightKg", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class OnboardingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.usecase.SaveUserProfileUseCase saveProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isOnboarded = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nivora.app.domain.model.OnboardingState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.domain.model.OnboardingState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isSaving = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSaving = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _saveError = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> saveError = null;
    
    @javax.inject.Inject()
    public OnboardingViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.SaveUserProfileUseCase saveProfile, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isOnboarded() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.domain.model.OnboardingState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSaving() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSaveError() {
        return null;
    }
    
    public final void updateName(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updateEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updatePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updatePhone(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updateDob(long epochMs) {
    }
    
    public final void updateSex(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.Sex v) {
    }
    
    public final void updateGenderIdentity(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updateState(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updateCity(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void updateHeightCm(@org.jetbrains.annotations.Nullable()
    java.lang.Double v) {
    }
    
    public final void updateWeightKg(@org.jetbrains.annotations.Nullable()
    java.lang.Double v) {
    }
    
    public final void updateWaistCm(@org.jetbrains.annotations.Nullable()
    java.lang.Double v) {
    }
    
    public final void updateHipCm(@org.jetbrains.annotations.Nullable()
    java.lang.Double v) {
    }
    
    public final void updateFoodPreference(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FoodPreference v) {
    }
    
    public final void updateAllergies(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> v) {
    }
    
    public final void updateActivityLevel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.ActivityLevel v) {
    }
    
    public final void updateFitnessGoal(@org.jetbrains.annotations.NotNull()
    com.nivora.app.health.FitnessGoal v) {
    }
    
    public final void completeOnboarding(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSuccess) {
    }
}