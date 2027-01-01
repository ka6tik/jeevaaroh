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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\f\u001a\u00020\b\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\bH\u00c6\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003Je\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\f\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001J\t\u0010&\u001a\u00020\bH\u00d6\u0001R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017\u00a8\u0006\'"}, d2 = {"Lcom/nivora/app/ui/summary/WeeklySummary;", "", "avgCalories", "", "avgProteinG", "avgWaterMl", "avgSteps", "topInsight", "", "nutritionInsights", "", "actionItems", "weekLabel", "(IIIILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getActionItems", "()Ljava/util/List;", "getAvgCalories", "()I", "getAvgProteinG", "getAvgSteps", "getAvgWaterMl", "getNutritionInsights", "getTopInsight", "()Ljava/lang/String;", "getWeekLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_release"})
public final class WeeklySummary {
    private final int avgCalories = 0;
    private final int avgProteinG = 0;
    private final int avgWaterMl = 0;
    private final int avgSteps = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String topInsight = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> nutritionInsights = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> actionItems = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String weekLabel = null;
    
    public WeeklySummary(int avgCalories, int avgProteinG, int avgWaterMl, int avgSteps, @org.jetbrains.annotations.NotNull()
    java.lang.String topInsight, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> nutritionInsights, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> actionItems, @org.jetbrains.annotations.NotNull()
    java.lang.String weekLabel) {
        super();
    }
    
    public final int getAvgCalories() {
        return 0;
    }
    
    public final int getAvgProteinG() {
        return 0;
    }
    
    public final int getAvgWaterMl() {
        return 0;
    }
    
    public final int getAvgSteps() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTopInsight() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getNutritionInsights() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getActionItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getWeekLabel() {
        return null;
    }
    
    public final int component1() {
        return 0;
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nivora.app.ui.summary.WeeklySummary copy(int avgCalories, int avgProteinG, int avgWaterMl, int avgSteps, @org.jetbrains.annotations.NotNull()
    java.lang.String topInsight, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> nutritionInsights, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> actionItems, @org.jetbrains.annotations.NotNull()
    java.lang.String weekLabel) {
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