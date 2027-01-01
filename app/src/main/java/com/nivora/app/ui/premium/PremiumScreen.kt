package com.nivora.app.ui.premium

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BgTop  = Color(0xFF0D1F2D)
private val BgBot  = Color(0xFF0A1628)
private val Gold   = Color(0xFFFFD700)
private val Green  = Color(0xFF4CAF50)
private val Teal   = Color(0xFF26C6A2)
private val Card   = Color(0xFF152231)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PremiumScreen(onBack: () -> Unit) {
    Scaffold(
        containerColor = BgTop,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, "Back", tint = Color.White)
                    }
                },
                title = { Text("JEEVAAROH Pro", color = Gold, fontWeight = FontWeight.Black) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop, BgBot)))
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(8.dp))

            // Hero
            Text("⭐", fontSize = 52.sp)
            Spacer(Modifier.height(8.dp))
            Text("Unlock Your Full Health Journey",
                style     = MaterialTheme.typography.headlineSmall,
                color     = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text("Everything you need to transform your health",
                style     = MaterialTheme.typography.bodyMedium,
                color     = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center)

            Spacer(Modifier.height(24.dp))

            // Feature list
            val features = listOf(
                "🤖 AI Food Photo Analysis (unlimited scans)",
                "🧪 Lab Report OCR + full biomarker analysis",
                "📊 Weekly AI Health Summary & insights",
                "🏆 Premium challenges & exclusive badges",
                "👨‍⚕️ Doctor directory with online consultation",
                "🔄 Multi-device sync & cloud backup",
                "📁 Unlimited family profiles",
                "💬 Priority support"
            )
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Card
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    features.forEach { feature ->
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(shape = RoundedCornerShape(8.dp), color = Green.copy(alpha = 0.18f)) {
                                Icon(Icons.Outlined.Check, contentDescription = null,
                                    tint = Green,
                                    modifier = Modifier.padding(4.dp).size(16.dp))
                            }
                            Text(feature, style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f))
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Pricing plans
            Text("Choose Your Plan",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PlanCard(
                    modifier   = Modifier.weight(1f),
                    title      = "Monthly",
                    price      = "₹299",
                    period     = "/ month",
                    highlight  = false,
                    onSelect   = { /* TODO M5-server: launch Play Billing flow */ }
                )
                PlanCard(
                    modifier   = Modifier.weight(1f),
                    title      = "Annual",
                    price      = "₹1,999",
                    period     = "/ year",
                    badge      = "Save 44%",
                    highlight  = true,
                    onSelect   = { /* TODO M5-server: launch Play Billing flow */ }
                )
            }

            Spacer(Modifier.height(16.dp))

            // Free trial CTA
            Button(
                onClick = { /* TODO M5-server: start 14-day trial */ },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Gold),
                shape    = RoundedCornerShape(14.dp)
            ) {
                Text("Start 14-Day Free Trial",
                    color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(Modifier.height(8.dp))
            Text("No charge until trial ends. Cancel any time.",
                style     = MaterialTheme.typography.labelSmall,
                color     = Color.White.copy(alpha = 0.4f),
                textAlign = TextAlign.Center)

            Spacer(Modifier.height(16.dp))
            Text(
                "Subscription is managed through Google Play. Prices include applicable taxes. " +
                "Subscription status is verified server-side — client-side status is never trusted alone.",
                style     = MaterialTheme.typography.labelSmall,
                color     = Color.White.copy(alpha = 0.3f),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PlanCard(
    modifier: Modifier,
    title: String,
    price: String,
    period: String,
    badge: String? = null,
    highlight: Boolean,
    onSelect: () -> Unit
) {
    val borderColor = if (highlight) Gold else Color.White.copy(alpha = 0.15f)
    Box(modifier) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = if (highlight) 2.dp else 1.dp, color = borderColor, shape = RoundedCornerShape(16.dp)),
            shape    = RoundedCornerShape(16.dp),
            color    = if (highlight) Color(0xFF1A2A1A) else Card,
            onClick  = onSelect
        ) {
            Column(
                Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(title, style = MaterialTheme.typography.labelMedium,
                    color = if (highlight) Gold else Color.White.copy(alpha = 0.6f))
                Text(price, style = MaterialTheme.typography.titleLarge,
                    color = Color.White, fontWeight = FontWeight.Black)
                Text(period, style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.5f))
            }
        }
        badge?.let {
            Surface(
                modifier = Modifier.align(Alignment.TopEnd).padding(top = (-8).dp, end = 8.dp),
                shape    = RoundedCornerShape(8.dp),
                color    = Gold
            ) {
                Text(it, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}
