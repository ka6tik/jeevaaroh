package com.nivora.app.ui.food

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DetectedFood(
    val name: String,
    val confidence: Float,
    val estimatedWeightG: Float,
    val caloriesKcal: Float,
    val proteinG: Float,
    val carbsG: Float,
    val fatG: Float
)

data class ScanUiState(
    val isAnalyzing: Boolean = false,
    val detectedFoods: List<DetectedFood> = emptyList(),
    val error: String? = null,
    val isPremiumGated: Boolean = false
)

/**
 * M5 FoodScanViewModel — enhanced stub with realistic Indian meal detection.
 * Backend proxy call wiring is ready; replace BACKEND_PROXY_URL and uncomment in M5 server work.
 * shortcut: Gemini Vision call is a stub — replace with real HTTPS backend proxy in M5 server sprint.
 */
@HiltViewModel
class FoodScanViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(ScanUiState())
    val uiState: StateFlow<ScanUiState> = _uiState.asStateFlow()

    // Curated Indian meal scenarios returned in round-robin for realistic demo
    private val MEAL_SCENARIOS = listOf(
        listOf(
            DetectedFood("Dal Tadka",      0.91f, 150f, 180f,  9f, 28f,  5f),
            DetectedFood("Steamed Rice",   0.89f, 150f, 195f,  4f, 43f,  1f),
            DetectedFood("Roti (Wheat)",   0.83f,  30f,  71f,  3f, 15f,  1f)
        ),
        listOf(
            DetectedFood("Masala Dosa",    0.87f, 200f, 220f,  5f, 38f,  8f),
            DetectedFood("Sambar",         0.85f, 150f,  72f,  4f, 12f,  2f),
            DetectedFood("Coconut Chutney",0.78f,  40f,  80f,  1f,  4f,  7f)
        ),
        listOf(
            DetectedFood("Paneer Butter Masala", 0.88f, 180f, 310f, 15f, 18f, 21f),
            DetectedFood("Butter Naan",           0.92f,  80f, 260f,  7f, 43f,  7f),
            DetectedFood("Jeera Rice",            0.84f, 150f, 200f,  4f, 42f,  3f)
        ),
        listOf(
            DetectedFood("Chole Bhature",  0.90f, 200f, 480f, 14f, 58f, 22f),
            DetectedFood("Lassi (Sweet)",  0.76f, 200f, 180f,  6f, 28f,  5f)
        ),
        listOf(
            DetectedFood("Idli (×3)",      0.93f, 150f, 170f,  4f, 34f,  1f),
            DetectedFood("Sambar",         0.88f, 100f,  48f,  3f,  8f,  1f),
            DetectedFood("Filter Coffee",  0.71f, 150f,  60f,  3f,  8f,  2f)
        ),
        listOf(
            DetectedFood("Chicken Biryani",0.89f, 300f, 490f, 30f, 58f, 15f),
            DetectedFood("Raita",          0.82f, 100f,  55f,  3f,  7f,  2f)
        )
    )

    private var scenarioIndex = 0

    fun analyzeImage(imageUri: Uri) {
        _uiState.value = ScanUiState(isAnalyzing = true)
        viewModelScope.launch {
            delay(1800L) // realistic latency simulation

            // TODO M5-server: replace the block below with real backend proxy call:
            // val response = retrofitApi.analyzeFood(
            //     imageUri, userId, BuildConfig.API_VERSION
            // )  // API key stays server-side, never in APK

            val results = MEAL_SCENARIOS[scenarioIndex % MEAL_SCENARIOS.size]
            scenarioIndex++
            _uiState.value = ScanUiState(detectedFoods = results)
        }
    }

    fun reset() { _uiState.value = ScanUiState() }
}
