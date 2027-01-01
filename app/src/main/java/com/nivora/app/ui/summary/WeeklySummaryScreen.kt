package com.nivora.app.ui.summary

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BgTop2 = Color(0xFF0D1F2D)
private val BgBot2 = Color(0xFF0A1628)
private val Card2  = Color(0xFF152231)
private val Green2 = Color(0xFF4CAF50)
private val Teal2  = Color(0xFF26C6A2)
private val Gold2  = Color(0xFFFFD700)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklySummaryScreen(
    viewModel: WeeklySummaryViewModel,
    onBack: () -> Unit,
    onUpgrade: () -> Unit
) {
    val summary   by viewModel.summary.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        containerColor = BgTop2,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, "Back", tint = Color.White)
                    }
                },
                title = {
                    Column {
                        Text("Weekly Summary", color = Color.White,
                            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        summary?.let {
                            Text(it.weekLabel, color = Color.White.copy(alpha = 0.5f),
                                style = MaterialTheme.typography.labelSmall)
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.loadSummary() }) {
                        Icon(Icons.Outlined.Refresh, "Refresh", tint = Color.White.copy(alpha = 0.6f))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop2)
            )
        }
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop2, BgBot2)))
                .padding(padding)
        ) {
            if (isLoading) {
                Column(Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {
                    CircularProgressIndicator(color = Teal2, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.height(12.dp))
                    Text("Generating your summary…", color = Color.White.copy(alpha = 0.6f))
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    summary?.let { s ->
                        // Top insight hero
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors   = CardDefaults.cardColors(containerColor = Color(0xFF0E2318)),
                                shape    = RoundedCornerShape(18.dp)
                            ) {
                                Column(Modifier.padding(18.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        Text("✨", fontSize = 20.sp)
                                        Text("This Week's Insight",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = Gold2, fontWeight = FontWeight.Bold)
                                    }
                                    Text(s.topInsight,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.White)
                                }
                            }
                        }

                        // Stats row
                        item {
                            Row(Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                MiniStatCard("🔥", "Avg Cal", "${s.avgCalories} kcal", Modifier.weight(1f))
                                MiniStatCard("💪", "Avg Protein", "${s.avgProteinG} g", Modifier.weight(1f))
                                MiniStatCard("💧", "Avg Water",
                                    "%.1f L".format(s.avgWaterMl / 1000.0), Modifier.weight(1f))
                            }
                        }

                        // Nutrition insights
                        item {
                            SectionHeader("📊 Nutrition Insights")
                        }
                        items(s.nutritionInsights) { insight ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors   = CardDefaults.cardColors(containerColor = Card2),
                                shape    = RoundedCornerShape(12.dp)
                            ) {
                                Row(Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top) {
                                    Text("•", color = Teal2, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                    Text(insight, style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.85f))
                                }
                            }
                        }

                        // Action items
                        item {
                            SectionHeader("✅ Action Items")
                        }
                        items(s.actionItems.ifEmpty { listOf("Keep logging to get personalised action items!") }) { action ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape    = RoundedCornerShape(12.dp),
                                color    = Green2.copy(alpha = 0.08f)
                            ) {
                                Row(Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top) {
                                    Text("→", color = Green2, fontWeight = FontWeight.Bold)
                                    Text(action, style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.85f))
                                }
                            }
                        }

                        // Premium upsell
                        item {
                            Spacer(Modifier.height(4.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFF1A1A0A)
                            ) {
                                Column(Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("⭐ Upgrade to JEEVAAROH Pro",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Gold2, fontWeight = FontWeight.Bold)
                                    Text("Get deeper AI-powered insights, lab report analysis, and unlimited doctor directory access.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.6f),
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                                    Button(
                                        onClick = onUpgrade,
                                        colors  = ButtonDefaults.buttonColors(containerColor = Gold2),
                                        shape   = RoundedCornerShape(10.dp)
                                    ) {
                                        Text("View Plans", color = Color.Black,
                                            fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MiniStatCard(emoji: String, label: String, value: String, modifier: Modifier) {
    Card(modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Card2),
        shape  = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(emoji, fontSize = 20.sp)
            Text(value, style = MaterialTheme.typography.labelMedium,
                color = Color.White, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.5f))
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(title, style = MaterialTheme.typography.titleSmall,
        color = Color.White, fontWeight = FontWeight.SemiBold)
}
