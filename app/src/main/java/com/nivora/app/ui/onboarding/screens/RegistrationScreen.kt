package com.nivora.app.ui.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.nivora.app.ui.components.NivoraPrimaryButton
import com.nivora.app.ui.components.NivoraTextField
import com.nivora.app.ui.onboarding.OnboardingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    viewModel: OnboardingViewModel,
    onNext: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var nameError by rememberSaveable { mutableStateOf<String?>(null) }
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var passwordError by rememberSaveable { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        nameError = if (state.name.isBlank()) "Please enter your name" else null
        emailError = if (!state.email.contains("@")) "Please enter a valid email" else null
        passwordError = when {
            state.password.length < 8 -> "Password must be at least 8 characters"
            !state.password.any { it.isUpperCase() } -> "Add at least one uppercase letter"
            !state.password.any { it.isLowerCase() } -> "Add at least one lowercase letter"
            !state.password.any { it.isDigit() } -> "Add at least one number"
            !state.password.any { !it.isLetterOrDigit() } -> "Add at least one special character"
            state.password != confirmPassword -> "Passwords do not match"
            else -> null
        }
        return nameError == null && emailError == null && passwordError == null
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Create account") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(Modifier.height(8.dp))
            NivoraTextField(
                value = state.name,
                onValueChange = { viewModel.updateName(it); nameError = null },
                label = "Full name",
                error = nameError,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )
            NivoraTextField(
                value = state.email,
                onValueChange = { viewModel.updateEmail(it); emailError = null },
                label = "Email address",
                error = emailError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next)
            )
            NivoraTextField(
                value = state.phone,
                onValueChange = { viewModel.updatePhone(it) },
                label = "Mobile number (Optional)",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next)
            )
            NivoraTextField(
                value = state.password,
                onValueChange = { viewModel.updatePassword(it); passwordError = null },
                label = "Password",
                isPassword = true,
                error = passwordError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Next)
            )
            if (state.password.isNotEmpty()) {
                PasswordRequirements(state.password)
            }
            NivoraTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it; passwordError = null },
                label = "Confirm password",
                isPassword = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done)
            )
            Spacer(Modifier.height(8.dp))
            NivoraPrimaryButton(text = "Continue") {
                if (validate()) onNext()
            }
            TextButton(onClick = onNavigateToLogin) {
                Text("Already have an account? Sign in")
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun PasswordRequirements(password: String) {
    val met   = Color(0xFF2E7D32)
    val unmet = Color(0xFFB71C1C)
    val rules = listOf(
        "At least 8 characters"      to (password.length >= 8),
        "One uppercase letter (A-Z)"  to password.any { it.isUpperCase() },
        "One lowercase letter (a-z)"  to password.any { it.isLowerCase() },
        "One number (0-9)"            to password.any { it.isDigit() },
        "One special character (!@#\$)" to password.any { !it.isLetterOrDigit() }
    )
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        rules.forEach { (label, done) ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = if (done) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if (done) met else unmet,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (done) met else unmet
                )
            }
        }
    }
}
