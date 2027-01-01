package com.nivora.app.ui.feedback

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FeedbackUiState(
    val category: String    = "General",
    val message: String     = "",
    val submitted: Boolean  = false,
    val error: String?      = null
)

@HiltViewModel
class FeedbackViewModel @Inject constructor(
    private val prefs: UserPreferences
) : ViewModel() {

    private val _state = MutableStateFlow(FeedbackUiState())
    val state: StateFlow<FeedbackUiState> = _state.asStateFlow()

    fun setCategory(c: String) { _state.update { it.copy(category = c) } }
    fun setMessage(m: String)  { _state.update { it.copy(message = m, error = null) } }

    fun submit() {
        val s = _state.value
        if (s.message.isBlank()) {
            _state.update { it.copy(error = "Please write your feedback before submitting.") }
            return
        }
        viewModelScope.launch {
            // Store feedback locally in DataStore (timestamp + category + message)
            prefs.saveFeedback(s.category, s.message)
            _state.update { it.copy(submitted = true) }
        }
    }
}
