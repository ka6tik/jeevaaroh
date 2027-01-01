package com.nivora.app.ui.feedback

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController

private val BgTop    = Color(0xFF0D1F2D)
private val BgBottom = Color(0xFF0A1628)
private val CardDark = Color(0xFF152231)
private val Teal     = Color(0xFF26C6A2)

private val CATEGORIES = listOf("General", "Bug Report", "Feature Request", "Food Database", "UI/UX", "Performance")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FeedbackScreen(
    navController: NavHostController,
    viewModel: FeedbackViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        containerColor = BgTop,
        topBar = {
            TopAppBar(
                title = { Text("Send Feedback", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop)
            )
        }
    ) { padding ->
        if (state.submitted) {
            // Success state
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(Icons.Filled.CheckCircle, null, tint = Teal,
                        modifier = Modifier.size(72.dp))
                    Text("Thank you!", style = MaterialTheme.typography.headlineMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Your feedback has been saved.\nWe'll use it to improve JEEVAAROH.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.7f))
                    Button(
                        onClick = { navController.popBackStack() },
                        colors = ButtonDefaults.buttonColors(containerColor = Teal)
                    ) { Text("Back to Settings", color = Color.Black, fontWeight = FontWeight.Bold) }
                }
            }
        } else {
            Column(
                Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Help us improve JEEVAAROH",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.8f))

                // Category chips
                Text("Category", style = MaterialTheme.typography.labelMedium,
                    color = Teal, fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CATEGORIES.forEach { cat ->
                        FilterChip(
                            selected = state.category == cat,
                            onClick  = { viewModel.setCategory(cat) },
                            label    = { Text(cat) },
                            colors   = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Teal,
                                selectedLabelColor     = Color.Black
                            )
                        )
                    }
                }

                // Message field
                Text("Your Feedback", style = MaterialTheme.typography.labelMedium,
                    color = Teal, fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = state.message,
                    onValueChange = viewModel::setMessage,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    placeholder = { Text("Tell us what you think, what's missing, or what we got wrong...",
                        color = Color.White.copy(alpha = 0.4f)) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = Teal,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedTextColor     = Color.White,
                        unfocusedTextColor   = Color.White,
                        cursorColor          = Teal,
                        focusedContainerColor   = CardDark,
                        unfocusedContainerColor = CardDark
                    ),
                    shape = RoundedCornerShape(12.dp),
                    maxLines = 8
                )

                state.error?.let { err ->
                    Text(err, color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall)
                }

                Button(
                    onClick  = viewModel::submit,
                    modifier = Modifier.fillMaxWidth(),
                    colors   = ButtonDefaults.buttonColors(containerColor = Teal),
                    shape    = RoundedCornerShape(12.dp)
                ) {
                    Text("Submit Feedback", color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 4.dp))
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
