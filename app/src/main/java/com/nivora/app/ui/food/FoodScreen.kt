package com.nivora.app.ui.food

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nivora.app.data.db.entities.FoodItemEntity
import com.nivora.app.data.db.entities.FoodLogEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val MEAL_TYPES = listOf("BREAKFAST", "LUNCH", "DINNER", "SNACK")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodScreen(viewModel: FoodViewModel, onOpenCamera: () -> Unit) {
    val state by viewModel.uiState.collectAsState()
    val dateStr = SimpleDateFormat("EEEE, d MMM", Locale.getDefault()).format(Date())

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Food Log", style = MaterialTheme.typography.titleMedium)
                        Text(dateStr, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onOpenCamera,
                icon = { Icon(Icons.Outlined.CameraAlt, contentDescription = "Scan meal") },
                text = { Text("Scan Meal") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(MEAL_TYPES) { meal ->
                        FilterChip(
                            selected = state.selectedMealType == meal,
                            onClick = { viewModel.selectMealType(meal) },
                            label = { Text(meal.lowercase().replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = { viewModel.search(it) },
                    label = { Text("Search Indian foods…") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            if (state.searchQuery.isNotEmpty()) {
                items(state.searchResults, key = { it.id }) { item ->
                    FoodSearchResultItem(item, onAdd = { viewModel.logFood(item) })
                }
                if (state.searchResults.isEmpty()) {
                    item {
                        Text("No results for \"${state.searchQuery}\"",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 8.dp))
                    }
                }
            }

            item {
                Spacer(Modifier.height(4.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("Today's Log", style = MaterialTheme.typography.titleSmall)
                    Text("${state.totalCaloriesToday.toInt()} kcal",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary)
                }
                HorizontalDivider()
            }

            if (state.todayLogs.isEmpty()) {
                item {
                    Text("No meals logged yet. Search above or scan a meal.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 12.dp))
                }
            } else {
                val grouped = state.todayLogs.groupBy { it.mealType }
                MEAL_TYPES.forEach { meal ->
                    val logs = grouped[meal] ?: return@forEach
                    item {
                        Text(meal.lowercase().replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(top = 8.dp, bottom = 2.dp))
                    }
                    items(logs, key = { it.id }) { log ->
                        FoodLogItem(log, onDelete = { viewModel.deleteLog(log) })
                    }
                }
            }

            item {
                Spacer(Modifier.height(8.dp))
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Daily Nutrition Summary", style = MaterialTheme.typography.titleSmall)
                        Text("Values are approximate (IFCT 2017)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        MacroSummaryRow("Protein", state.totalProteinToday, state.proteinTargetG, "g", Color(0xFFFF9800))
                        MacroSummaryRow("Carbs", state.totalCarbsToday, state.carbsTargetG, "g", Color(0xFF2196F3))
                        MacroSummaryRow("Fat", state.totalFatToday, state.fatTargetG, "g", Color(0xFF9C27B0))
                        MacroSummaryRow("Fibre", state.totalFibreToday, state.fibreTargetG, "g", Color(0xFF4CAF50))
                    }
                }
                Spacer(Modifier.height(80.dp)) // FAB clearance
            }
        }
    }
}

@Composable
private fun FoodSearchResultItem(item: FoodItemEntity, onAdd: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(item.nameEn, style = MaterialTheme.typography.bodyMedium)
            Text("${item.caloriesPer100g.toInt()} kcal/100g · ${item.servingName} (${item.servingSizeG.toInt()}g)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        TextButton(onClick = onAdd) { Text("Add") }
    }
    HorizontalDivider()
}

@Composable
private fun FoodLogItem(log: FoodLogEntity, onDelete: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(log.foodName, style = MaterialTheme.typography.bodyMedium)
            Text("${log.servings}x ${log.servingSizeG.toInt()}g · ${log.caloriesKcal.toInt()} kcal",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Outlined.Delete, contentDescription = "Delete",
                tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
    HorizontalDivider()
}

@Composable
private fun MacroSummaryRow(label: String, value: Float, target: Int, unit: String, color: Color) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodySmall)
        Text("${value.toInt()} / $target $unit", style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    LinearProgressIndicator(
        progress = { if (target > 0) (value / target).coerceIn(0f, 1f) else 0f },
        modifier = Modifier.fillMaxWidth(),
        color = color
    )
}
