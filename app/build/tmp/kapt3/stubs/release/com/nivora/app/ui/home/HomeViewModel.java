package com.nivora.app.ui.home;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.nivora.app.BuildConfig;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.domain.model.HealthProfile;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import com.nivora.app.health.HealthConnectManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;
import java.net.URL;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\u0006\u0010\u0019\u001a\u00020\u0015R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/nivora/app/ui/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "getHealthProfile", "Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;", "userPreferences", "Lcom/nivora/app/data/datastore/UserPreferences;", "foodRepository", "Lcom/nivora/app/data/repository/FoodRepository;", "healthConnect", "Lcom/nivora/app/health/HealthConnectManager;", "context", "Landroid/content/Context;", "(Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;Lcom/nivora/app/data/datastore/UserPreferences;Lcom/nivora/app/data/repository/FoodRepository;Lcom/nivora/app/health/HealthConnectManager;Landroid/content/Context;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/nivora/app/ui/home/HomeUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addWater", "", "ml", "", "checkForUpdate", "dismissUpdate", "Companion", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences userPreferences = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.FoodRepository foodRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.health.HealthConnectManager healthConnect = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nivora.app.ui.home.HomeUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.home.HomeUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> DAILY_TIPS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.ui.home.HomeViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.GetHealthProfileUseCase getHealthProfile, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences userPreferences, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.FoodRepository foodRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.health.HealthConnectManager healthConnect, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.home.HomeUiState> getUiState() {
        return null;
    }
    
    private final void checkForUpdate() {
    }
    
    public final void dismissUpdate() {
    }
    
    public final void addWater(int ml) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/nivora/app/ui/home/HomeViewModel$Companion;", "", "()V", "DAILY_TIPS", "", "", "getDAILY_TIPS", "()Ljava/util/List;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getDAILY_TIPS() {
            return null;
        }
    }
}