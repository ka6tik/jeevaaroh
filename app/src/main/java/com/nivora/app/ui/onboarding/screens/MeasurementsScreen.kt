package com.nivora.app.ui.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.nivora.app.domain.model.HeightUnit
import com.nivora.app.domain.model.WeightUnit
import com.nivora.app.health.HealthCalculator
import com.nivora.app.ui.components.NivoraPrimaryButton
import com.nivora.app.ui.components.NivoraTextField
import com.nivora.app.ui.onboarding.OnboardingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeasurementsScreen(
    viewModel: OnboardingViewModel,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var heightUnit by rememberSaveable { mutableStateOf(HeightUnit.CM) }
    var weightUnit by rememberSaveable { mutableStateOf(WeightUnit.KG) }
    var heightCmText by rememberSaveable { mutableStateOf("") }
    var heightFeetText by rememberSaveable { mutableStateOf("") }
    var heightInchText by rememberSaveable { mutableStateOf("") }
    var weightText by rememberSaveable { mutableStateOf("") }
    var waistText by rememberSaveable { mutableStateOf("") }
    var hipText by rememberSaveable { mutableStateOf("") }

    val bmiDisplay by derivedStateOf {
        val w = weightText.toDoubleOrNull() ?: state.weightKg
        val h = state.heightCm
        if (w != null && h != null && h > 0) {
            val bmi = HealthCalculator.bmi(w, h)
            "%.1f — %s".format(bmi, HealthCalculator.bmiCategory(bmi).label)
        } else null
    }

    fun syncHeight() {
        val h = when (heightUnit) {
            HeightUnit.CM -> heightCmText.toDoubleOrNull()
            HeightUnit.FEET_INCHES -> {
                val ft = heightFeetText.toIntOrNull() ?: 0
                val inch = heightInchText.toDoubleOrNull() ?: 0.0
                if (ft > 0 || inch > 0) HealthCalculator.feetInchesToCm(ft, inch) else null
            }
        }
        viewModel.updateHeightCm(h)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Your measurements") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            // Height
            Text("Height", style = MaterialTheme.typography.labelLarge)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = heightUnit == HeightUnit.CM, shape = SegmentedButtonDefaults.itemShape(0, 2),
                    onClick = { heightUnit = HeightUnit.CM; syncHeight() }
                ) { Text("cm") }
                SegmentedButton(
                    selected = heightUnit == HeightUnit.FEET_INCHES, shape = SegmentedButtonDefaults.itemShape(1, 2),
                    onClick = { heightUnit = HeightUnit.FEET_INCHES; syncHeight() }
                ) { Text("ft / in") }
            }
            if (heightUnit == HeightUnit.CM) {
                NivoraTextField(
                    value = heightCmText,
                    onValueChange = { heightCmText = it; syncHeight() },
                    label = "Height (cm)",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NivoraTextField(
                        value = heightFeetText,
                        onValueChange = { heightFeetText = it; syncHeight() },
                        label = "Feet", modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    NivoraTextField(
                        value = heightInchText,
                        onValueChange = { heightInchText = it; syncHeight() },
                        label = "Inches", modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                    )
                }
            }

            // Weight
            Text("Weight", style = MaterialTheme.typography.labelLarge)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = weightUnit == WeightUnit.KG, shape = SegmentedButtonDefaults.itemShape(0, 2),
                    onClick = { weightUnit = WeightUnit.KG }
                ) { Text("kg") }
                SegmentedButton(
                    selected = weightUnit == WeightUnit.LBS, shape = SegmentedButtonDefaults.itemShape(1, 2),
                    onClick = { weightUnit = WeightUnit.LBS }
                ) { Text("lbs") }
            }
            NivoraTextField(
                value = weightText,
                onValueChange = {
                    weightText = it
                    val kg = it.toDoubleOrNull()?.let { v ->
                        if (weightUnit == WeightUnit.LBS) HealthCalculator.lbsToKg(v) else v
                    }
                    viewModel.updateWeightKg(kg)
                },
                label = if (weightUnit == WeightUnit.KG) "Weight (kg)" else "Weight (lbs)",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            // BMI live preview
            bmiDisplay?.let { bmi ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Your BMI: $bmi", style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Text(
                            "BMI is a screening indicator, not a diagnosis. See profile for full disclaimer.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Waist
            Text("Waist circumference *", style = MaterialTheme.typography.labelLarge)
            Text(
                "Measure at the narrowest point of your waist, roughly at the level of your navel, " +
                "while breathing normally. Do not hold your breath or pull the tape tight.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            NivoraTextField(
                value = waistText,
                onValueChange = { waistText = it; viewModel.updateWaistCm(it.toDoubleOrNull()) },
                label = "Waist circumference (cm)",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            // Hip
            Text("Hip circumference *", style = MaterialTheme.typography.labelLarge)
            Text(
                "Measure around the fullest part of your hips and buttocks. " +
                "Waist-to-hip ratio helps assess cardiovascular and metabolic risk.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            NivoraTextField(
                value = hipText,
                onValueChange = { hipText = it; viewModel.updateHipCm(it.toDoubleOrNull()) },
                label = "Hip circumference (cm)",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Spacer(Modifier.height(8.dp))
            NivoraPrimaryButton(
                text = "Continue",
                enabled = state.heightCm != null && state.weightKg != null
                    && state.waistCm != null && state.hipCm != null,
                onClick = onNext
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}
