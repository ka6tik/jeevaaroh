package com.nivora.app.ui.health

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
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
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.nivora.app.data.db.entities.LabReportEntity
import com.nivora.app.navigation.Screen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val BgTop   = Color(0xFF0D1F2D)
private val BgBot   = Color(0xFF0A1628)
private val CardDark = Color(0xFF152231)
private val Green   = Color(0xFF4CAF50)
private val Teal    = Color(0xFF26C6A2)
private val NavBg   = Color(0xFF0E1C2B)
private val RedCrit = Color(0xFFEF5350)
private val OrangeH = Color(0xFFFF7043)
private val BlueL   = Color(0xFF42A5F5)
private val GoldN   = Color(0xFF66BB6A)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabReportScreen(
    viewModel: LabReportViewModel,
    navController: NavHostController
) {
    val ui      by viewModel.ui.collectAsState()
    val reports by viewModel.reports.collectAsState()

    var showUploadDialog by remember { mutableStateOf(false) }
    var pendingUri       by remember { mutableStateOf<Uri?>(null) }
    var reportName       by remember { mutableStateOf("") }
    var labName          by remember { mutableStateOf("") }
    var reportDate       by remember { mutableLongStateOf(System.currentTimeMillis()) }

    val filePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            pendingUri = uri
            reportName = ""
            labName = ""
            showUploadDialog = true
        }
    }

    Scaffold(
        containerColor = BgTop,
        topBar = {
            TopAppBar(
                title = {
                    Text("Health & Lab Reports",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { filePicker.launch("*/*") },
                containerColor = Green,
                shape = CircleShape
            ) {
                Icon(Icons.Outlined.Upload, contentDescription = "Upload report", tint = Color.White)
            }
        },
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
                        selected = screen == Screen.HealthPlaceholder,
                        onClick  = { if (screen != Screen.HealthPlaceholder) navController.navigate(screen.route) },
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
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop, BgBot)))
                .padding(padding)
        ) {
            if (ui.isProcessing) {
                Column(
                    Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(color = Teal, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.height(16.dp))
                    Text("Analysing report…", color = Color.White.copy(alpha = 0.7f))
                }
            } else if (reports.isEmpty()) {
                EmptyState(onUpload = { filePicker.launch("*/*") })
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        DisclaimerBanner()
                        Spacer(Modifier.height(4.dp))
                    }
                    items(reports, key = { it.id }) { report ->
                        ReportCard(
                            report    = report,
                            onClick   = {
                                viewModel.selectReport(report.id)
                                navController.navigate(Screen.LabDetail.createRoute(report.id))
                            },
                            onDelete  = { viewModel.deleteReport(report.id) }
                        )
                    }
                }
            }

            // Error snackbar
            ui.errorMessage?.let { msg ->
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF5C1A1A)
                ) {
                    Row(
                        Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(msg, color = Color.White, modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodySmall)
                        TextButton(onClick = { viewModel.clearError() }) {
                            Text("Dismiss", color = RedCrit)
                        }
                    }
                }
            }
        }
    }

    // Upload dialog
    if (showUploadDialog) {
        AlertDialog(
            onDismissRequest = { showUploadDialog = false },
            containerColor   = CardDark,
            title = { Text("Add Lab Report", color = Color.White) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value         = reportName,
                        onValueChange = { reportName = it },
                        label         = { Text("Report name (e.g. CBC Jan 2027)", color = Color.White.copy(alpha = 0.6f)) },
                        singleLine    = true
                    )
                    OutlinedTextField(
                        value         = labName,
                        onValueChange = { labName = it },
                        label         = { Text("Lab / Hospital name", color = Color.White.copy(alpha = 0.6f)) },
                        singleLine    = true
                    )
                    Text(
                        "The file is stored privately on this device and never uploaded to any server.",
                        style = MaterialTheme.typography.labelSmall,
                        color = Teal.copy(alpha = 0.8f)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showUploadDialog = false
                        pendingUri?.let { uri ->
                            viewModel.importReport(uri, reportName, labName, reportDate)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Green)
                ) { Text("Import & Analyse") }
            },
            dismissButton = {
                TextButton(onClick = { showUploadDialog = false }) {
                    Text("Cancel", color = Color.White.copy(alpha = 0.6f))
                }
            }
        )
    }
}

@Composable
private fun ReportCard(
    report: LabReportEntity,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val fmt = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = CardDark),
        shape    = RoundedCornerShape(16.dp),
        onClick  = onClick
    ) {
        Row(
            Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Surface(shape = CircleShape, color = Teal.copy(alpha = 0.15f)) {
                Icon(Icons.Outlined.Description, contentDescription = null,
                    tint = Teal, modifier = Modifier.padding(10.dp).size(24.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(report.reportName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White, fontWeight = FontWeight.SemiBold)
                Text(report.labName,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.55f))
                Text(fmt.format(Date(report.reportDateMs)),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.4f))
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Outlined.Delete, contentDescription = "Delete",
                    tint = Color.White.copy(alpha = 0.4f))
            }
        }
    }
}

@Composable
private fun EmptyState(onUpload: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🧪", fontSize = 56.sp)
        Spacer(Modifier.height(16.dp))
        Text("No lab reports yet",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Upload a PDF or photo of your lab report to see your key biomarkers explained in plain language.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.6f),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onUpload,
            colors  = ButtonDefaults.buttonColors(containerColor = Green),
            shape   = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Outlined.Add, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Upload Report")
        }
        Spacer(Modifier.height(24.dp))
        DisclaimerBanner()
    }
}

@Composable
private fun DisclaimerBanner() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFF1A2A1A)
    ) {
        Text(
            "ℹ️  Values shown are informational only. This app does not diagnose any condition. Always discuss your results with your doctor.",
            modifier = Modifier.padding(12.dp),
            style    = MaterialTheme.typography.labelSmall,
            color    = Green.copy(alpha = 0.85f)
        )
    }
}
