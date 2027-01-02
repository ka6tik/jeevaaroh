package com.nivora.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.nivora.app.BuildConfig
import com.nivora.app.navigation.Screen

private val BgTop    = Color(0xFF0D1F2D)
private val BgBottom = Color(0xFF0A1628)
private val CardDark = Color(0xFF152231)
private val Teal     = Color(0xFF26C6A2)
private val DangerRed = Color(0xFFEF5350)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavHostController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showPasswordDialog by remember { mutableStateOf(false) }
    val notif by viewModel.notifState.collectAsState()

    if (showPasswordDialog) {
        var newPassword by remember { mutableStateOf("") }
        var confirm by remember { mutableStateOf("") }
        var pwError by remember { mutableStateOf<String?>(null) }
        AlertDialog(
            onDismissRequest = { showPasswordDialog = false },
            title = { Text("Change Password", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = newPassword, onValueChange = { newPassword = it; pwError = null },
                        label = { Text("New password") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = confirm, onValueChange = { confirm = it; pwError = null },
                        label = { Text("Confirm password") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (pwError != null)
                        Text(pwError!!, color = DangerRed, style = MaterialTheme.typography.labelSmall)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    when {
                        newPassword.length < 6 -> pwError = "Password must be at least 6 characters."
                        newPassword != confirm -> pwError = "Passwords do not match."
                        else -> {
                            viewModel.changePassword(newPassword)
                            showPasswordDialog = false
                        }
                    }
                }) { Text("Save", fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { showPasswordDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Account?", fontWeight = FontWeight.Bold) },
            text  = { Text("This will permanently delete all your health data, logs, and profile. This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    viewModel.deleteAccount { navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } } }
                }) { Text("Delete Permanently", color = DangerRed, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Scaffold(
        containerColor = BgTop,
        topBar = {
            TopAppBar(
                title = { Text("Settings", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            // --- Notifications ---
            SettingsSection("Notifications") {
                NotifToggleItem(Icons.Outlined.WaterDrop, "Water Reminders",
                    "Hourly reminders during waking hours", notif.water) { viewModel.setNotifWater(it) }
                NotifToggleItem(Icons.Outlined.Restaurant, "Meal Reminders",
                    "Breakfast, lunch & dinner alerts", notif.meal) { viewModel.setNotifMeal(it) }
                NotifToggleItem(Icons.Outlined.DirectionsWalk, "Walk Reminders",
                    "Morning and evening walk nudges", notif.walk) { viewModel.setNotifWalk(it) }
                NotifToggleItem(Icons.Outlined.Spa, "Fruit Reminders",
                    "Daily fruit intake reminder", notif.fruit) { viewModel.setNotifFruit(it) }
                // Quiet hours
                Column(Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.NightlightRound, null, tint = Teal,
                            modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Quiet Hours", style = MaterialTheme.typography.bodyMedium,
                                color = Color.White, fontWeight = FontWeight.Medium)
                            Text("No notifications ${notif.quietStart}:00 – ${notif.quietEnd}:00",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.5f))
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text("Start: ${notif.quietStart}:00", style = MaterialTheme.typography.labelSmall,
                        color = Teal)
                    Slider(
                        value = notif.quietStart.toFloat(),
                        onValueChange = { viewModel.setQuietHours(it.toInt(), notif.quietEnd) },
                        valueRange = 18f..23f, steps = 4,
                        colors = SliderDefaults.colors(thumbColor = Teal, activeTrackColor = Teal)
                    )
                    Text("End: ${notif.quietEnd}:00", style = MaterialTheme.typography.labelSmall,
                        color = Teal)
                    Slider(
                        value = notif.quietEnd.toFloat(),
                        onValueChange = { viewModel.setQuietHours(notif.quietStart, it.toInt()) },
                        valueRange = 5f..10f, steps = 4,
                        colors = SliderDefaults.colors(thumbColor = Teal, activeTrackColor = Teal)
                    )
                }
            }

            // --- Data ---
            SettingsSection("Data") {
                SettingsItem(
                    icon  = Icons.Outlined.FileDownload,
                    title = "Export My Data",
                    sub   = "Download food logs & measurements as CSV"
                ) { viewModel.exportData() }
                SettingsItem(
                    icon  = Icons.Outlined.Restaurant,
                    title = "Regional Foods",
                    sub   = "Curated Indian food recommendations"
                ) { navController.navigate(Screen.RegionalFoods.route) }
            }

            // --- App Info ---
            SettingsSection("App Info") {
                SettingsItem(
                    icon  = Icons.Outlined.Info,
                    title = "About JEEVAAROH",
                    sub   = "Your ascent to better health"
                ) {}
                SettingsItem(
                    icon  = Icons.Outlined.Update,
                    title = "Version",
                    sub   = BuildConfig.VERSION_NAME
                ) {}
                SettingsItem(
                    icon  = Icons.Outlined.Star,
                    title = "Rate the App",
                    sub   = "Enjoying JEEVAAROH? Leave a review"
                ) {}
            }

            // --- Support ---
            SettingsSection("Support") {
                SettingsItem(
                    icon  = Icons.Outlined.Feedback,
                    title = "Send Feedback",
                    sub   = "Help us improve with your suggestions"
                ) { navController.navigate(Screen.Feedback.route) }
                SettingsItem(
                    icon  = Icons.Outlined.HelpOutline,
                    title = "Help & FAQ",
                    sub   = "Common questions answered"
                ) {}
                SettingsItem(
                    icon  = Icons.Outlined.PrivacyTip,
                    title = "Privacy Policy",
                    sub   = "How we protect your data"
                ) {}
            }

            // --- Account ---
            SettingsSection("Account") {
                SettingsItem(
                    icon  = Icons.Outlined.Lock,
                    title = "Change Password",
                    sub   = "Update your login password"
                ) { showPasswordDialog = true }
                SettingsItem(
                    icon  = Icons.Outlined.Delete,
                    title = "Delete Account",
                    sub   = "Permanently remove all your data",
                    titleColor = DangerRed
                ) { showDeleteDialog = true }
            }

            Spacer(Modifier.height(24.dp))
            Text(
                "Developed by Ka6tik · JEEVAAROH v2.1.0",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.35f),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun NotifToggleItem(
    icon: ImageVector,
    title: String,
    sub: String,
    checked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Color.White.copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium,
                color = Color.White, fontWeight = FontWeight.Medium)
            Text(sub, style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.5f))
        }
        Switch(
            checked = checked,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Teal)
        )
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            title.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = Teal,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors   = CardDefaults.cardColors(containerColor = CardDark),
            shape    = RoundedCornerShape(14.dp)
        ) {
            Column(Modifier.padding(4.dp), content = content)
        }
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    title: String,
    sub: String,
    titleColor: Color = Color.White,
    onClick: () -> Unit
) {
    Surface(
        modifier  = Modifier.fillMaxWidth(),
        color     = Color.Transparent,
        onClick   = onClick
    ) {
        Row(
            Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = titleColor.copy(alpha = if (titleColor == Color.White) 0.7f else 1f),
                modifier = Modifier.size(20.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyMedium,
                    color = titleColor, fontWeight = FontWeight.Medium)
                Text(sub, style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.5f))
            }
            Text("›", fontSize = 18.sp, color = Color.White.copy(alpha = 0.4f))
        }
    }
}
