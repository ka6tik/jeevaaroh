package com.nivora.app.ui.fitness

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.health.connect.client.PermissionController

private val BgTop5   = Color(0xFF0D1F2D)
private val BgBot5   = Color(0xFF0A1628)
private val Card5    = Color(0xFF152231)
private val Green5   = Color(0xFF4CAF50)
private val Teal5    = Color(0xFF26C6A2)
private val Red5     = Color(0xFFEF5350)
private val Purple5  = Color(0xFFAB47BC)
private val Orange5  = Color(0xFFFF7043)
private val Blue5    = Color(0xFF2979FF)
private val Gold5    = Color(0xFFFFD700)
private val TextSub5 = Color(0xFF90A4AE)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitnessScreen(viewModel: FitnessViewModel) {
    val state   by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = PermissionController.createRequestPermissionResultContract()
    ) { viewModel.onPermissionsResult() }

    Scaffold(
        containerColor = BgTop5,
        topBar = {
            TopAppBar(
                title = {
                    Text("Fitness & Vitals", style = MaterialTheme.typography.titleMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
                },
                actions = {
                    if (state.hasPermissions) {
                        IconButton(onClick = { viewModel.refresh() }) {
                            Icon(Icons.Outlined.Refresh, "Refresh", tint = Color.White)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop5)
            )
        }
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop5, BgBot5)))
                .padding(padding)
        ) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when {
                    !state.isHealthConnectAvailable -> {
                        item { HealthConnectInstallCard(context) }
                    }
                    !state.hasPermissions -> {
                        item { PermissionCard { viewModel.requestPermissions(permissionLauncher) } }
                    }
                    else -> {
                        item {
                            // Steps + Active minutes row
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                VitalCard(
                                    modifier    = Modifier.weight(1f),
                                    emoji       = "👟",
                                    title       = "Steps Today",
                                    value       = "${state.stepsToday}",
                                    sub         = "Goal: ${state.stepGoal}",
                                    progress    = (state.stepsToday.toFloat() / state.stepGoal).coerceIn(0f, 1f),
                                    barColor    = Green5
                                )
                                VitalCard(
                                    modifier    = Modifier.weight(1f),
                                    emoji       = "⏱",
                                    title       = "Active",
                                    value       = "${state.activeMinutes} min",
                                    sub         = "Goal: ${state.activeGoal} min",
                                    progress    = (state.activeMinutes.toFloat() / state.activeGoal).coerceIn(0f, 1f),
                                    barColor    = Orange5
                                )
                            }
                        }

                        item {
                            // Heart rate row
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                HeartRateCard(
                                    modifier = Modifier.weight(1f),
                                    title    = "Heart Rate",
                                    bpm      = state.heartRateBpm,
                                    sub      = "Latest reading",
                                    icon     = Icons.Outlined.Favorite,
                                    color    = Red5
                                )
                                HeartRateCard(
                                    modifier = Modifier.weight(1f),
                                    title    = "Resting HR",
                                    bpm      = state.restingHeartRateBpm,
                                    sub      = "7-day average",
                                    icon     = Icons.Outlined.FitnessCenter,
                                    color    = Purple5
                                )
                            }
                        }

                        item {
                            // Sleep card
                            SleepCard(state.sleepHours)
                        }

                        item {
                            // Stress: coming soon (no StressRecord in HC alpha07)
                            StressPlaceholderCard()
                        }
                    }
                }

                item { FitnessBandCard(context) }
                item { DisclaimerText() }
            }
        }
    }
}

@Composable
private fun VitalCard(
    modifier: Modifier,
    emoji: String,
    title: String,
    value: String,
    sub: String,
    progress: Float,
    barColor: Color
) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(emoji, fontSize = 22.sp)
            Text(title, style = MaterialTheme.typography.labelMedium, color = TextSub5)
            Text(value, style = MaterialTheme.typography.titleMedium,
                color = Color.White, fontWeight = FontWeight.Bold)
            Text(sub, style = MaterialTheme.typography.labelSmall, color = TextSub5)
            LinearProgressIndicator(
                progress   = { progress },
                modifier   = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)),
                color      = barColor,
                trackColor = Color.White.copy(alpha = 0.08f)
            )
        }
    }
}

@Composable
private fun HeartRateCard(
    modifier: Modifier,
    title: String,
    bpm: Int?,
    sub: String,
    icon: ImageVector,
    color: Color
) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(Modifier.size(36.dp).background(color.copy(alpha = 0.18f), CircleShape),
                contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            }
            Text(title, style = MaterialTheme.typography.labelMedium, color = TextSub5)
            if (bpm != null) {
                Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text("$bpm", style = MaterialTheme.typography.titleLarge,
                        color = color, fontWeight = FontWeight.Bold)
                    Text("bpm", style = MaterialTheme.typography.labelMedium,
                        color = TextSub5, modifier = Modifier.padding(bottom = 3.dp))
                }
            } else {
                Text("—", style = MaterialTheme.typography.titleLarge,
                    color = TextSub5, fontWeight = FontWeight.Bold)
            }
            Text(sub, style = MaterialTheme.typography.labelSmall, color = TextSub5)
        }
    }
}

