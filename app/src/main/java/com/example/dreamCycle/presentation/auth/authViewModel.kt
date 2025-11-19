package com.example.dreamcycle.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dreamcycle.data.auth.AuthService
import com.example.dreamcycle.data.auth.UserData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authService: AuthService
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun signUp(
        email: String,
        password: String,
        displayName: String,
        dateOfBirth: String
    ) {
        if (!authService.isUserOver18(dateOfBirth)) {
            _uiState.value = AuthUiState.Error("Vous devez avoir au moins 18 ans")
            return
        }

        _uiState.value = AuthUiState.Loading

        viewModelScope.launch {
            authService.signUp(email, password, displayName, dateOfBirth)
                .onSuccess { user ->
                    _uiState.value = AuthUiState.Success(user)
                }
                .onFailure { e ->
                    _uiState.value = AuthUiState.Error(e.message ?: "Erreur d'inscription")
                }
        }
    }

    fun signIn(email: String, password: String) {
        _uiState.value = AuthUiState.Loading

        viewModelScope.launch {
            authService.signIn(email, password)
                .onSuccess { user ->
                    _uiState.value = AuthUiState.Success(user)
                }
                .onFailure { e ->
                    _uiState.value = AuthUiState.Error(e.message ?: "Erreur de connexion")
                }
        }
    }
}


// The rest of your file remains the same
sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val userData: UserData) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}
