package com.grameenlight.ui.screen.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import com.grameenlight.domain.usecase.GoogleSignInUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class WelcomeUiState {
    object Idle : WelcomeUiState()
    object Loading : WelcomeUiState()
    data class Success(val profileComplete: Boolean) : WelcomeUiState()
    data class Error(val message: String) : WelcomeUiState()
}

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    private val googleSignInUseCase: GoogleSignInUseCase,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<WelcomeUiState>(WelcomeUiState.Idle)
    val uiState: StateFlow<WelcomeUiState> = _uiState

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            _uiState.value = WelcomeUiState.Loading
            googleSignInUseCase(idToken)
                .onSuccess {
                    val uid = auth.currentUser?.uid ?: ""
                    val profile = getUserProfileUseCase(uid)
                    val isComplete = profile?.isProfileComplete ?: false
                    _uiState.value = WelcomeUiState.Success(profileComplete = isComplete)
                }
                .onFailure { e ->
                    _uiState.value = WelcomeUiState.Error(e.message ?: "Google sign-in failed")
                }
        }
    }

    fun resetState() {
        _uiState.value = WelcomeUiState.Idle
    }
}