@Composable
private fun SleepCard(sleepHours: Double?) {
    Card(modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(44.dp).background(Blue5.copy(alpha = 0.18f), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Outlined.NightsStay, null, tint = Blue5, modifier = Modifier.size(24.dp))
                }
                Column {
                    Text("Last Night's Sleep", style = MaterialTheme.typography.labelMedium,
                        color = TextSub5)
                    if (sleepHours != null) {
                        Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text("%.1f".format(sleepHours), style = MaterialTheme.typography.titleLarge,
                                color = Color.White, fontWeight = FontWeight.Bold)
                            Text("hours", style = MaterialTheme.typography.labelMedium,
                                color = TextSub5, modifier = Modifier.padding(bottom = 3.dp))
                        }
                    } else {
                        Text("No data", style = MaterialTheme.typography.titleMedium, color = TextSub5)
                    }
                    Text("Target: 7–9 hrs", style = MaterialTheme.typography.labelSmall, color = TextSub5)
                }
            }
            if (sleepHours != null) {
                val sleepColor = when {
                    sleepHours >= 7 -> Green5
                    sleepHours >= 5 -> Gold5
                    else -> Red5
                }
                Surface(shape = RoundedCornerShape(8.dp), color = sleepColor.copy(alpha = 0.18f)) {
                    Text(
                        text = when { sleepHours >= 7 -> "Good" ; sleepHours >= 5 -> "Fair" ; else -> "Low" },
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = sleepColor, fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun StressPlaceholderCard() {
    Card(modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(44.dp).background(Orange5.copy(alpha = 0.18f), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Text("🧘", fontSize = 22.sp)
                }
                Column {
                    Text("Stress Monitor", style = MaterialTheme.typography.labelMedium, color = TextSub5)
                    Text("Coming soon", style = MaterialTheme.typography.titleSmall,
                        color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Requires HRV / wearable data", style = MaterialTheme.typography.labelSmall, color = TextSub5)
                }
            }
            Surface(shape = RoundedCornerShape(8.dp), color = Orange5.copy(alpha = 0.12f)) {
                Text("Soon", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall, color = Orange5)
            }
        }
    }
}

@Composable
private fun FitnessBandCard(context: android.content.Context) {
    Card(modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("⌚", fontSize = 22.sp)
                Text("Connect Your Fitness Band",
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White, fontWeight = FontWeight.Bold)
            }
            Text(
                "Sync data from any Health Connect-compatible device — Mi Band, Samsung Galaxy Watch, " +
                "Garmin, Fitbit, OnePlus Watch, boAt and more. Install the device's app, enable " +
                "Health Connect sync, then tap the button below.",
                style = MaterialTheme.typography.bodySmall, color = TextSub5
            )
            // Band icons row
            listOf("Mi Band / Xiaomi" to "🏃", "Samsung Galaxy Watch" to "⌚",
                "Garmin / Fitbit" to "🎽", "boAt / Noise" to "🎧").forEach { (name, emoji) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(emoji, fontSize = 16.sp)
                        Text(name, style = MaterialTheme.typography.labelMedium, color = Color.White)
                    }
                    Surface(shape = RoundedCornerShape(6.dp), color = Green5.copy(alpha = 0.12f)) {
                        Text("Supported", modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall, color = Green5)
                    }
                }
            }
            Button(
                onClick = {
                    context.startActivity(Intent(Intent.ACTION_VIEW,
                        Uri.parse("market://details?id=com.google.android.apps.healthdata")))
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Teal5)
            ) {
                Text("Open Health Connect", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun PermissionCard(onGrant: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("⚡ Connect Health Connect",
                style = MaterialTheme.typography.titleSmall,
                color = Color.White, fontWeight = FontWeight.Bold)
            Text(
                "Grant permissions to see your steps, active minutes, heart rate and sleep data. " +
                "All data stays on your device — JEEVAAROH never uploads your health records.",
                style = MaterialTheme.typography.bodySmall, color = TextSub5
            )
            listOf("👟 Steps & active minutes", "❤️ Heart rate (live + resting)", "🌙 Sleep duration").forEach {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(it.take(2), fontSize = 14.sp)
                    Text(it.drop(3), style = MaterialTheme.typography.bodySmall, color = Color.White)
                }
            }
            Button(
                onClick  = onGrant,
                modifier = Modifier.fillMaxWidth(),
                colors   = ButtonDefaults.buttonColors(containerColor = Teal5)
            ) {
                Text("Grant Permissions", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun HealthConnectInstallCard(context: android.content.Context) {
    Card(modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Card5),
        shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Health Connect Not Installed",
                style = MaterialTheme.typography.titleSmall, color = Color.White, fontWeight = FontWeight.Bold)
            Text("JEEVAAROH uses Google Health Connect to read data from your fitness bands and phone sensors.",
                style = MaterialTheme.typography.bodySmall, color = TextSub5)
            Button(
                onClick = {
                    context.startActivity(Intent(Intent.ACTION_VIEW,
                        Uri.parse("market://details?id=com.google.android.apps.healthdata")))
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Teal5)
            ) {
                Text("Install Health Connect", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun DisclaimerText() {
    Text(
        "Data sourced from Health Connect. Accuracy depends on your device sensors and wearable sync status.",
        style = MaterialTheme.typography.labelSmall, color = TextSub5,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}
