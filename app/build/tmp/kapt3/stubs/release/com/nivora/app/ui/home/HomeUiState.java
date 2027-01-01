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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J\t\u00100\u001a\u00020\u0005H\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\t\u00103\u001a\u00020\u0005H\u00c6\u0003J\t\u00104\u001a\u00020\u0005H\u00c6\u0003J\u009b\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u00c6\u0001J\u0013\u00106\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00108\u001a\u00020\u0005H\u00d6\u0001J\t\u00109\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016\u00a8\u0006:"}, d2 = {"Lcom/nivora/app/ui/home/HomeUiState;", "", "profile", "Lcom/nivora/app/domain/model/HealthProfile;", "caloriesConsumed", "", "proteinConsumedG", "carbsConsumedG", "fatConsumedG", "fibreConsumedG", "waterConsumedMl", "stepsToday", "workoutMinutes", "dailyTipIndex", "notifications", "updateAvailable", "", "updateApkUrl", "", "updateVersionName", "(Lcom/nivora/app/domain/model/HealthProfile;IIIIIIIIIIZLjava/lang/String;Ljava/lang/String;)V", "getCaloriesConsumed", "()I", "getCarbsConsumedG", "getDailyTipIndex", "getFatConsumedG", "getFibreConsumedG", "getNotifications", "getProfile", "()Lcom/nivora/app/domain/model/HealthProfile;", "getProteinConsumedG", "getStepsToday", "getUpdateApkUrl", "()Ljava/lang/String;", "getUpdateAvailable", "()Z", "getUpdateVersionName", "getWaterConsumedMl", "getWorkoutMinutes", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_release"})
public final class HomeUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.nivora.app.domain.model.HealthProfile profile = null;
    private final int caloriesConsumed = 0;
    private final int proteinConsumedG = 0;
    private final int carbsConsumedG = 0;
    private final int fatConsumedG = 0;
    private final int fibreConsumedG = 0;
    private final int waterConsumedMl = 0;
    private final int stepsToday = 0;
    private final int workoutMinutes = 0;
    private final int dailyTipIndex = 0;
    private final int notifications = 0;
    private final boolean updateAvailable = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String updateApkUrl = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String updateVersionName = null;
    
    public HomeUiState(@org.jetbrains.annotations.Nullable()
    com.nivora.app.domain.model.HealthProfile profile, int caloriesConsumed, int proteinConsumedG, int carbsConsumedG, int fatConsumedG, int fibreConsumedG, int waterConsumedMl, int stepsToday, int workoutMinutes, int dailyTipIndex, int notifications, boolean updateAvailable, @org.jetbrains.annotations.Nullable()
    java.lang.String updateApkUrl, @org.jetbrains.annotations.Nullable()
    java.lang.String updateVersionName) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.nivora.app.domain.model.HealthProfile getProfile() {
        return null;
    }
    
    public final int getCaloriesConsumed() {
        return 0;
    }
    
    public final int getProteinConsumedG() {
        return 0;
    }
    
    public final int getCarbsConsumedG() {
        return 0;
    }
    
    public final int getFatConsumedG() {
        return 0;
    }
    
    public final int getFibreConsumedG() {
        return 0;
    }
    
    public final int getWaterConsumedMl() {
        return 0;
    }
    
    public final int getStepsToday() {
        return 0;
    }
    
    public final int getWorkoutMinutes() {
        return 0;
    }
    
    public final int getDailyTipIndex() {
        return 0;
    }
    
    public final int getNotifications() {
        return 0;
    }
    
    public final boolean getUpdateAvailable() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getUpdateApkUrl() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getUpdateVersionName() {
        return null;
    }
    
    public HomeUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.nivora.app.domain.model.HealthProfile component1() {
        return null;
    }
    
    public final int component10() {
        return 0;
    }
    
    public final int component11() {
        return 0;
    }
    
    public final boolean component12() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    public final int component2() {
        return 0;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final int component9() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.ui.home.HomeUiState copy(@org.jetbrains.annotations.Nullable()
    com.nivora.app.domain.model.HealthProfile profile, int caloriesConsumed, int proteinConsumedG, int carbsConsumedG, int fatConsumedG, int fibreConsumedG, int waterConsumedMl, int stepsToday, int workoutMinutes, int dailyTipIndex, int notifications, boolean updateAvailable, @org.jetbrains.annotations.Nullable()
    java.lang.String updateApkUrl, @org.jetbrains.annotations.Nullable()
    java.lang.String updateVersionName) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}