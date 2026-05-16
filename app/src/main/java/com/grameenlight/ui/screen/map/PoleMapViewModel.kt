package com.grameenlight.ui.screen.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.model.Pole
import com.grameenlight.domain.usecase.GetPolesUseCase
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class MapUiState {
    object Loading : MapUiState()
    data class Success(val poles: List<Pole>) : MapUiState()
    data class Error(val message: String) : MapUiState()
}

@HiltViewModel
class PoleMapViewModel @Inject constructor(
    private val getPolesUseCase: GetPolesUseCase,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<MapUiState>(MapUiState.Loading)
    val uiState: StateFlow<MapUiState> = _uiState

    private val _villageName = MutableStateFlow("")
    val villageName: StateFlow<String> = _villageName

    private val _selectedPole = MutableStateFlow<Pole?>(null)
    val selectedPole: StateFlow<Pole?> = _selectedPole

    init {
        loadUserAndPoles()
    }

    private fun loadUserAndPoles() {
        viewModelScope.launch {
            try {
                val uid = auth.currentUser?.uid ?: return@launch
                val profile = getUserProfileUseCase(uid)
                val village = profile?.villageName ?: ""
                _villageName.value = village

                getPolesUseCase(village).collect { poles ->
                    _uiState.value = MapUiState.Success(poles)
                }
            } catch (e: Exception) {
                _uiState.value = MapUiState.Error(e.message ?: "Failed to load poles")
            }
        }
    }

    fun selectPole(pole: Pole) {
        _selectedPole.value = pole
    }

    fun clearSelectedPole() {
        _selectedPole.value = null
    }

    fun refreshPoles() {
        _uiState.value = MapUiState.Loading
        loadUserAndPoles()
    }
}
