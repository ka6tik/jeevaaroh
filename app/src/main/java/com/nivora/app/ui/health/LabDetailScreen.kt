package com.nivora.app.ui.health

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nivora.app.data.db.entities.LabBiomarkerEntity

private val BgTop2    = Color(0xFF0D1F2D)
private val BgBot2    = Color(0xFF0A1628)
private val CardDark2 = Color(0xFF152231)
private val Green2    = Color(0xFF4CAF50)
private val Teal2     = Color(0xFF26C6A2)
private val RedCrit2  = Color(0xFFEF5350)
private val OrangeH2  = Color(0xFFFF7043)
private val BlueL2    = Color(0xFF42A5F5)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabDetailScreen(
    reportId: String,
    viewModel: LabReportViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(reportId) { viewModel.selectReport(reportId) }

    val reports   by viewModel.reports.collectAsState()
    val biomarkers by viewModel.biomarkers.collectAsState()
    val report    = reports.find { it.id == reportId }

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
                    Text(report?.reportName ?: "Lab Report",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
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
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Report meta
                report?.let { r ->
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors   = CardDefaults.cardColors(containerColor = CardDark2),
                            shape    = RoundedCornerShape(16.dp)
                        ) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(r.reportName, style = MaterialTheme.typography.titleSmall,
                                    color = Color.White, fontWeight = FontWeight.Bold)
                                Text(r.labName, style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.6f))
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    "ℹ️  Values shown are informational only. This app does not diagnose any condition. Always discuss your results with your doctor.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Green2.copy(alpha = 0.8f)
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                    }
                }

                if (biomarkers.isEmpty()) {
                    item {
                        Column(
                            Modifier.fillMaxWidth().padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🔬", fontSize = 40.sp)
                            Spacer(Modifier.height(12.dp))
                            Text("No biomarkers detected",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.6f))
                            Spacer(Modifier.height(8.dp))
                            Text("The parser did not find recognisable values in this report. Real OCR will improve detection in a future update.",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.4f),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        }
                    }
                } else {
                    item {
                        // Summary chips
                        val critCount   = biomarkers.count { it.status.startsWith("CRITICAL") }
                        val abnormCount = biomarkers.count { it.status == "LOW" || it.status == "HIGH" }
                        val normCount   = biomarkers.count { it.status == "NORMAL" }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            SummaryChip("$normCount Normal",   Green2)
                            SummaryChip("$abnormCount Abnormal", OrangeH2)
                            if (critCount > 0) SummaryChip("$critCount Critical", RedCrit2)
                        }
                        Spacer(Modifier.height(4.dp))
                    }
                    items(biomarkers, key = { it.id }) { b ->
                        BiomarkerCard(b)
                    }
                }
            }
        }
    }
}

@Composable
private fun BiomarkerCard(b: LabBiomarkerEntity) {
    val (statusColor, statusLabel) = when (b.status) {
        "CRITICAL_LOW"  -> RedCrit2  to "Critical Low"
        "CRITICAL_HIGH" -> RedCrit2  to "Critical High"
        "LOW"           -> BlueL2    to "Low"
        "HIGH"          -> OrangeH2  to "High"
        else            -> Green2    to "Normal"
    }

    val progress = when {
        b.refLow != null && b.refHigh != null -> {
            val range = b.refHigh - b.refLow
            if (range > 0) ((b.value - b.refLow) / range).toFloat().coerceIn(-0.1f, 1.5f) else 0.5f
        }
        else -> 0.5f
    }
    val barProgress = progress.coerceIn(0f, 1f)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = CardDark2),
        shape    = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(b.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White, fontWeight = FontWeight.SemiBold)
                Surface(shape = RoundedCornerShape(8.dp), color = statusColor.copy(alpha = 0.18f)) {
                    Text(statusLabel,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style    = MaterialTheme.typography.labelSmall,
                        color    = statusColor,
                        fontWeight = FontWeight.Bold)
                }
            }

            Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("%.2f".format(b.value),
                    fontSize   = 22.sp,
                    color      = Color.White,
                    fontWeight = FontWeight.Bold)
                Text(b.unit, style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.55f))
                if (b.refLow != null && b.refHigh != null) {
                    Spacer(Modifier.width(8.dp))
                    Text("ref: ${b.refLow}–${b.refHigh} ${b.unit}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.4f))
                }
            }

            // Progress bar — position of value within ref range
            if (b.refLow != null && b.refHigh != null) {
                LinearProgressIndicator(
                    progress   = { barProgress },
                    modifier   = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)),
                    color      = statusColor,
                    trackColor = Color.White.copy(alpha = 0.08f)
                )
            }

            // Plain-language interpretation
            Surface(shape = RoundedCornerShape(8.dp), color = Color.White.copy(alpha = 0.05f)) {
                Text(
                    b.interpretation,
                    modifier = Modifier.padding(10.dp),
                    style    = MaterialTheme.typography.bodySmall,
                    color    = Color.White.copy(alpha = 0.75f)
                )
            }
        }
    }
}

@Composable
private fun SummaryChip(label: String, color: Color) {
    Surface(shape = RoundedCornerShape(20.dp), color = color.copy(alpha = 0.18f)) {
        Text(label,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            style    = MaterialTheme.typography.labelSmall,
            color    = color,
            fontWeight = FontWeight.SemiBold)
    }
}
