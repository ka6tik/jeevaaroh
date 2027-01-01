package com.nivora.app.ui.fitness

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        containerColor = BgTop5,
        topBar = {
            TopAppBar(
                title = {
                    Text("Fitness & Vitals", style = MaterialTheme.typography.titleMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
                },
                actions = {
                    // Manual walk entry button always visible
                    IconButton(onClick = { viewModel.toggleManualEntry() }) {
                        Text("✏️", fontSize = 20.sp)
                    }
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
                // Manual steps card (always shown if logged today)
                if (state.manualSteps > 0 || state.manualMinutes > 0) {
                    item { ManualActivityCard(state.manualSteps, state.manualMinutes) }
                }

                // Pedometer / Health Connect data
                when {
                    state.hasPermissions -> {
                        item {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                val totalSteps = state.stepsToday + state.manualSteps
                                VitalCard(
                                    modifier = Modifier.weight(1f),
                                    emoji    = "👟",
                                    title    = "Steps Today",
                                    value    = "$totalSteps",
                                    sub      = "Goal: ${state.stepGoal}",
                                    progress = (totalSteps.toFloat() / state.stepGoal).coerceIn(0f, 1f),
                                    barColor = Green5
                                )
                                val totalMins = state.activeMinutes + state.manualMinutes
                                VitalCard(
                                    modifier = Modifier.weight(1f),
                                    emoji    = "⏱",
                                    title    = "Active",
                                    value    = "$totalMins min",
                                    sub      = "Goal: ${state.activeGoal} min",
                                    progress = (totalMins.toFloat() / state.activeGoal).coerceIn(0f, 1f),
                                    barColor = Orange5
                                )
                            }
                        }
                        item {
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
                        item { SleepCard(state.sleepHours) }
                        item { StressPlaceholderCard() }
                    }
                    else -> {
                        // Show phone-only steps from manual entry, encourage manual log
                        item { PedometerOnlyCard(state.manualSteps, state.manualMinutes, state.stepGoal, state.activeGoal) }
                    }
                }

                // Feature 2: Coming Soon band card (replaces Health Connect prompt)
                item { FitnessBandComingSoonCard() }
                item { DisclaimerText() }
            }
        }
    }

    // Manual entry dialog
    if (state.showManualEntry) {
        ManualEntryDialog(
            onDismiss = { viewModel.toggleManualEntry() },
            onConfirm = { steps, mins -> viewModel.logManualActivity(steps, mins) }
        )
    }
}

@Composable
private fun ManualEntryDialog(onDismiss: () -> Unit, onConfirm: (Int, Int) -> Unit) {
    var stepsText by remember { mutableStateOf("") }
    var minsText  by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor   = Card5,
        title = {
            Text("Log Walk / Steps", color = Color.White, fontWeight = FontWeight.Bold)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Enter today's activity manually. This adds to your Health Connect data.",
                    style = MaterialTheme.typography.bodySmall, color = TextSub5)
                OutlinedTextField(
                    value         = stepsText,
                    onValueChange = { stepsText = it.filter { c -> c.isDigit() }.take(6) },
                    label         = { Text("Steps walked", color = TextSub5) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier      = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value         = minsText,
                    onValueChange = { minsText = it.filter { c -> c.isDigit() }.take(4) },
                    label         = { Text("Active minutes", color = TextSub5) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier      = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick  = { onConfirm(stepsText.toIntOrNull() ?: 0, minsText.toIntOrNull() ?: 0) },
                colors   = ButtonDefaults.buttonColors(containerColor = Teal5),
                enabled  = stepsText.isNotEmpty() || minsText.isNotEmpty()
            ) {
                Text("Save", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = TextSub5)
            }
        }
    )
}

