package com.nivora.app.ui.summary;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.domain.model.HealthProfile;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import java.util.Calendar;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u0015"}, d2 = {"Lcom/nivora/app/ui/summary/WeeklySummaryViewModel;", "Landroidx/lifecycle/ViewModel;", "getHealthProfile", "Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "foodRepo", "Lcom/nivora/app/data/repository/FoodRepository;", "(Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;Lcom/nivora/app/data/datastore/UserPreferences;Lcom/nivora/app/data/repository/FoodRepository;)V", "_isLoading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_summary", "Lcom/nivora/app/ui/summary/WeeklySummary;", "isLoading", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "summary", "getSummary", "loadSummary", "", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class WeeklySummaryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.usecase.GetHealthProfileUseCase getHealthProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.FoodRepository foodRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nivora.app.ui.summary.WeeklySummary> _summary = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.summary.WeeklySummary> summary = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isLoading = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isLoading = null;
    
    @javax.inject.Inject()
    public WeeklySummaryViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.GetHealthProfileUseCase getHealthProfile, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.FoodRepository foodRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.summary.WeeklySummary> getSummary() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isLoading() {
        return null;
    }
    
    public final void loadSummary() {
    }
}