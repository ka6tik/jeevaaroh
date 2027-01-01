package com.nivora.app.ui.health;

import android.net.Uri;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.NavigationBarItemDefaults;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.font.FontWeight;
import androidx.navigation.NavHostController;
import com.nivora.app.data.db.entities.LabReportEntity;
import com.nivora.app.navigation.Screen;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\f\u001a\u00020\rH\u0003\u001a\u0016\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0003\u001a\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007\u001a,\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0003\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u001b"}, d2 = {"BgBot", "Landroidx/compose/ui/graphics/Color;", "J", "BgTop", "BlueL", "CardDark", "GoldN", "Green", "NavBg", "OrangeH", "RedCrit", "Teal", "DisclaimerBanner", "", "EmptyState", "onUpload", "Lkotlin/Function0;", "LabReportScreen", "viewModel", "Lcom/nivora/app/ui/health/LabReportViewModel;", "navController", "Landroidx/navigation/NavHostController;", "ReportCard", "report", "Lcom/nivora/app/data/db/entities/LabReportEntity;", "onClick", "onDelete", "app_release"})
public final class LabReportScreenKt {
    private static final long BgTop = 0L;
    private static final long BgBot = 0L;
    private static final long CardDark = 0L;
    private static final long Green = 0L;
    private static final long Teal = 0L;
    private static final long NavBg = 0L;
    private static final long RedCrit = 0L;
    private static final long OrangeH = 0L;
    private static final long BlueL = 0L;
    private static final long GoldN = 0L;
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void LabReportScreen(@org.jetbrains.annotations.NotNull()
    com.nivora.app.ui.health.LabReportViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.navigation.NavHostController navController) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReportCard(com.nivora.app.data.db.entities.LabReportEntity report, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EmptyState(kotlin.jvm.functions.Function0<kotlin.Unit> onUpload) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DisclaimerBanner() {
    }
}