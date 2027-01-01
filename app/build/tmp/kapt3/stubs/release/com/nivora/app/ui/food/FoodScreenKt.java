package com.nivora.app.ui.food;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.nivora.app.data.db.entities.FoodItemEntity;
import com.nivora.app.data.db.entities.FoodLogEntity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0003\u001a\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007\u001a\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0003\u001a:\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001c"}, d2 = {"MEAL_TYPES", "", "", "FoodLogItem", "", "log", "Lcom/nivora/app/data/db/entities/FoodLogEntity;", "onDelete", "Lkotlin/Function0;", "FoodScreen", "viewModel", "Lcom/nivora/app/ui/food/FoodViewModel;", "onOpenCamera", "FoodSearchResultItem", "item", "Lcom/nivora/app/data/db/entities/FoodItemEntity;", "onAdd", "MacroSummaryRow", "label", "value", "", "target", "", "unit", "color", "Landroidx/compose/ui/graphics/Color;", "MacroSummaryRow-xwkQ0AY", "(Ljava/lang/String;FILjava/lang/String;J)V", "app_release"})
public final class FoodScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> MEAL_TYPES = null;
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void FoodScreen(@org.jetbrains.annotations.NotNull()
    com.nivora.app.ui.food.FoodViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onOpenCamera) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FoodSearchResultItem(com.nivora.app.data.db.entities.FoodItemEntity item, kotlin.jvm.functions.Function0<kotlin.Unit> onAdd) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FoodLogItem(com.nivora.app.data.db.entities.FoodLogEntity log, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
}