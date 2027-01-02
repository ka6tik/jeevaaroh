package com.nivora.app.ui.challenges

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
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nivora.app.data.db.entities.BadgeEntity
import com.nivora.app.data.db.entities.ChallengeEntity

private val BgTop3  = Color(0xFF0D1F2D)
private val BgBot3  = Color(0xFF0A1628)
private val Card3   = Color(0xFF152231)
private val Green3  = Color(0xFF4CAF50)
private val Teal3   = Color(0xFF26C6A2)
private val Gold3   = Color(0xFFFFD700)
private val Purple3 = Color(0xFFAB47BC)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChallengesScreen(
    viewModel: ChallengesViewModel,
    onBack: () -> Unit
) {
    val active    by viewModel.activeChallenges.collectAsState()
    val completed by viewModel.completedChallenges.collectAsState()
    val badges    by viewModel.badges.collectAsState()
    val sugarAvoided by viewModel.sugarDetoxAvoided.collectAsState()

    var tab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = BgTop3,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, "Back", tint = Color.White)
                    }
                },
                title = {
                    Text("Challenges & Badges",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop3)
            )
        }
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop3, BgBot3)))
                .padding(padding)
        ) {
            Column {
                TabRow(
                    selectedTabIndex = tab,
                    containerColor   = BgTop3,
                    contentColor     = Color.White,
                    indicator        = { tabs ->
                        Box(
                            Modifier.tabIndicatorOffset(tabs[tab])
                                .height(2.dp)
                                .background(Gold3, RoundedCornerShape(1.dp))
                        )
                    }
                ) {
                    listOf("Active (${active.size})", "Completed", "Badges (${badges.size})")
                        .forEachIndexed { i, label ->
                            Tab(selected = tab == i, onClick = { tab = i },
                                text = { Text(label, fontSize = 12.sp) })
                        }
                }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (tab) {
                        0 -> {
                            if (active.isEmpty()) {
                                item { EmptyStateText("No active challenges. Check back soon!") }
                            } else {
                                items(active, key = { it.id }) { c ->
                                    ChallengeCard(
                                        c = c,
                                        onComplete = { viewModel.completeChallenge(c) },
                                        sugarAvoided = if (c.id == "ch_no_sugar_3") sugarAvoided else null,
                                        onToggleSugarItem = { viewModel.toggleSugarDetoxItem(it) }
                                    )
                                }
                            }
                        }
                        1 -> {
                            if (completed.isEmpty()) {
                                item { EmptyStateText("Complete a challenge to see it here.") }
                            } else {
                                items(completed, key = { it.id }) { c ->
                                    ChallengeCard(c, done = true, onComplete = {})
                                }
                            }
                        }
                        2 -> {
                            if (badges.isEmpty()) {
                                item { EmptyStateText("Complete challenges to earn badges!") }
                            } else {
                                items(badges, key = { it.id }) { b ->
                                    BadgeCard(b)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChallengeCard(
    c: ChallengeEntity,
    done: Boolean = false,
    onComplete: () -> Unit,
    sugarAvoided: Set<String>? = null,
    onToggleSugarItem: (String) -> Unit = {}
) {
    val progress = (c.currentProgress / c.targetValue).coerceIn(0.0, 1.0).toFloat()
    val barColor = when (c.type) {
        "HYDRATION" -> Teal3
        "STEPS"     -> Green3
        "CALORIES"  -> Color(0xFFFF7043)
        "STREAK"    -> Gold3
        else        -> Purple3
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = Card3),
        shape    = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top) {
                Column(Modifier.weight(1f)) {
                    Text(c.title, style = MaterialTheme.typography.bodyMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
                    Text(c.description, style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.6f))
                }
                if (done) {
                    Surface(shape = RoundedCornerShape(8.dp), color = Green3.copy(alpha = 0.18f)) {
                        Text("✓ Done", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall, color = Green3)
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()) {
                Text("${c.currentProgress.toInt()} / ${c.targetValue.toInt()} ${c.unit}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.55f))
                Text("${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = barColor, fontWeight = FontWeight.Bold)
            }
            LinearProgressIndicator(
                progress   = { progress },
                modifier   = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)),
                color      = barColor,
                trackColor = Color.White.copy(alpha = 0.08f)
            )
            if (!done && progress >= 1f) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape    = RoundedCornerShape(10.dp),
                    color    = Gold3.copy(alpha = 0.18f),
                    onClick  = onComplete
                ) {
                    Text("🎉 Claim your badge!",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = Gold3, fontWeight = FontWeight.Bold)
                }
            }
            // Sugar detox item checklist
            if (sugarAvoided != null && !done) {
                val items = listOf("Sugar", "Salt", "Maida", "Packed foods")
                Spacer(Modifier.height(4.dp))
                Text("Today I avoided:", style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.6f))
                Spacer(Modifier.height(4.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items.forEach { item ->
                        val checked = item in sugarAvoided
                        Surface(
                            onClick = { onToggleSugarItem(item) },
                            shape = RoundedCornerShape(20.dp),
                            color = if (checked) Teal3.copy(alpha = 0.18f) else Color.White.copy(alpha = 0.06f)
                        ) {
                            Row(
                                Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    if (checked) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp),
                                    tint = if (checked) Teal3 else Color.White.copy(alpha = 0.4f)
                                )
                                Text(item, style = MaterialTheme.typography.labelSmall,
                                    color = if (checked) Teal3 else Color.White.copy(alpha = 0.6f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgeCard(b: BadgeEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = Card3),
        shape    = RoundedCornerShape(16.dp)
    ) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text(b.iconEmoji, fontSize = 36.sp)
            Column(Modifier.weight(1f)) {
                Text(b.name, style = MaterialTheme.typography.bodyMedium,
                    color = Color.White, fontWeight = FontWeight.Bold)
                Text(b.description, style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.6f))
            }
            Surface(shape = RoundedCornerShape(8.dp), color = Gold3.copy(alpha = 0.15f)) {
                Text(b.category, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall, color = Gold3)
            }
        }
    }
}

@Composable
private fun EmptyStateText(msg: String) {
    Text(msg, style = MaterialTheme.typography.bodySmall,
        color = Color.White.copy(alpha = 0.4f),
        modifier = Modifier.padding(16.dp))
}
