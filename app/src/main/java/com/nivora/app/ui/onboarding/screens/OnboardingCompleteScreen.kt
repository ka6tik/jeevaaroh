package com.nivora.app.ui.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nivora.app.health.HealthCalculator
import com.nivora.app.ui.components.NivoraPrimaryButton
import com.nivora.app.ui.onboarding.OnboardingViewModel

@Composable
fun OnboardingCompleteScreen(
    viewModel: OnboardingViewModel,
    onStartJourney: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState()
    val saveError by viewModel.saveError.collectAsState()

    val metrics by derivedStateOf {
        val w = state.weightKg ?: return@derivedStateOf null
        val h = state.heightCm ?: return@derivedStateOf null
        val dob = state.dateOfBirthEpochMs ?: return@derivedStateOf null
        val age = ((System.currentTimeMillis() - dob) / (365.25 * 24 * 3600 * 1000)).toInt().coerceAtLeast(1)
        val bmi = HealthCalculator.bmi(w, h)
        val bmr = HealthCalculator.bmrMifflinStJeor(w, h, age, state.sex)
        val tdee = HealthCalculator.tdee(bmr, state.activityLevel)
        val calories = HealthCalculator.calorieTarget(tdee, state.fitnessGoal, state.sex)
        val macros = HealthCalculator.macroTargets(w, calories.calories.toDouble(), state.sex, state.activityLevel)
        val water = HealthCalculator.dailyWaterTarget(w, state.activityLevel)
        Triple(bmi to HealthCalculator.bmiCategory(bmi), calories, Triple(macros.proteinG, macros.fibreG, water))
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(24.dp))
            Text("Welcome to JEEVAAROH, ${state.name.substringBefore(" ")}! 🌱",
                style = MaterialTheme.typography.titleLarge)
            Text("Here's your personalised health summary.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)

            metrics?.let { (bmiPair, calories, extras) ->
                val (bmi, bmiCat) = bmiPair
                val (protein, fibre, water) = extras

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SummaryRow("Daily calories", "${calories.calories} kcal")
                        HorizontalDivider()
                        SummaryRow("Daily protein", "$protein g")
                        HorizontalDivider()
                        SummaryRow("Daily fibre", "$fibre g")
                        HorizontalDivider()
                        SummaryRow("Daily water", "${water / 1000.0} L")
                        HorizontalDivider()
                        SummaryRow("Your BMI", "%.1f — %s".format(bmi, bmiCat.label))
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Text(
                        text = HealthCalculator.DISCLAIMER_BMI,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            saveError?.let { error ->
                Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            if (isSaving) {
                CircularProgressIndicator()
            } else {
                NivoraPrimaryButton(
                    text = "Start my journey",
                    onClick = { viewModel.completeOnboarding(onStartJourney) }
                )
            }

            Text(
                text = HealthCalculator.DISCLAIMER_MEDICAL,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.titleSmall)
    }
}