@Composable
private fun ManualActivityCard(steps: Int, minutes: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = Teal5.copy(alpha = 0.12f)),
        shape    = RoundedCornerShape(16.dp)
    ) {
        Row(
            Modifier.padding(14.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("✏️", fontSize = 22.sp)
                Column {
                    Text("Manually Logged Today", style = MaterialTheme.typography.labelMedium, color = TextSub5)
                    Text(
                        buildString {
                            if (steps > 0) append("$steps steps")
                            if (steps > 0 && minutes > 0) append("  •  ")
                            if (minutes > 0) append("$minutes min active")
                        },
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White, fontWeight = FontWeight.Bold
                    )
                }
            }
            Surface(shape = RoundedCornerShape(8.dp), color = Teal5.copy(alpha = 0.18f)) {
                Text("Manual", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall, color = Teal5)
            }
        }
    }
}

@Composable
private fun PedometerOnlyCard(manualSteps: Int, manualMins: Int, stepGoal: Int, activeGoal: Int) {
    Card(modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Card5),
        shape  = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("📱 Phone Activity", style = MaterialTheme.typography.titleSmall,
                color = Color.White, fontWeight = FontWeight.Bold)
            Text("Connect a fitness band for automatic tracking, or log walks manually with the ✏️ button above.",
                style = MaterialTheme.typography.bodySmall, color = TextSub5)
            Spacer(Modifier.height(4.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                VitalCard(
                    modifier = Modifier.weight(1f),
                    emoji    = "👟",
                    title    = "Steps Logged",
                    value    = "$manualSteps",
                    sub      = "Goal: $stepGoal",
                    progress = (manualSteps.toFloat() / stepGoal).coerceIn(0f, 1f),
                    barColor = Green5
                )
                VitalCard(
                    modifier = Modifier.weight(1f),
                    emoji    = "⏱",
                    title    = "Active",
                    value    = "$manualMins min",
                    sub      = "Goal: $activeGoal min",
                    progress = (manualMins.toFloat() / activeGoal).coerceIn(0f, 1f),
                    barColor = Orange5
                )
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
        shape  = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(44.dp).background(Blue5.copy(alpha = 0.18f), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Outlined.NightsStay, null, tint = Blue5, modifier = Modifier.size(24.dp))
                }
                Column {
                    Text("Last Night's Sleep", style = MaterialTheme.typography.labelMedium, color = TextSub5)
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
                    else            -> Red5
                }
                Surface(shape = RoundedCornerShape(8.dp), color = sleepColor.copy(alpha = 0.18f)) {
                    Text(
                        text     = when { sleepHours >= 7 -> "Good"; sleepHours >= 5 -> "Fair"; else -> "Low" },
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style    = MaterialTheme.typography.labelSmall,
                        color    = sleepColor, fontWeight = FontWeight.Bold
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
        shape  = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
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

// Feature 2: Coming Soon card — replaces Health Connect band prompt
@Composable
private fun FitnessBandComingSoonCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = Card5),
        shape    = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("⌚", fontSize = 22.sp)
                    Text("Fitness Band Sync",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White, fontWeight = FontWeight.Bold)
                }
                Surface(shape = RoundedCornerShape(8.dp), color = Gold5.copy(alpha = 0.15f)) {
                    Text("Coming Soon",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Gold5, fontWeight = FontWeight.Bold)
                }
            }
            Text(
                "Sync Mi Band, Samsung Galaxy Watch, Garmin, Fitbit, boAt, Noise and more. " +
                "We're working on seamless band integration — stay tuned for the next update!",
                style = MaterialTheme.typography.bodySmall, color = TextSub5
            )
            listOf("Mi Band / Xiaomi" to "🏃", "Samsung Galaxy Watch" to "⌚",
                "Garmin / Fitbit" to "🎽", "boAt / Noise" to "🎧").forEach { (name, emoji) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(emoji, fontSize = 16.sp)
                        Text(name, style = MaterialTheme.typography.labelMedium, color = Color.White)
                    }
                    Surface(shape = RoundedCornerShape(6.dp), color = Gold5.copy(alpha = 0.12f)) {
                        Text("Soon", modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall, color = Gold5)
                    }
                }
            }
        }
    }
}

@Composable
private fun DisclaimerText() {
    Text(
        "Fitness data from Health Connect and manual logs. Accuracy depends on your device sensors.",
        style = MaterialTheme.typography.labelSmall, color = TextSub5,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}
