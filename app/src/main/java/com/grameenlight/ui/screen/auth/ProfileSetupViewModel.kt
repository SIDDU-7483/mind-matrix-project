package com.grameenlight.ui.screen.auth

import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.model.User
import com.grameenlight.domain.usecase.SaveUserProfileUseCase
import com.grameenlight.util.Base64ImageUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ProfileSetupUiState {
    object Idle : ProfileSetupUiState()
    object Loading : ProfileSetupUiState()
    object Success : ProfileSetupUiState()
    data class Error(val message: String) : ProfileSetupUiState()
}

@HiltViewModel
class ProfileSetupViewModel @Inject constructor(
    private val saveUserProfileUseCase: SaveUserProfileUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProfileSetupUiState>(ProfileSetupUiState.Idle)
    val uiState: StateFlow<ProfileSetupUiState> = _uiState

    private val _avatarBase64 = MutableStateFlow("")
    val avatarBase64: StateFlow<String> = _avatarBase64

    val currentDisplayName: String
        get() = auth.currentUser?.displayName ?: ""

    val currentAuthMethod: String
        get() {
            val providers = auth.currentUser?.providerData?.map { it.providerId } ?: emptyList()
            return when {
                providers.contains("google.com") -> "google"
                providers.contains("phone") -> "phone"
                else -> "email"
            }
        }

    fun setAvatarBitmap(bitmap: Bitmap) {
        _avatarBase64.value = Base64ImageUtils.encode(bitmap)
    }

    fun saveProfile(displayName: String, villageName: String, state: String) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            _uiState.value = ProfileSetupUiState.Error("User not authenticated")
            return
        }

        viewModelScope.launch {
            _uiState.value = ProfileSetupUiState.Loading
            val user = User(
                uid = uid,
                displayName = displayName,
                villageName = villageName,
                state = state,
                avatarBase64 = _avatarBase64.value,
                authMethod = currentAuthMethod,
                createdAt = System.currentTimeMillis(),
                totalReports = 0,
                isProfileComplete = true
            )
            saveUserProfileUseCase(user)
                .onSuccess { _uiState.value = ProfileSetupUiState.Success }
                .onFailure { e ->
                    _uiState.value = ProfileSetupUiState.Error(e.message ?: "Failed to save profile")
                }
        }
    }

    fun resetState() {
        _uiState.value = ProfileSetupUiState.Idle
    }
}
