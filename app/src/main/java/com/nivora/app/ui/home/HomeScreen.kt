package com.nivora.app.ui.home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.SystemUpdate
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.nivora.app.navigation.Screen

// ── Palette matching mockup ────────────────────────────────────────────────
private val BgTop        = Color(0xFF0D1F2D)
private val BgBottom     = Color(0xFF0A1628)
private val CardDark     = Color(0xFF152231)
private val CardBorder   = Color(0xFF1E3448)
private val Green        = Color(0xFF4CAF50)
private val Teal         = Color(0xFF26C6A2)
private val Orange       = Color(0xFFFF6B35)
private val Blue         = Color(0xFF2979FF)
private val Purple       = Color(0xFF9C27B0)
private val GoldStar     = Color(0xFFFFD700)
private val Gold         = Color(0xFFE8C04A)
private val GoldLight    = Color(0xFFFFF1AA)
private val AmberBg      = Color(0xFFFFF3E0)
private val AmberText    = Color(0xFFBF360C)
private val AmberRed     = Color(0xFFD32F2F)
private val NavBg        = Color(0xFF0E1C2B)
private val BrandBg      = Color(0xFF0B1929)

@Composable
fun HomeScreen(viewModel: HomeViewModel, navController: NavHostController) {
    val state by viewModel.uiState.collectAsState()
    val profile = state.profile
    val context = LocalContext.current

    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    val (greetEmoji, greetWord) = when (hour) {
        in 5..11  -> "🌅" to "Good Morning"
        in 12..16 -> "☀️" to "Good Afternoon"
        else       -> "🌙" to "Good Evening"
    }
    val firstName    = profile?.user?.name?.substringBefore(" ") ?: ""
    val calorieTarget = profile?.calorieTarget?.calories ?: 2000
    val waterTarget  = profile?.waterTargetMl ?: 2500

    Scaffold(
        containerColor = BgTop,
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            NavigationBar(containerColor = NavBg, tonalElevation = 0.dp) {
                listOf(
                    Triple(Screen.Home,              "Home",    Icons.Outlined.Home),
                    Triple(Screen.FoodLog,           "Food",    Icons.Outlined.Restaurant),
                    Triple(Screen.FitnessPlaceholder,"Fitness", Icons.Outlined.FitnessCenter),
                    Triple(Screen.HealthPlaceholder, "Health",  Icons.Outlined.MedicalServices),
                    Triple(Screen.ProfilePlaceholder,"Profile", Icons.Outlined.Person)
                ).forEach { (screen, label, icon) ->
                    NavigationBarItem(
                        selected = screen == Screen.Home,
                        onClick  = { if (screen != Screen.Home) navController.navigate(screen.route) },
                        icon     = { Icon(icon, contentDescription = label) },
                        label    = { Text(label, fontSize = 10.sp) },
                        colors   = NavigationBarItemDefaults.colors(
                            selectedIconColor   = Green,
                            selectedTextColor   = Green,
                            unselectedIconColor = Color.White.copy(alpha = 0.5f),
                            unselectedTextColor = Color.White.copy(alpha = 0.5f),
                            indicatorColor      = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
                .padding(padding)
                .windowInsetsPadding(WindowInsets.statusBars)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            // ── Feature 3: Update banner → Play Store ─────────────────────
            if (state.updateAvailable) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Gold.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2E1A)),
                    shape  = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.SystemUpdate, null, tint = Green, modifier = Modifier.size(24.dp))
                            Column {
                                Text("New version v${state.updateVersionName} available!",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Update on the Play Store",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.6f))
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Button(
                                onClick = {
                                    try {
                                        context.startActivity(Intent(Intent.ACTION_VIEW,
                                            Uri.parse("market://details?id=com.jeevaaroh.app")))
                                    } catch (_: Exception) {
                                        context.startActivity(Intent(Intent.ACTION_VIEW,
                                            Uri.parse("https://play.google.com/store/apps/details?id=com.jeevaaroh.app")))
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Green),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 5.dp)
                            ) { Text("Update", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold) }
                            IconButton(onClick = { viewModel.dismissUpdate() }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Filled.Close, "Dismiss",
                                    tint = Color.White.copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }

            // ── Feature 5: Password change reminder ───────────────────────
            if (state.showPasswordReminder) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AmberRed.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2E1A1A)),
                    shape  = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Text("🔐", fontSize = 20.sp)
                            Column {
                                Text("Security Reminder",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold, color = Color.White)
                                Text("It's been 90+ days — please update your password",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.7f))
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Button(
                                onClick = {
                                    viewModel.dismissPasswordReminder()
                                    navController.navigate(Screen.ProfilePlaceholder.route)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = AmberRed),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 5.dp)
                            ) { Text("Change", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold) }
                            IconButton(onClick = { viewModel.dismissPasswordReminder() }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Filled.Close, "Dismiss",
                                    tint = Color.White.copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }

            // ── Brand header card ─────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF0F2236), Color(0xFF0B1929))),
                        RoundedCornerShape(18.dp)
                    )
                    .border(
                        width = 1.dp,
                        brush = Brush.horizontalGradient(listOf(Gold.copy(alpha = 0.6f), Teal.copy(alpha = 0.4f), Gold.copy(alpha = 0.6f))),
                        shape = RoundedCornerShape(18.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        // Supertitle line
                        Text(
                            "✦  A COMPLETE HEALTH & FITNESS JOURNEY  ✦",
                            fontSize = 7.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gold.copy(alpha = 0.75f),
                            letterSpacing = 1.5.sp
                        )
                        Spacer(Modifier.height(4.dp))
                        // Main brand name with gradient shimmer effect
                        Text(
                            buildAnnotatedString {
                                withStyle(SpanStyle(
                                    brush = Brush.horizontalGradient(listOf(GoldLight, Gold, GoldStar)),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 30.sp,
                                    letterSpacing = 2.sp
                                )) { append("JEEVAAROH") }
                            }
                        )
                        Spacer(Modifier.height(3.dp))
                        // Tagline with divider dashes
                        Text(
                            buildAnnotatedString {
                                withStyle(SpanStyle(color = Gold.copy(alpha = 0.6f), fontSize = 10.sp)) { append("—  ") }
                                withStyle(SpanStyle(color = Teal.copy(alpha = 0.9f), fontSize = 10.sp, fontWeight = FontWeight.Medium)) { append("The ascent of life") }
                                withStyle(SpanStyle(color = Gold.copy(alpha = 0.6f), fontSize = 10.sp)) { append("  —") }
                            }
                        )
                        Spacer(Modifier.height(6.dp))
                        // Pillar row
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Nutrition", "Fitness", "Wellness", "Growth").forEach { pillar ->
                                Text(
                                    pillar.uppercase(),
                                    fontSize = 7.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Gold.copy(alpha = 0.55f),
                                    letterSpacing = 0.8.sp
                                )
                            }
                        }
                    }
                    // Notification bell
                    val notifications = state.notifications
                    if (notifications > 0) {
                        BadgedBox(badge = { Badge(containerColor = AmberRed) { Text("$notifications", style = MaterialTheme.typography.labelSmall, color = Color.White) } }) {
                            IconButton(onClick = {}) {
                                Icon(Icons.Filled.Notifications, "Notifications", tint = Gold.copy(alpha = 0.85f))
                            }
                        }
                    } else {
                        IconButton(onClick = {}) {
                            Icon(Icons.Filled.Notifications, "Notifications", tint = Gold.copy(alpha = 0.6f))
                        }
                    }
                }
            }

            // ── Greeting ─────────────────────────────────────────────────
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(greetEmoji, fontSize = 26.sp)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        "$greetWord${if (firstName.isNotEmpty()) ", $firstName" else ""}!",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        "Let's make today count.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }

            // ── Health Reminder tip (right below greeting) ────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors   = CardDefaults.cardColors(containerColor = AmberBg),
                shape    = RoundedCornerShape(12.dp)
            ) {
                Row(
                    Modifier.padding(12.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Text("💡", fontSize = 18.sp)
                    Text(HomeViewModel.DAILY_TIPS[state.dailyTipIndex],
                        style = MaterialTheme.typography.bodySmall, color = AmberText,
                        modifier = Modifier.weight(1f))
                }
            }

            // ── Fruit of the Day ──────────────────────────────────────────
            data class FruitInfo(val emoji: String, val name: String, val kcal: String, val reasons: List<String>)
            val fruits = listOf(
                FruitInfo("🍌","Banana","~89 kcal", listOf("Rich in potassium — supports heart & muscle function","High in B6 — boosts brain health","Natural energy source before a workout")),
                FruitInfo("🍎","Apple","~52 kcal",  listOf("High fibre keeps digestion smooth","Vitamin C strengthens immunity","Quercetin reduces inflammation")),
                FruitInfo("🍊","Orange","~47 kcal", listOf("Excellent vitamin C source — daily immunity","Folate supports cell repair","Low calorie, high hydration")),
                FruitInfo("🍇","Grapes","~67 kcal", listOf("Resveratrol protects heart health","Antioxidants fight free radicals","Natural sweetness reduces sugar cravings")),
                FruitInfo("🥭","Mango","~60 kcal",  listOf("Vitamin A supports eye health","Vitamin C boosts collagen","Digestive enzymes aid gut health")),
                FruitInfo("🍓","Strawberry","~32 kcal",listOf("Highest vitamin C among common fruits","Anthocyanins improve memory","Very low calorie, high in fibre")),
                FruitInfo("🍑","Peach","~39 kcal",  listOf("Vitamin A keeps skin glowing","Beta-carotene protects against sun damage","Low glycaemic — safe for blood sugar"))
            )
            val todayFruit = fruits[java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR) % fruits.size]
            var fruitEaten by remember { mutableStateOf(false) }
            val fruitAccent = if (fruitEaten) Color(0xFF2E7D32) else Color(0xFFB71C1C)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors   = CardDefaults.cardColors(containerColor = CardDark),
                shape    = RoundedCornerShape(14.dp)
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.1f)) {
                                Text(todayFruit.emoji, fontSize = 22.sp, modifier = Modifier.padding(10.dp))
                            }
                            Column {
                                Text("Fruit of the Day", style = MaterialTheme.typography.labelSmall, color = Teal)
                                Text(todayFruit.name, style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White, fontWeight = FontWeight.SemiBold)
                                Text(todayFruit.kcal, style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.5f))
                            }
                        }
                        Surface(
                            shape   = RoundedCornerShape(20.dp),
                            color   = fruitAccent.copy(alpha = 0.18f),
                            onClick = { fruitEaten = !fruitEaten }
                        ) {
                            Text(
                                if (fruitEaten) "✓ Eaten" else "Mark Eaten",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = fruitAccent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    // Suggestions: red when not eaten, green when eaten
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        todayFruit.reasons.forEach { reason ->
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.Top) {
                                Text("•", color = fruitAccent, fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.labelSmall)
                                Text(reason, style = MaterialTheme.typography.labelSmall,
                                    color = fruitAccent)
                            }
                        }
                    }
                }
            }

            // ── 2×2 Metric grid ──────────────────────────────────────────
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard(
                    modifier  = Modifier.weight(1f),
                    emoji     = "🔥",
                    value     = "${state.caloriesConsumed}",
                    sub       = "/ $calorieTarget kcal",
                    progress  = (state.caloriesConsumed.toFloat() / calorieTarget).coerceIn(0f, 1f),
                    barColor  = Orange,
                    onClick   = { navController.navigate(Screen.FoodLog.route) }
                )
                MetricCard(
                    modifier  = Modifier.weight(1f),
                    emoji     = "👟",
                    value     = "${state.stepsToday}",
                    sub       = "steps · 10K goal",
                    progress  = (state.stepsToday.toFloat() / 10000).coerceIn(0f, 1f),
                    barColor  = Green,
                    onClick   = { navController.navigate(Screen.FitnessPlaceholder.route) }
                )
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard(
                    modifier  = Modifier.weight(1f),
                    emoji     = "💧",
                    value     = "%.1f L".format(state.waterConsumedMl / 1000.0),
                    sub       = "/ %.1f L".format(waterTarget / 1000.0),
                    progress  = (state.waterConsumedMl.toFloat() / waterTarget).coerceIn(0f, 1f),
                    barColor  = Blue,
                    onClick   = { navController.navigate(Screen.Hydration.route) }
                )
                MetricCard(
                    modifier  = Modifier.weight(1f),
                    emoji     = "⏱",
                    value     = "${state.workoutMinutes} min",
                    sub       = "activity today",
                    progress  = (state.workoutMinutes.toFloat() / 60).coerceIn(0f, 1f),
                    barColor  = Purple,
                    onClick   = { navController.navigate(Screen.FitnessPlaceholder.route) }
                )
            }

            // ── Daily Nutrition card ──────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors   = CardDefaults.cardColors(containerColor = CardDark),
                shape    = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("🍽", fontSize = 16.sp)
                            Text("Daily Nutrition",
                                style      = MaterialTheme.typography.titleSmall,
                                color      = Color.White,
                                fontWeight = FontWeight.SemiBold)
                        }
                        Surface(onClick = { navController.navigate(Screen.WeeklySummary.route) },
                            color = Color.Transparent, shape = RoundedCornerShape(4.dp)) {
                            Text("View Details →",
                                style = MaterialTheme.typography.labelSmall, color = Teal,
                                modifier = Modifier.padding(4.dp))
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        NutritionMacro("Protein", state.proteinConsumedG, profile?.macros?.proteinG ?: 100, Orange, Modifier.weight(1f))
                        NutritionMacro("Carbs",   state.carbsConsumedG,   profile?.macros?.carbsG   ?: 180, Blue,   Modifier.weight(1f))
                        NutritionMacro("Fat",     state.fatConsumedG,     profile?.macros?.fatG     ?: 60,  Purple, Modifier.weight(1f))
                        NutritionMacro("Fibre",   state.fibreConsumedG,   profile?.macros?.fibreG   ?: 30,  Green,  Modifier.weight(1f))
                    }
                }
            }

            // ── Log Your Meal CTA ─────────────────────────────────────────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                colors    = CardDefaults.cardColors(
                    containerColor = Color.Transparent
                ),
                shape     = RoundedCornerShape(16.dp),
                onClick   = { navController.navigate(Screen.FoodLog.route) }
            ) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(listOf(Color(0xFF1B5E20), Color(0xFF2E7D32))),
                            RoundedCornerShape(16.dp)
                        )
                ) {
                    Row(
                        Modifier.padding(horizontal = 20.dp, vertical = 18.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.15f)) {
                                Text("📷", fontSize = 24.sp, modifier = Modifier.padding(12.dp))
                            }
                            Column {
                                Text("Log Your Meal",
                                    style      = MaterialTheme.typography.titleMedium,
                                    color      = Color.White,
                                    fontWeight = FontWeight.Bold)
                                Text("Take a photo for AI analysis",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.75f))
                            }
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Surface(shape = RoundedCornerShape(8.dp), color = Color.White.copy(alpha = 0.18f)) {
                                Text("✨ AI",
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    style    = MaterialTheme.typography.labelSmall,
                                    color    = Color.White)
                            }
                            Text("›", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // ── Your Challenge ─────────────────────────────────────────────
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🏆", fontSize = 16.sp)
                    Text("Your Challenge",
                        style      = MaterialTheme.typography.titleSmall,
                        color      = Color.White,
                        fontWeight = FontWeight.SemiBold)
                }
                Surface(onClick = { navController.navigate(Screen.Challenges.route) },
                    color = Color.Transparent, shape = RoundedCornerShape(4.dp)) {
                    Text("See All →",
                        style = MaterialTheme.typography.labelSmall, color = Teal,
                        modifier = Modifier.padding(4.dp))
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors   = CardDefaults.cardColors(containerColor = CardDark),
                shape    = RoundedCornerShape(16.dp)
            ) {
                Row(
                    Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            progress    = { 0f },
                            modifier    = Modifier.size(60.dp),
                            color       = Teal,
                            trackColor  = Color.White.copy(alpha = 0.1f),
                            strokeWidth = 5.dp
                        )
                        Text("0/7",
                            style      = MaterialTheme.typography.labelMedium,
                            color      = Color.White,
                            fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f)) {
                        Text("7-Day Hydration Challenge",
                            style      = MaterialTheme.typography.bodyMedium,
                            color      = Color.White,
                            fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(4.dp))
                        Text("Start today — drink 2.5L water daily",
                            style = MaterialTheme.typography.bodySmall, color = GoldStar)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun MetricCard(
    modifier : Modifier = Modifier,
    emoji    : String,
    value    : String,
    sub      : String,
    progress : Float,
    barColor : Color,
    onClick  : (() -> Unit)? = null
) {
    Card(
        modifier = modifier,
        colors   = CardDefaults.cardColors(containerColor = CardDark),
        shape    = RoundedCornerShape(16.dp),
        onClick  = onClick ?: {}
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(emoji, fontSize = 22.sp)
            Text(value,
                style      = MaterialTheme.typography.titleMedium,
                color      = Color.White,
                fontWeight = FontWeight.Bold)
            Text(sub,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.55f))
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
private fun NutritionMacro(
    label    : String,
    consumed : Int,
    target   : Int,
    color    : Color,
    modifier : Modifier = Modifier
) {
    Column(
        modifier              = modifier.padding(horizontal = 4.dp),
        horizontalAlignment   = Alignment.CenterHorizontally,
        verticalArrangement   = Arrangement.spacedBy(4.dp)
    ) {
        Text(label,
            style     = MaterialTheme.typography.labelSmall,
            color     = Color.White.copy(alpha = 0.6f),
            textAlign = TextAlign.Center)
        Text(
            buildAnnotatedString {
                withStyle(SpanStyle(color = Color.White, fontWeight = FontWeight.Bold)) {
                    append("$consumed")
                }
                withStyle(SpanStyle(color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)) {
                    append(" / $target g")
                }
            },
            style     = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center
        )
        LinearProgressIndicator(
            progress   = { if (target > 0) (consumed.toFloat() / target).coerceIn(0f, 1f) else 0f },
            modifier   = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)).height(5.dp),
            color      = color,
            trackColor = Color.White.copy(alpha = 0.08f)
        )
    }
}
