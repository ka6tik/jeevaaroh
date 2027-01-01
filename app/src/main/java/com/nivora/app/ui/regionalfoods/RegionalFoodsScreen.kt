package com.nivora.app.ui.regionalfoods

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

private val BgTop    = Color(0xFF0D1F2D)
private val BgBottom = Color(0xFF0A1628)
private val CardDark = Color(0xFF152231)
private val Teal     = Color(0xFF26C6A2)

data class RegionalFood(
    val name: String,
    val region: String,
    val calories: Int,
    val protein: Float,
    val carbs: Float,
    val fat: Float,
    val benefit: String,
    val tags: List<String>
)

private val REGIONS = listOf("All", "North", "South", "East", "West", "Central")

private val FOODS = listOf(
    RegionalFood("Dal Makhani",    "North",   198, 9.5f, 22f, 7f,  "High protein, gut-friendly",  listOf("Protein", "Iron")),
    RegionalFood("Rajma Chawal",   "North",   310, 14f,  52f, 4f,  "High-fibre, energising",       listOf("Protein", "Fibre")),
    RegionalFood("Makki di Roti",  "North",   180, 5f,   36f, 3f,  "Gluten-free, B-vitamins",      listOf("Gluten-free")),
    RegionalFood("Idli Sambar",    "South",   155, 6f,   28f, 2f,  "Low-cal, probiotic",           listOf("Probiotic", "Low-cal")),
    RegionalFood("Pesarattu",      "South",   140, 9f,   22f, 2f,  "Moong dal — high protein",     listOf("Protein", "Breakfast")),
    RegionalFood("Avial",          "South",   120, 3f,   14f, 5f,  "Multi-veggie micronutrients",  listOf("Veg", "Vitamins")),
    RegionalFood("Rasam",          "South",    40, 1.5f,  6f, 1f,  "Digestive, anti-cold",         listOf("Digestive")),
    RegionalFood("Machher Jhol",   "East",    220, 22f,  8f,  10f, "Omega-3, B12, selenium",       listOf("Omega-3", "Protein")),
    RegionalFood("Litti Chokha",   "East",    280, 9f,   46f, 6f,  "Baked, low-fat vs fried",      listOf("Low-fat")),
    RegionalFood("Chhena Poda",    "East",    240, 12f,  28f, 8f,  "Calcium-rich paneer dessert",  listOf("Calcium")),
    RegionalFood("Dhokla",         "West",     90, 4.5f, 14f, 2f,  "Fermented, probiotic",         listOf("Probiotic", "Low-cal")),
    RegionalFood("Thepla",         "West",    145, 4f,   22f, 5f,  "Travel-friendly, fibre-rich",  listOf("Fibre")),
    RegionalFood("Undhiyu",        "West",    180, 6f,   20f, 8f,  "Winter veggie medley, antioxidants", listOf("Antioxidant")),
    RegionalFood("Poha",           "Central", 130, 3f,   25f, 3f,  "Light, iron-fortified",        listOf("Iron", "Breakfast")),
    RegionalFood("Bhutte ka Kees", "Central", 175, 4f,   30f, 5f,  "Corn — fibre & eye health",    listOf("Fibre", "Lutein")),
    RegionalFood("Ragi Mudde",     "South",   215, 7f,   44f, 1.5f,"Calcium, gluten-free",         listOf("Calcium", "Gluten-free")),
    RegionalFood("Methi Thepla",   "West",    155, 5f,   24f, 5f,  "Fenugreek — blood sugar support", listOf("Diabetic-friendly")),
    RegionalFood("Chana Masala",   "North",   230, 12f,  35f, 5f,  "High protein + iron",          listOf("Protein", "Iron")),
    RegionalFood("Kadhi Pakora",   "North",   190, 6f,   18f, 10f, "Probiotic yoghurt base",       listOf("Probiotic")),
    RegionalFood("Puran Poli",     "West",    280, 6f,   52f, 5f,  "Dal-stuffed — protein + carbs",listOf("Energy")),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionalFoodsScreen(navController: NavHostController) {
    var selectedRegion by remember { mutableStateOf("All") }
    var expandedFood by remember { mutableStateOf<String?>(null) }

    val displayed = remember(selectedRegion) {
        if (selectedRegion == "All") FOODS else FOODS.filter { it.region == selectedRegion }
    }

    Scaffold(
        containerColor = BgTop,
        topBar = {
            TopAppBar(
                title = { Text("Regional Indian Foods", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BgTop)
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
                .padding(padding)
        ) {
            // Region filter chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(REGIONS) { region ->
                    FilterChip(
                        selected = selectedRegion == region,
                        onClick  = { selectedRegion = region },
                        label    = { Text(region) },
                        colors   = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Teal,
                            selectedLabelColor     = Color.Black
                        )
                    )
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(displayed, key = { it.name }) { food ->
                    FoodCard(food, expanded = expandedFood == food.name) {
                        expandedFood = if (expandedFood == food.name) null else food.name
                    }
                }
                item { Spacer(Modifier.height(24.dp)) }
            }
        }
    }
}

@Composable
private fun FoodCard(food: RegionalFood, expanded: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = CardDark),
        shape  = RoundedCornerShape(14.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(food.name, style = MaterialTheme.typography.titleSmall,
                        color = Color.White, fontWeight = FontWeight.Bold)
                    Text(food.region, style = MaterialTheme.typography.labelSmall,
                        color = Teal)
                }
                Text("${food.calories} kcal", fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.6f))
            }

            if (expanded) {
                Spacer(Modifier.height(10.dp))
                Divider(color = Color.White.copy(alpha = 0.1f))
                Spacer(Modifier.height(10.dp))

                // Macros row
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    MacroChip("P", "${food.protein}g", Color(0xFF4CAF50))
                    MacroChip("C", "${food.carbs}g",   Color(0xFF2196F3))
                    MacroChip("F", "${food.fat}g",     Color(0xFFFF9800))
                }

                Spacer(Modifier.height(10.dp))
                Text(food.benefit, style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f))

                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    food.tags.forEach { tag ->
                        AssistChip(
                            onClick = {},
                            label   = { Text(tag, fontSize = 11.sp) },
                            colors  = AssistChipDefaults.assistChipColors(
                                containerColor = Teal.copy(alpha = 0.15f),
                                labelColor     = Teal
                            ),
                            border = AssistChipDefaults.assistChipBorder(false)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MacroChip(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 10.sp, color = color, fontWeight = FontWeight.Bold)
        Text(value, fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}
