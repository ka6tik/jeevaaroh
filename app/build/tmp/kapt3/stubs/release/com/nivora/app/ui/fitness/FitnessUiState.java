package com.nivora.app.ui.fitness;

import androidx.activity.result.ActivityResultLauncher;
import androidx.health.connect.client.PermissionController;
import androidx.lifecycle.ViewModel;
import com.nivora.app.health.HealthConnectManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010%\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\t\u0010&\u001a\u00020\rH\u00c6\u0003J\t\u0010\'\u001a\u00020\rH\u00c6\u0003Jn\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020\u0005H\u00d6\u0001J\t\u0010-\u001a\u00020.H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013\u00a8\u0006/"}, d2 = {"Lcom/nivora/app/ui/fitness/FitnessUiState;", "", "stepsToday", "", "stepGoal", "", "activeMinutes", "activeGoal", "heartRateBpm", "restingHeartRateBpm", "sleepHours", "", "isHealthConnectAvailable", "", "hasPermissions", "(JIJILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;ZZ)V", "getActiveGoal", "()I", "getActiveMinutes", "()J", "getHasPermissions", "()Z", "getHeartRateBpm", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRestingHeartRateBpm", "getSleepHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getStepGoal", "getStepsToday", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JIJILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;ZZ)Lcom/nivora/app/ui/fitness/FitnessUiState;", "equals", "other", "hashCode", "toString", "", "app_release"})
public final class FitnessUiState {
    private final long stepsToday = 0L;
    private final int stepGoal = 0;
    private final long activeMinutes = 0L;
    private final int activeGoal = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer heartRateBpm = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer restingHeartRateBpm = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double sleepHours = null;
    private final boolean isHealthConnectAvailable = false;
    private final boolean hasPermissions = false;
    
    public FitnessUiState(long stepsToday, int stepGoal, long activeMinutes, int activeGoal, @org.jetbrains.annotations.Nullable()
    java.lang.Integer heartRateBpm, @org.jetbrains.annotations.Nullable()
    java.lang.Integer restingHeartRateBpm, @org.jetbrains.annotations.Nullable()
    java.lang.Double sleepHours, boolean isHealthConnectAvailable, boolean hasPermissions) {
        super();
    }
    
    public final long getStepsToday() {
        return 0L;
    }
    
    public final int getStepGoal() {
        return 0;
    }
    
    public final long getActiveMinutes() {
        return 0L;
    }
    
    public final int getActiveGoal() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getHeartRateBpm() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getRestingHeartRateBpm() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getSleepHours() {
        return null;
    }
    
    public final boolean isHealthConnectAvailable() {
        return false;
    }
    
    public final boolean getHasPermissions() {
        return false;
    }
    
    public FitnessUiState() {
        super();
    }
    
    public final long component1() {
        return 0L;
    }
    
    public final int component2() {
        return 0;
    }
    
    public final long component3() {
        return 0L;
    }
    
    public final int component4() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component7() {
        return null;
    }
    
    public final boolean component8() {
        return false;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.ui.fitness.FitnessUiState copy(long stepsToday, int stepGoal, long activeMinutes, int activeGoal, @org.jetbrains.annotations.Nullable()
    java.lang.Integer heartRateBpm, @org.jetbrains.annotations.Nullable()
    java.lang.Integer restingHeartRateBpm, @org.jetbrains.annotations.Nullable()
    java.lang.Double sleepHours, boolean isHealthConnectAvailable, boolean hasPermissions) {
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