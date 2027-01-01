package com.nivora.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.FileProvider;
import androidx.lifecycle.ViewModel;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.db.UserDao;
import com.nivora.app.worker.ReminderWorker;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015J\u0006\u0010\u0016\u001a\u00020\u0013J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/nivora/app/ui/settings/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "userDao", "Lcom/nivora/app/data/db/UserDao;", "foodLogDao", "Lcom/nivora/app/data/db/FoodLogDao;", "measurementDao", "Lcom/nivora/app/data/db/MeasurementDao;", "context", "Landroid/content/Context;", "(Lcom/nivora/app/data/datastore/UserPreferences;Lcom/nivora/app/data/db/UserDao;Lcom/nivora/app/data/db/FoodLogDao;Lcom/nivora/app/data/db/MeasurementDao;Landroid/content/Context;)V", "notifState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/nivora/app/ui/settings/NotifState;", "getNotifState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteAccount", "", "onDone", "Lkotlin/Function0;", "exportData", "reschedule", "setNotifFruit", "v", "", "setNotifMeal", "setNotifWalk", "setNotifWater", "setQuietHours", "start", "", "end", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.FoodLogDao foodLogDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.MeasurementDao measurementDao = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.settings.NotifState> notifState = null;
    
    @javax.inject.Inject()
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.UserDao userDao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.FoodLogDao foodLogDao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.MeasurementDao measurementDao, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.settings.NotifState> getNotifState() {
        return null;
    }
    
    public final void setNotifWater(boolean v) {
    }
    
    public final void setNotifMeal(boolean v) {
    }
    
    public final void setNotifWalk(boolean v) {
    }
    
    public final void setNotifFruit(boolean v) {
    }
    
    public final void setQuietHours(int start, int end) {
    }
    
    private final void reschedule() {
    }
    
    public final void exportData() {
    }
    
    public final void deleteAccount(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
}