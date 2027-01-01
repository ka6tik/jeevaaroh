package com.nivora.app.ui.fitness;

import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.font.FontWeight;
import androidx.health.connect.client.PermissionController;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\b\u0010\r\u001a\u00020\u000eH\u0003\u001a\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003\u001a\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003\u001aD\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0001H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b!\u0010\"\u001a\u0016\u0010#\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0%H\u0003\u001a\u0017\u0010&\u001a\u00020\u000e2\b\u0010\'\u001a\u0004\u0018\u00010(H\u0003\u00a2\u0006\u0002\u0010)\u001a\b\u0010*\u001a\u00020\u000eH\u0003\u001aJ\u0010+\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0001H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b1\u00102\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\f\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00063"}, d2 = {"BgBot5", "Landroidx/compose/ui/graphics/Color;", "J", "BgTop5", "Blue5", "Card5", "Gold5", "Green5", "Orange5", "Purple5", "Red5", "Teal5", "TextSub5", "DisclaimerText", "", "FitnessBandCard", "context", "Landroid/content/Context;", "FitnessScreen", "viewModel", "Lcom/nivora/app/ui/fitness/FitnessViewModel;", "HealthConnectInstallCard", "HeartRateCard", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "bpm", "", "sub", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "HeartRateCard-kKL39v8", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;J)V", "PermissionCard", "onGrant", "Lkotlin/Function0;", "SleepCard", "sleepHours", "", "(Ljava/lang/Double;)V", "StressPlaceholderCard", "VitalCard", "emoji", "value", "progress", "", "barColor", "VitalCard-PE3pjmc", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FJ)V", "app_release"})
public final class FitnessScreenKt {
    private static final long BgTop5 = 0L;
    private static final long BgBot5 = 0L;
    private static final long Card5 = 0L;
    private static final long Green5 = 0L;
    private static final long Teal5 = 0L;
    private static final long Red5 = 0L;
    private static final long Purple5 = 0L;
    private static final long Orange5 = 0L;
    private static final long Blue5 = 0L;
    private static final long Gold5 = 0L;
    private static final long TextSub5 = 0L;
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void FitnessScreen(@org.jetbrains.annotations.NotNull()
    com.nivora.app.ui.fitness.FitnessViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SleepCard(java.lang.Double sleepHours) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StressPlaceholderCard() {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FitnessBandCard(android.content.Context context) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PermissionCard(kotlin.jvm.functions.Function0<kotlin.Unit> onGrant) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void HealthConnectInstallCard(android.content.Context context) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DisclaimerText() {
    }
}