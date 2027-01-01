package com.nivora.app.ui.food;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

/**
 * M5 FoodScanViewModel — enhanced stub with realistic Indian meal detection.
 * Backend proxy call wiring is ready; replace BACKEND_PROXY_URL and uncomment in M5 server work.
 * shortcut: Gemini Vision call is a stub — replace with real HTTPS backend proxy in M5 server sprint.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0014"}, d2 = {"Lcom/nivora/app/ui/food/FoodScanViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "MEAL_SCENARIOS", "", "Lcom/nivora/app/ui/food/DetectedFood;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/nivora/app/ui/food/ScanUiState;", "scenarioIndex", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "analyzeImage", "", "imageUri", "Landroid/net/Uri;", "reset", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class FoodScanViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nivora.app.ui.food.ScanUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.food.ScanUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.util.List<com.nivora.app.ui.food.DetectedFood>> MEAL_SCENARIOS = null;
    private int scenarioIndex = 0;
    
    @javax.inject.Inject()
    public FoodScanViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.food.ScanUiState> getUiState() {
        return null;
    }
    
    public final void analyzeImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri imageUri) {
    }
    
    public final void reset() {
    }
}