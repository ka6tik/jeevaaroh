package com.nivora.app.ui.food;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.entities.FoodItemEntity;
import com.nivora.app.data.db.entities.FoodLogEntity;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.flow.StateFlow;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u000bJ\u000e\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u000bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/nivora/app/ui/food/FoodViewModel;", "Landroidx/lifecycle/ViewModel;", "foodRepository", "Lcom/nivora/app/data/repository/FoodRepository;", "userPreferences", "Lcom/nivora/app/data/datastore/UserPreferences;", "getHealthProfile", "Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;", "(Lcom/nivora/app/data/repository/FoodRepository;Lcom/nivora/app/data/datastore/UserPreferences;Lcom/nivora/app/domain/usecase/GetHealthProfileUseCase;)V", "_searchQuery", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_uiState", "Lcom/nivora/app/ui/food/FoodUiState;", "currentUserId", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteLog", "", "log", "Lcom/nivora/app/data/db/entities/FoodLogEntity;", "logFood", "item", "Lcom/nivora/app/data/db/entities/FoodItemEntity;", "servings", "", "logScannedFood", "detected", "Lcom/nivora/app/ui/food/DetectedFood;", "search", "q", "selectMealType", "type", "app_release"})
@kotlin.OptIn(markerClass = {kotlinx.coroutines.FlowPreview.class, kotlinx.coroutines.ExperimentalCoroutinesApi.class})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class FoodViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.repository.FoodRepository foodRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences userPreferences = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.domain.usecase.GetHealthProfileUseCase getHealthProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nivora.app.ui.food.FoodUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.food.FoodUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _searchQuery = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentUserId;
    
    @javax.inject.Inject()
    public FoodViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.repository.FoodRepository foodRepository, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences userPreferences, @org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.usecase.GetHealthProfileUseCase getHealthProfile) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.food.FoodUiState> getUiState() {
        return null;
    }
    
    public final void search(@org.jetbrains.annotations.NotNull()
    java.lang.String q) {
    }
    
    public final void selectMealType(@org.jetbrains.annotations.NotNull()
    java.lang.String type) {
    }
    
    public final void logFood(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodItemEntity item, float servings) {
    }
    
    public final void logScannedFood(@org.jetbrains.annotations.NotNull()
    com.nivora.app.ui.food.DetectedFood detected) {
    }
    
    public final void deleteLog(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodLogEntity log) {
    }
}