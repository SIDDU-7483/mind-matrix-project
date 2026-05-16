package com.grameenlight.ui.screen.energy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.model.EnergyStats
import com.grameenlight.domain.usecase.GetEnergyStatsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class EnergyUiState {
    object Loading : EnergyUiState()
    data class Success(val stats: EnergyStats) : EnergyUiState()
    data class Error(val message: String) : EnergyUiState()
}

@HiltViewModel
class EnergyGoalViewModel @Inject constructor(
    private val getEnergyStatsUseCase: GetEnergyStatsUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<EnergyUiState>(EnergyUiState.Loading)
    val uiState: StateFlow<EnergyUiState> = _uiState

    init {
        loadStats()
    }

    private fun loadStats() {
        viewModelScope.launch {
            try {
                val uid = auth.currentUser?.uid ?: return@launch
                getEnergyStatsUseCase(uid).collect { stats ->
                    _uiState.value = EnergyUiState.Success(stats)
                }
            } catch (e: Exception) {
                _uiState.value = EnergyUiState.Error(e.message ?: "Failed to load stats")
            }
        }
    }

    fun refresh() {
        _uiState.value = EnergyUiState.Loading
        loadStats()
    }
}
