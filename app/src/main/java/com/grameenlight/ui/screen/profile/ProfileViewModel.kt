package com.grameenlight.ui.screen.profile

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.model.EnergyStats
import com.grameenlight.domain.model.User
import com.grameenlight.domain.usecase.DeleteAccountUseCase
import com.grameenlight.domain.usecase.GetEnergyStatsUseCase
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import com.grameenlight.domain.usecase.SignOutUseCase
import com.grameenlight.domain.repository.UserRepository
import com.grameenlight.util.Base64ImageUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ProfileUiState {
    object Loading : ProfileUiState()
    data class Success(val user: User, val stats: EnergyStats) : ProfileUiState()
    data class Error(val message: String) : ProfileUiState()
}

sealed class ProfileAction {
    object None : ProfileAction()
    object SignedOut : ProfileAction()
    object AccountDeleted : ProfileAction()
    data class Error(val message: String) : ProfileAction()
    object ProfileUpdated : ProfileAction()
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val getEnergyStatsUseCase: GetEnergyStatsUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val deleteAccountUseCase: DeleteAccountUseCase,
    private val userRepository: UserRepository,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState: StateFlow<ProfileUiState> = _uiState

    private val _action = MutableStateFlow<ProfileAction>(ProfileAction.None)
    val action: StateFlow<ProfileAction> = _action

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            try {
                val uid = auth.currentUser?.uid ?: return@launch
                val profile = getUserProfileUseCase(uid)
                if (profile != null) {
                    getEnergyStatsUseCase(uid).collect { stats ->
                        _uiState.value = ProfileUiState.Success(profile, stats)
                    }
                } else {
                    _uiState.value = ProfileUiState.Error("Profile not found")
                }
            } catch (e: Exception) {
                _uiState.value = ProfileUiState.Error(e.message ?: "Failed to load profile")
            }
        }
    }

    fun updateProfile(displayName: String, villageName: String, avatarBitmap: Bitmap?) {
        val uid = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            try {
                val fields = mutableMapOf<String, Any>(
                    "displayName" to displayName,
                    "villageName" to villageName
                )
                if (avatarBitmap != null) {
                    fields["avatarBase64"] = Base64ImageUtils.encode(avatarBitmap)
                }
                userRepository.updateUserProfile(uid, fields)
                _action.value = ProfileAction.ProfileUpdated
                loadProfile()
            } catch (e: Exception) {
                _action.value = ProfileAction.Error(e.message ?: "Update failed")
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            signOutUseCase()
            _action.value = ProfileAction.SignedOut
        }
    }

    fun deleteAccount() {
        val uid = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            deleteAccountUseCase(uid)
                .onSuccess { _action.value = ProfileAction.AccountDeleted }
                .onFailure { _action.value = ProfileAction.Error(it.message ?: "Delete failed") }
        }
    }

    fun resetAction() {
        _action.value = ProfileAction.None
    }
}
