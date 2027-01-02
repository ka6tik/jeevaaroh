package com.nivora.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isAuthenticated: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val prefs: UserPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun loginWithEmail(email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            // shortcut: local-only auth for M1, no server auth; replace with real auth in M2
            val user = userRepository.getFirst()
            if (user != null && user.email.equals(email, ignoreCase = true)) {
                prefs.setCurrentUserId(user.id)
                _uiState.value = AuthUiState(isAuthenticated = true)
                onSuccess()
            } else {
                _uiState.value = AuthUiState(error = "Account not found on this device. If you reinstalled the app, please register again to create a new account.")
            }
        }
    }

    fun verifyOtp(otp: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            // shortcut: OTP always succeeds locally; real SMS OTP via backend in M2
            if (otp.length == 6) {
                val user = userRepository.getFirst()
                if (user != null) {
                    prefs.setCurrentUserId(user.id)
                    _uiState.value = AuthUiState(isAuthenticated = true)
                    onSuccess()
                } else {
                    _uiState.value = AuthUiState(error = "No account found. Please register first.")
                }
            } else {
                _uiState.value = AuthUiState(error = "Please enter a valid 6-digit code.")
            }
        }
    }

    fun clearError() { _uiState.value = _uiState.value.copy(error = null) }
}
