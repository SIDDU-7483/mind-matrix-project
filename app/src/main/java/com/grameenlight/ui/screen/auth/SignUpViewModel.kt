package com.grameenlight.ui.screen.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.grameenlight.domain.usecase.SignUpEmailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SignUpUiState {
    object Idle : SignUpUiState()
    object Loading : SignUpUiState()
    object Success : SignUpUiState()
    data class Error(val message: String) : SignUpUiState()
}

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signUpEmailUseCase: SignUpEmailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<SignUpUiState>(SignUpUiState.Idle)
    val uiState: StateFlow<SignUpUiState> = _uiState

    fun signUp(name: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = SignUpUiState.Loading
            signUpEmailUseCase(name, email, password)
                .onSuccess {
                    _uiState.value = SignUpUiState.Success
                }
                .onFailure { e ->
                    _uiState.value = SignUpUiState.Error(e.message ?: "Sign-up failed")
                }
        }
    }

    fun resetState() {
        _uiState.value = SignUpUiState.Idle
    }
}
