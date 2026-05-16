package com.grameenlight.ui.screen.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import com.grameenlight.domain.usecase.SignInEmailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SignInUiState {
    object Idle : SignInUiState()
    object Loading : SignInUiState()
    data class Success(val profileComplete: Boolean) : SignInUiState()
    data class Error(val message: String) : SignInUiState()
    object ResetEmailSent : SignInUiState()
}

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val signInEmailUseCase: SignInEmailUseCase,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<SignInUiState>(SignInUiState.Idle)
    val uiState: StateFlow<SignInUiState> = _uiState

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = SignInUiState.Loading
            signInEmailUseCase(email, password)
                .onSuccess {
                    val uid = auth.currentUser?.uid ?: ""
                    val profile = getUserProfileUseCase(uid)
                    val isComplete = profile?.isProfileComplete ?: false
                    _uiState.value = SignInUiState.Success(profileComplete = isComplete)
                }
                .onFailure { e ->
                    _uiState.value = SignInUiState.Error(e.message ?: "Sign-in failed")
                }
        }
    }

    fun sendPasswordReset(email: String) {
        viewModelScope.launch {
            _uiState.value = SignInUiState.Loading
            try {
                auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        _uiState.value = SignInUiState.ResetEmailSent
                    } else {
                        _uiState.value = SignInUiState.Error(
                            task.exception?.message ?: "Failed to send reset email"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.value = SignInUiState.Error(e.message ?: "Error")
            }
        }
    }

    fun resetState() {
        _uiState.value = SignInUiState.Idle
    }
}
