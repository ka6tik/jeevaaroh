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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nivora.app.health.Sex
import com.nivora.app.ui.components.NivoraPrimaryButton
import com.nivora.app.ui.onboarding.OnboardingViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val INDIAN_STATES = listOf(
    "Andhra Pradesh", "Assam", "Bihar", "Delhi", "Gujarat",
    "Karnataka", "Kerala", "Madhya Pradesh", "Maharashtra",
    "Punjab", "Rajasthan", "Tamil Nadu", "Telangana",
    "Uttar Pradesh", "West Bengal", "Other"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSetupScreen(
    viewModel: OnboardingViewModel,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var stateDropdownExpanded by rememberSaveable { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { viewModel.updateDob(it) }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text("Cancel") } }
        ) { DatePicker(state = datePickerState) }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("About you") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            // Date of birth
            Text("Date of birth", style = MaterialTheme.typography.labelLarge)
            OutlinedTextField(
                value = state.dateOfBirthEpochMs
                    ?.let { dateFormat.format(Date(it)) } ?: "Tap to select",
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Date of birth") },
                trailingIcon = { TextButton(onClick = { showDatePicker = true }) { Text("Change") } }
            )

            // Sex
            Text("Sex (used for health calculations)", style = MaterialTheme.typography.labelLarge)
            Text(
                "We use this to calculate your metabolic rate. This is not shared.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            listOf(Sex.MALE to "Male", Sex.FEMALE to "Female", Sex.PREFER_NOT_TO_SAY to "Prefer not to say")
                .forEach { (sex, label) ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        RadioButton(
                            selected = state.sex == sex,
                            onClick = { viewModel.updateSex(sex) }
                        )
                        Text(label, style = MaterialTheme.typography.bodyMedium)
                    }
                }

            // Gender identity (optional)
            OutlinedTextField(
                value = state.genderIdentity,
                onValueChange = { viewModel.updateGenderIdentity(it) },
                label = { Text("Gender identity (Optional)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Location
            Text("Location", style = MaterialTheme.typography.labelLarge)
            Text(
                "We use your state to provide region-specific food suggestions.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = "India",
                onValueChange = {},
                label = { Text("Country") },
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = stateDropdownExpanded,
                onExpandedChange = { stateDropdownExpanded = it }
            ) {
                OutlinedTextField(
                    value = state.state.ifEmpty { "Select state" },
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("State") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(stateDropdownExpanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = stateDropdownExpanded,
                    onDismissRequest = { stateDropdownExpanded = false }
                ) {
                    INDIAN_STATES.forEach { s ->
                        DropdownMenuItem(
                            text = { Text(s) },
                            onClick = { viewModel.updateState(s); stateDropdownExpanded = false }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = state.city,
                onValueChange = { viewModel.updateCity(it) },
                label = { Text("City / District (Optional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))
            NivoraPrimaryButton("Continue", onClick = onNext)
            Spacer(Modifier.height(16.dp))
        }
    }
}
