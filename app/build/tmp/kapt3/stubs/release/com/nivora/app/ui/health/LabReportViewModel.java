package com.nivora.app.ui.health;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.nivora.app.data.db.LabReportDao;
import com.nivora.app.data.db.entities.LabBiomarkerEntity;
import com.nivora.app.data.db.entities.LabReportEntity;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.health.LabReportParser;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.SharingStarted;
import java.io.File;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J&\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&J\u000e\u0010\'\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011\u00a8\u0006("}, d2 = {"Lcom/nivora/app/ui/health/LabReportViewModel;", "Landroidx/lifecycle/ViewModel;", "dao", "Lcom/nivora/app/data/db/LabReportDao;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "context", "Landroid/content/Context;", "(Lcom/nivora/app/data/db/LabReportDao;Lcom/nivora/app/data/datastore/UserPreferences;Landroid/content/Context;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/nivora/app/ui/health/LabUiState;", "biomarkers", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/nivora/app/data/db/entities/LabBiomarkerEntity;", "getBiomarkers", "()Lkotlinx/coroutines/flow/StateFlow;", "reports", "Lcom/nivora/app/data/db/entities/LabReportEntity;", "getReports", "ui", "getUi", "buildSampleLabText", "", "clearError", "", "deleteReport", "id", "extractText", "uri", "Landroid/net/Uri;", "localFile", "Ljava/io/File;", "importReport", "reportName", "labName", "reportDateMs", "", "selectReport", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class LabReportViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.LabReportDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nivora.app.ui.health.LabUiState> _ui = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.health.LabUiState> ui = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.LabReportEntity>> reports = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.LabBiomarkerEntity>> biomarkers = null;
    
    @javax.inject.Inject()
    public LabReportViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.LabReportDao dao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nivora.app.ui.health.LabUiState> getUi() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.LabReportEntity>> getReports() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.LabBiomarkerEntity>> getBiomarkers() {
        return null;
    }
    
    public final void selectReport(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void clearError() {
    }
    
    /**
     * Imports a PDF or image URI: copies it to app-private files, runs OCR stub,
     * parses biomarkers and persists everything to the encrypted DB.
     *
     * Real OCR (ML Kit / Gemini Vision) will replace the stub in M5.
     * shortcut: OCR is a keyword-scan stub, not real document OCR — replace in M5 with ML Kit Document Scanner or Gemini Vision via secure backend proxy.
     */
    public final void importReport(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.NotNull()
    java.lang.String reportName, @org.jetbrains.annotations.NotNull()
    java.lang.String labName, long reportDateMs) {
    }
    
    public final void deleteReport(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    private final java.lang.String extractText(android.net.Uri uri, java.io.File localFile) {
        return null;
    }
    
    private final java.lang.String buildSampleLabText() {
        return null;
    }
}