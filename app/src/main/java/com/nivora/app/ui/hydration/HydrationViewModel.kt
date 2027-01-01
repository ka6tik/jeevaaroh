package com.nivora.app.ui.hydration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.datastore.WaterEntry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HydrationUiState(
    val waterMl: Int = 0,
    val waterTargetMl: Int = 2500,
    val log: List<WaterEntry> = emptyList()
)

@HiltViewModel
class HydrationViewModel @Inject constructor(
    private val prefs: UserPreferences
) : ViewModel() {

    val uiState: StateFlow<HydrationUiState> = combine(
        prefs.waterMl, prefs.waterLog
    ) { ml, log -> HydrationUiState(waterMl = ml, log = log) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HydrationUiState())

    fun addWater(ml: Int) {
        viewModelScope.launch { prefs.addWaterEntry(ml) }
    }

    fun removeEntry(timeMs: Long) {
        viewModelScope.launch { prefs.removeWaterEntry(timeMs) }
    }
}
