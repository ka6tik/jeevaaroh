package com.nivora.app.ui.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.HealthCalculator
import com.nivora.app.ui.components.NivoraPrimaryButton
import com.nivora.app.ui.onboarding.OnboardingViewModel

private val COMMON_ALLERGIES = listOf("Gluten", "Dairy", "Nuts", "Eggs", "Shellfish", "Soy")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun GoalsScreen(
    viewModel: OnboardingViewModel,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    val caloriePreview by derivedStateOf {
        val w = state.weightKg ?: return@derivedStateOf null
        val h = state.heightCm ?: return@derivedStateOf null
        val dob = state.dateOfBirthEpochMs ?: return@derivedStateOf null
        val age = ((System.currentTimeMillis() - dob) / (365.25 * 24 * 3600 * 1000)).toInt().coerceAtLeast(1)
        val bmr = HealthCalculator.bmrMifflinStJeor(w, h, age, state.sex)
        val tdee = HealthCalculator.tdee(bmr, state.activityLevel)
        HealthCalculator.calorieTarget(tdee, state.fitnessGoal, state.sex)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Your goals") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            Text("Food preference", style = MaterialTheme.typography.labelLarge)
            listOf(
                FoodPreference.VEGETARIAN to "Vegetarian",
                FoodPreference.NON_VEGETARIAN to "Non-vegetarian",
                FoodPreference.VEGAN to "Vegan",
                FoodPreference.EGGETARIAN to "Eggetarian"
            ).forEach { (pref, label) ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    RadioButton(selected = state.foodPreference == pref, onClick = { viewModel.updateFoodPreference(pref) })
                    Text(label, style = MaterialTheme.typography.bodyMedium)
                }
            }

            Text("Food allergies (Optional)", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                COMMON_ALLERGIES.forEach { allergy ->
                    ElevatedFilterChip(
                        selected = allergy in state.allergies,
                        onClick = {
                            val updated = if (allergy in state.allergies)
                                state.allergies - allergy
                            else state.allergies + allergy
                            viewModel.updateAllergies(updated)
                        },
                        label = { Text(allergy) }
                    )
                }
            }

            Text("Activity level", style = MaterialTheme.typography.labelLarge)
            ActivityLevel.entries.forEach { level ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    RadioButton(
                        selected = state.activityLevel == level,
                        onClick = { viewModel.updateActivityLevel(level) }
                    )
                    Column {
                        Text(level.label, style = MaterialTheme.typography.bodyMedium)
                        Text(level.description, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            Text("Fitness goal", style = MaterialTheme.typography.labelLarge)
            listOf(
                FitnessGoal.WEIGHT_LOSS to "Weight loss",
                FitnessGoal.WEIGHT_GAIN to "Weight gain",
                FitnessGoal.MAINTAIN to "Maintain weight",
                FitnessGoal.GENERAL_FITNESS to "General fitness"
            ).forEach { (goal, label) ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    RadioButton(selected = state.fitnessGoal == goal, onClick = { viewModel.updateFitnessGoal(goal) })
                    Text(label, style = MaterialTheme.typography.bodyMedium)
                }
            }

            // Live calorie preview
            caloriePreview?.let { target ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Your estimated daily calorie target:", style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Text("${target.calories} kcal/day", style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Text("Maintenance: ${target.tdee} kcal • ${
                            if (target.adjustment < 0) "Deficit: ${-target.adjustment} kcal"
                            else if (target.adjustment > 0) "Surplus: ${target.adjustment} kcal"
                            else "Maintenance target"
                        }", style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            NivoraPrimaryButton("Continue", onClick = onNext)
            Spacer(Modifier.height(16.dp))
        }
    }
}
