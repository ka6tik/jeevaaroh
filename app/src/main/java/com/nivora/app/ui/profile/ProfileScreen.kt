package com.nivora.app.ui.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.nivora.app.domain.model.Measurement
import com.nivora.app.health.BmiCategory
import com.nivora.app.navigation.Screen
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(viewModel: ProfileViewModel, navController: NavHostController? = null) {
    val profile      by viewModel.profile.collectAsState()
    val measurements by viewModel.measurements.collectAsState()
    var editMode     by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Profile") },
                actions = {
                    IconButton(onClick = { editMode = !editMode }) {
                        Icon(if (editMode) Icons.Filled.Close else Icons.Filled.Edit,
                            if (editMode) "Cancel Edit" else "Edit")
                    }
                    IconButton(onClick = { navController?.navigate(Screen.Settings.route) }) {
                        Icon(Icons.Filled.Settings, "Settings")
                    }
                }
            )
        }
    ) { padding ->
        if (profile == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No profile yet. Complete onboarding first.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            return@Scaffold
        }
        val p = profile!!
        if (editMode) {
            ProfileEditContent(
                profile = p,
                onSave = { name, avatarUri, wa, ig, fb, yt, dob, ht ->
                    viewModel.updateProfile(name, avatarUri, wa, ig, fb, yt, dob, ht)
                    editMode = false
                },
                onSaveMeasurement = { wt, waist, hip ->
                    viewModel.saveMeasurement(wt, waist, hip)
                    editMode = false
                },
                onCancel = { editMode = false },
                modifier = Modifier.padding(padding)
            )
        } else {
            ProfileViewContent(p = p, measurements = measurements, modifier = Modifier.padding(padding))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProfileEditContent(
    profile: com.nivora.app.domain.model.HealthProfile,
    onSave: (String, String?, String?, String?, String?, String?, Long?, Double?) -> Unit,
    onSaveMeasurement: (Double, Double?, Double?) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val u = profile.user
    // Tab: 0 = Profile info, 1 = Measurements
    var tab        by remember { mutableStateOf(0) }
    var name       by remember { mutableStateOf(u.name) }
    var avatarUri  by remember { mutableStateOf(u.avatarUri) }
    var whatsapp   by remember { mutableStateOf(u.whatsapp ?: "") }
    var instagram  by remember { mutableStateOf(u.instagram ?: "") }
    var facebook   by remember { mutableStateOf(u.facebook ?: "") }
    var youtube    by remember { mutableStateOf(u.youtube ?: "") }
    var heightText by remember { mutableStateOf("%.1f".format(u.heightCm)) }
    var dobEpoch   by remember { mutableStateOf(u.dateOfBirthEpochMs) }
    var showDatePicker by remember { mutableStateOf(false) }

    var weightText by remember { mutableStateOf("%.1f".format(profile.latestWeightKg)) }
    var waistText  by remember { mutableStateOf(profile.latestWaistCm?.let { "%.1f".format(it) } ?: "") }
    var hipText    by remember { mutableStateOf(profile.latestHipCm?.let  { "%.1f".format(it) } ?: "") }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { avatarUri = it.toString() }
    }

    // Date picker dialog (Material3)
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = dobEpoch)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { dobEpoch = it }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = tab) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Profile") })
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Measurements") })
        }

        if (tab == 0) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Spacer(Modifier.height(4.dp))

                // Avatar picker
                Box(Modifier.align(Alignment.CenterHorizontally)) {
                    if (avatarUri != null) {
                        AsyncImage(
                            model = avatarUri,
                            contentDescription = "Avatar",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(88.dp).clip(CircleShape)
                        )
                    } else {
                        Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(88.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Outlined.Person, null, modifier = Modifier.size(48.dp),
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer)
                            }
                        }
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.BottomEnd).size(28.dp).clickable { imagePicker.launch("image/*") }
                    ) {
                        Icon(Icons.Outlined.CameraAlt, "Change photo",
                            modifier = Modifier.padding(5.dp), tint = Color.White)
                    }
                }

                OutlinedTextField(
                    value = name, onValueChange = { name = it },
                    label = { Text("Full name") },
                    modifier = Modifier.fillMaxWidth(), singleLine = true
                )

                Text("Physical Details", style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)

                OutlinedTextField(
                    value = heightText, onValueChange = { heightText = it },
                    label = { Text("Height (cm)") },
                    modifier = Modifier.fillMaxWidth(), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    leadingIcon = { Text("📏", fontSize = 18.sp) }
                )

                // DOB — tap to open date picker
                val dobDisplay = java.text.SimpleDateFormat("d MMM yyyy", Locale.getDefault()).format(java.util.Date(dobEpoch))
                OutlinedTextField(
                    value = dobDisplay,
                    onValueChange = {},
                    label = { Text("Date of Birth") },
                    modifier = Modifier.fillMaxWidth().clickable { showDatePicker = true },
                    singleLine = true,
                    readOnly = true,
                    leadingIcon = { Text("🎂", fontSize = 18.sp) },
                    trailingIcon = { Text("▼", fontSize = 12.sp, modifier = Modifier.clickable { showDatePicker = true }) }
                )

                Text("Social Media Links", style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)

                OutlinedTextField(value = whatsapp, onValueChange = { whatsapp = it },
                    label = { Text("WhatsApp number") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                    leadingIcon = { Text("📱", fontSize = 18.sp) })
                OutlinedTextField(value = instagram, onValueChange = { instagram = it },
                    label = { Text("Instagram username") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                    leadingIcon = { Text("📸", fontSize = 18.sp) })
                OutlinedTextField(value = facebook, onValueChange = { facebook = it },
                    label = { Text("Facebook profile link") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                    leadingIcon = { Text("👥", fontSize = 18.sp) })
                OutlinedTextField(value = youtube, onValueChange = { youtube = it },
                    label = { Text("YouTube channel link") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                    leadingIcon = { Text("▶️", fontSize = 18.sp) })

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) { Text("Cancel") }
                    Button(onClick = {
                        onSave(name, avatarUri, whatsapp, instagram, facebook, youtube,
                            dobEpoch, heightText.toDoubleOrNull())
                    },
                        modifier = Modifier.weight(1f)) { Text("Save Changes") }
                }
                Spacer(Modifier.height(16.dp))
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Spacer(Modifier.height(8.dp))
                Text("Log today's measurements", style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold)
                Text("A new entry will be added with today's date — your history is preserved.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)

                OutlinedTextField(
                    value = weightText, onValueChange = { weightText = it },
                    label = { Text("Weight (kg) *") },
                    modifier = Modifier.fillMaxWidth(), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                OutlinedTextField(
                    value = waistText, onValueChange = { waistText = it },
                    label = { Text("Waist circumference (cm) *") },
                    modifier = Modifier.fillMaxWidth(), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                OutlinedTextField(
                    value = hipText, onValueChange = { hipText = it },
                    label = { Text("Hip circumference (cm) *") },
                    modifier = Modifier.fillMaxWidth(), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                val weightOk = weightText.toDoubleOrNull() != null
                val waistOk  = waistText.toDoubleOrNull() != null
                val hipOk    = hipText.toDoubleOrNull() != null

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) { Text("Cancel") }
                    Button(
                        onClick = {
                            onSaveMeasurement(
                                weightText.toDouble(),
                                waistText.toDoubleOrNull(),
                                hipText.toDoubleOrNull()
                            )
                        },
                        enabled = weightOk && waistOk && hipOk,
                        modifier = Modifier.weight(1f)
                    ) { Text("Save Entry") }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProfileViewContent(
    p: com.nivora.app.domain.model.HealthProfile,
    measurements: List<Measurement>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(Modifier.height(4.dp))

        // Avatar + name
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            if (p.user.avatarUri != null) {
                AsyncImage(model = p.user.avatarUri, contentDescription = "Avatar",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(72.dp).clip(CircleShape))
            } else {
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(72.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Outlined.Person, contentDescription = null,
                            modifier = Modifier.size(40.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                }
            }
            Column {
                Text(p.user.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(p.user.email, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (p.user.phone != null)
                    Text(p.user.phone, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        // Social links (only show if set)
        val hasSocials = listOf(p.user.whatsapp, p.user.instagram, p.user.facebook, p.user.youtube).any { !it.isNullOrBlank() }
        if (hasSocials) {
            SectionCard("Social Media") {
                p.user.whatsapp?.let { ProfileRow("📱 WhatsApp", it) }
                p.user.instagram?.let { ProfileRow("📸 Instagram", "@$it") }
                p.user.facebook?.let { ProfileRow("👥 Facebook", it) }
                p.user.youtube?.let { ProfileRow("▶️ YouTube", it) }
            }
        }

        // Personal info
        SectionCard("Personal Information") {
            val dob = SimpleDateFormat("d MMM yyyy", Locale.getDefault())
                .format(Date(p.user.dateOfBirthEpochMs))
            ProfileRow("Date of birth", dob)
            ProfileRow("Sex", p.user.sex.name.lowercase().replaceFirstChar { it.uppercase() })
            ProfileRow("Height", "%.1f cm".format(p.user.heightCm))
            ProfileRow("Location", listOfNotNull(p.user.city, p.user.state, p.user.country).joinToString(", "))
            ProfileRow("Food preference",
                p.user.foodPreference.name.lowercase().replaceFirstChar { it.uppercase() }.replace("_", "-"))
            if (p.user.allergies.isNotEmpty())
                ProfileRow("Allergies", p.user.allergies.joinToString(", "))
            ProfileRow("Activity level", p.user.activityLevel.label)
            ProfileRow("Goal", p.user.fitnessGoal.label)
        }

        // Body metrics
        SectionCard("Body Metrics") {
            ProfileRow("Current weight", "%.1f kg".format(p.latestWeightKg))
            if (p.latestWaistCm != null) ProfileRow("Waist", "%.1f cm".format(p.latestWaistCm))
            if (p.latestHipCm != null)   ProfileRow("Hips",  "%.1f cm".format(p.latestHipCm))
            ProfileRow("BMI", "%.1f — %s".format(p.bmi, p.bmiCategory.label),
                valueColor = bmiColor(p.bmiCategory))
            Text("BMI uses Asian-Pacific cutoffs (WHO recommendation for South Asian populations).",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp))
        }

        // Monthly measurements graph
        if (measurements.size >= 2) {
            MeasurementsGraph(measurements)
        }

        // Nutrition targets
        SectionCard("Daily Nutrition Targets") {
            ProfileRow("Calorie target", "${p.calorieTarget.calories} kcal")
            ProfileRow("  TDEE", "${p.calorieTarget.tdee} kcal")
            val adj = p.calorieTarget.adjustment
            ProfileRow("  Adjustment", "${if (adj >= 0) "+" else ""}$adj kcal")
            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
            ProfileRow("Protein", "${p.macros.proteinG} g")
            ProfileRow("Carbohydrates", "${p.macros.carbsG} g")
            ProfileRow("Fat", "${p.macros.fatG} g")
            ProfileRow("Fibre", "${p.macros.fibreG} g")
            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
            ProfileRow("Water target", "%.1f L".format(p.waterTargetMl / 1000.0))
            ProfileRow("BMR", "${p.bmr.roundToInt()} kcal/day")
            Text("Targets calculated using Mifflin-St Jeor equation (±5% individual variation).",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp))
        }

        // Disclaimer
        Card(modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f))) {
            Text("These calculations are for informational purposes only and do not constitute medical advice. " +
                "Consult a qualified healthcare professional before making significant changes to your diet or activity level.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(12.dp))
        }
        Spacer(Modifier.height(16.dp))
    }
}

private enum class GraphMetric(val label: String) {
    WEIGHT("Weight (kg)"), WAIST("Waist (cm)"), HIP("Hip (cm)")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MeasurementsGraph(measurements: List<Measurement>) {
    var selectedMetric by remember { mutableStateOf(GraphMetric.WEIGHT) }
    var dropdownOpen   by remember { mutableStateOf(false) }

    // Group by month, take latest entry per month, limit to last 6 months
    val monthFmt = SimpleDateFormat("MMM yy", Locale.getDefault())
    val grouped = measurements
        .sortedBy { it.measuredAtEpochMs }
        .groupBy { monthFmt.format(Date(it.measuredAtEpochMs)) }
        .entries.toList().takeLast(6)

    val points: List<Pair<String, Float>> = grouped.mapNotNull { (month, list) ->
        val m = list.last()
        val v = when (selectedMetric) {
            GraphMetric.WEIGHT -> m.weightKg.toFloat()
            GraphMetric.WAIST  -> m.waistCm?.toFloat()
            GraphMetric.HIP    -> m.hipCm?.toFloat()
        }
        v?.let { month to it }
    }

    if (points.size < 2) return

    val lineColor = Color(0xFF26C6A2)
    val dotColor  = Color(0xFF26C6A2)
    val gridColor = Color(0x22FFFFFF)

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Progress", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Box {
                    OutlinedButton(
                        onClick = { dropdownOpen = true },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(selectedMetric.label, style = MaterialTheme.typography.labelSmall)
                    }
                    DropdownMenu(expanded = dropdownOpen, onDismissRequest = { dropdownOpen = false }) {
                        GraphMetric.values().forEach { metric ->
                            DropdownMenuItem(
                                text = { Text(metric.label) },
                                onClick = { selectedMetric = metric; dropdownOpen = false }
                            )
                        }
                    }
                }
            }

            val minV = points.minOf { it.second }
            val maxV = points.maxOf { it.second }
            val range = (maxV - minV).coerceAtLeast(1f)

            Canvas(modifier = Modifier.fillMaxWidth().height(140.dp)) {
                val w = size.width
                val h = size.height
                val padL = 40f; val padR = 16f; val padT = 12f; val padB = 28f
                val chartW = w - padL - padR
                val chartH = h - padT - padB
                val n = points.size

                // 4 horizontal grid lines
                for (i in 0..3) {
                    val y = padT + chartH * i / 3f
                    drawLine(gridColor, Offset(padL, y), Offset(w - padR, y), strokeWidth = 1f)
                }

                // Line path
                val path = Path()
                points.forEachIndexed { i, (_, v) ->
                    val x = padL + chartW * i / (n - 1).toFloat()
                    val y = padT + chartH * (1f - (v - minV) / range)
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                drawPath(path, lineColor, style = Stroke(width = 3f))

                // Dots + x-labels
                points.forEachIndexed { i, (label, v) ->
                    val x = padL + chartW * i / (n - 1).toFloat()
                    val y = padT + chartH * (1f - (v - minV) / range)
                    drawCircle(dotColor, 5f, Offset(x, y))
                }
            }

            // X-axis labels below canvas
            Row(Modifier.fillMaxWidth().padding(start = 40.dp, end = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween) {
                points.forEach { (label, _) ->
                    Text(label, style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp)
                }
            }

            // First vs latest delta
            val first = points.first().second
            val latest = points.last().second
            val delta = latest - first
            val sign = if (delta >= 0) "+" else ""
            Text(
                "Started: %.1f  →  Now: %.1f  (${sign}%.1f)".format(first, latest, delta),
                style = MaterialTheme.typography.labelSmall,
                color = if (delta <= 0 && selectedMetric == GraphMetric.WEIGHT) Color(0xFF4CAF50)
                        else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            HorizontalDivider()
            content()
        }
    }
}

@Composable
private fun ProfileRow(label: String, value: String, valueColor: Color = Color.Unspecified) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = if (valueColor == Color.Unspecified) MaterialTheme.colorScheme.onSurface else valueColor)
    }
}

private fun bmiColor(category: BmiCategory): Color = when (category) {
    is BmiCategory.Underweight -> Color(0xFF2196F3)
    is BmiCategory.Normal      -> Color(0xFF4CAF50)
    is BmiCategory.Overweight  -> Color(0xFFFF9800)
    is BmiCategory.ObeseI      -> Color(0xFFF44336)
    is BmiCategory.ObeseII     -> Color(0xFFB71C1C)
}
