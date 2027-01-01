package com.nivora.app.ui.hydration;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.datastore.WaterEntry;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/nivora/app/ui/hydration/HydrationViewModel;", "Landroidx/lifecycle/ViewModel;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "(Lcom/nivora/app/data/datastore/UserPreferences;)V", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/nivora/app/ui/hydration/HydrationUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addWater", "", "ml", "", "removeEntry", "timeMs", "", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HydrationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.hydration.HydrationUiState> uiState = null;
    
    @javax.inject.Inject()
    public HydrationViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.hydration.HydrationUiState> getUiState() {
        return null;
    }
    
    public final void addWater(int ml) {
    }
    
    public final void removeEntry(long timeMs) {
    }
}