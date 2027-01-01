package com.nivora.app.ui.profile;

import android.net.Uri;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.navigation.NavHostController;
import com.nivora.app.domain.model.Measurement;
import com.nivora.app.health.BmiCategory;
import com.nivora.app.navigation.Screen;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003\u001a\u0098\u0001\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072J\u0010\b\u001aF\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00010\t2\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0003\u001a,\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0018\u0010\u0019\u001a\u001c\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007\u001a(\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0003\u001a#\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\n2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\b$H\u0003\u001a\u0015\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\'H\u0002\u00a2\u0006\u0002\u0010(\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006)"}, d2 = {"MeasurementsGraph", "", "measurements", "", "Lcom/nivora/app/domain/model/Measurement;", "ProfileEditContent", "profile", "Lcom/nivora/app/domain/model/HealthProfile;", "onSave", "Lkotlin/Function8;", "", "", "", "onSaveMeasurement", "Lkotlin/Function3;", "onCancel", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "ProfileRow", "label", "value", "valueColor", "Landroidx/compose/ui/graphics/Color;", "ProfileRow-mxwnekA", "(Ljava/lang/String;Ljava/lang/String;J)V", "ProfileScreen", "viewModel", "Lcom/nivora/app/ui/profile/ProfileViewModel;", "navController", "Landroidx/navigation/NavHostController;", "ProfileViewContent", "p", "SectionCard", "title", "content", "Landroidx/compose/runtime/Composable;", "bmiColor", "category", "Lcom/nivora/app/health/BmiCategory;", "(Lcom/nivora/app/health/BmiCategory;)J", "app_release"})
public final class ProfileScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ProfileScreen(@org.jetbrains.annotations.NotNull()
    com.nivora.app.ui.profile.ProfileViewModel viewModel, @org.jetbrains.annotations.Nullable()
    androidx.navigation.NavHostController navController) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ProfileEditContent(com.nivora.app.domain.model.HealthProfile profile, kotlin.jvm.functions.Function8<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.Long, ? super java.lang.Double, kotlin.Unit> onSave, kotlin.jvm.functions.Function3<? super java.lang.Double, ? super java.lang.Double, ? super java.lang.Double, kotlin.Unit> onSaveMeasurement, kotlin.jvm.functions.Function0<kotlin.Unit> onCancel, androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ProfileViewContent(com.nivora.app.domain.model.HealthProfile p, java.util.List<com.nivora.app.domain.model.Measurement> measurements, androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void MeasurementsGraph(java.util.List<com.nivora.app.domain.model.Measurement> measurements) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionCard(java.lang.String title, kotlin.jvm.functions.Function0<kotlin.Unit> content) {
    }
    
    private static final long bmiColor(com.nivora.app.health.BmiCategory category) {
        return 0L;
    }
}