package com.nivora.app.ui.doctors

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.VideoCameraFront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.nivora.app.data.db.entities.DoctorEntity

private val BgTop4  = Color(0xFF0D1F2D)
private val BgBot4  = Color(0xFF0A1628)
private val Card4   = Color(0xFF152231)
private val Green4  = Color(0xFF4CAF50)
private val Teal4   = Color(0xFF26C6A2)
private val Gold4   = Color(0xFFFFD700)
private val TextSub = Color(0xFF90A4AE)

private val CITIES = listOf("All", "Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad",
    "Ahmedabad", "Jaipur", "Thiruvananthapuram")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorDirectoryScreen(
    viewModel: DoctorViewModel,
    onBack: () -> Unit
) {
    val doctors   by viewModel.doctors.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    val city      by viewModel.cityFilter.collectAsState()

    var tab by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }

    Scaffold(
        containerColor = BgTop4,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, "Back", tint = Color.White)
                    }
                },
                title = {
                    Text("Find a Doctor", style = MaterialTheme.typography.titleMedium,
                        color = Color.White, fontWeight = FontWeight.Bold)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop4)
            )
        }
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop4, BgBot4)))
                .padding(padding)
        ) {
            Column {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search specialty, name…", color = TextSub) },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = Teal4,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.12f),
                        focusedTextColor     = Color.White,
                        unfocusedTextColor   = Color.White,
                        cursorColor          = Teal4
                    ),
                    singleLine = true
                )
                LazyRow(
                    contentPadding        = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier              = Modifier.padding(bottom = 4.dp)
                ) {
                    items(CITIES) { c ->
                        val selected = (c == "All" && city.isEmpty()) || c == city
                        Surface(
                            onClick = { viewModel.setCity(if (c == "All") "" else c) },
                            shape   = RoundedCornerShape(50),
                            color   = if (selected) Teal4 else Card4
                        ) {
                            Text(c,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                style    = MaterialTheme.typography.labelMedium,
                                color    = if (selected) Color.Black else Color.White.copy(alpha = 0.7f),
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
                        }
                    }
                }
                TabRow(
                    selectedTabIndex = tab,
                    containerColor   = BgTop4,
                    contentColor     = Color.White
                ) {
                    Tab(selected = tab == 0, onClick = { tab = 0 },
                        text = { Text("All Doctors") })
                    Tab(selected = tab == 1, onClick = { tab = 1 },
                        text = { Text("Favourites (${favorites.size})") })
                }
                val displayList = when (tab) {
                    1 -> favorites
                    else -> if (query.isBlank()) doctors
                    else doctors.filter { d ->
                        d.name.contains(query, true) || d.specialty.contains(query, true)
                    }
                }
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (displayList.isEmpty()) {
                        item {
                            Text("No doctors found.", color = TextSub,
                                modifier = Modifier.padding(16.dp))
                        }
                    } else {
                        items(displayList, key = { it.id }) { d ->
                            DoctorCard(d, onFav = { viewModel.toggleFavorite(d) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DoctorCard(d: DoctorEntity, onFav: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(containerColor = Card4),
        shape    = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)) {
                    Box(
                        Modifier.size(48.dp).background(Teal4.copy(alpha = 0.18f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👨‍⚕️", fontSize = 22.sp)
                    }
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(d.name, style = MaterialTheme.typography.bodyMedium,
                                color = Color.White, fontWeight = FontWeight.Bold)
                            if (d.isVerified) {
                                Text("✓", fontSize = 12.sp, color = Green4)
                            }
                        }
                        Text(d.specialty, style = MaterialTheme.typography.bodySmall,
                            color = Teal4)
                        Text("${d.clinicName} · ${d.city}",
                            style = MaterialTheme.typography.labelSmall, color = TextSub)
                    }
                }
                IconButton(onClick = onFav, modifier = Modifier.size(32.dp)) {
                    Icon(
                        if (d.isFavorite) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favourite",
                        tint = if (d.isFavorite) Color.Red else TextSub
                    )
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Outlined.Star, contentDescription = null,
                        tint = Gold4, modifier = Modifier.size(14.dp))
                    Text("${d.rating}", style = MaterialTheme.typography.labelMedium,
                        color = Gold4, fontWeight = FontWeight.Bold)
                    Text("(${d.reviewCount})", style = MaterialTheme.typography.labelSmall,
                        color = TextSub)
                }
                Text("₹${d.consultationFee} consult",
                    style = MaterialTheme.typography.labelSmall, color = TextSub)
                if (d.availableOnline) {
                    Surface(shape = RoundedCornerShape(6.dp), color = Green4.copy(alpha = 0.15f)) {
                        Row(
                            Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Outlined.VideoCameraFront, null,
                                tint = Green4, modifier = Modifier.size(12.dp))
                            Text("Online", style = MaterialTheme.typography.labelSmall, color = Green4)
                        }
                    }
                }
            }
            Text("Languages: ${d.languages}",
                style = MaterialTheme.typography.labelSmall, color = TextSub)
        }
    }
}
