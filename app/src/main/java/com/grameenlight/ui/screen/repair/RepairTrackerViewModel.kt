package com.grameenlight.ui.screen.repair

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.model.Complaint
import com.grameenlight.domain.usecase.GetComplaintsByUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class RepairUiState {
    object Loading : RepairUiState()
    data class Success(val complaints: List<Complaint>) : RepairUiState()
    data class Error(val message: String) : RepairUiState()
}

@HiltViewModel
class RepairTrackerViewModel @Inject constructor(
    private val getComplaintsByUserUseCase: GetComplaintsByUserUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<RepairUiState>(RepairUiState.Loading)
    val uiState: StateFlow<RepairUiState> = _uiState

    init {
        loadComplaints()
    }

    private fun loadComplaints() {
        viewModelScope.launch {
            try {
                val uid = auth.currentUser?.uid ?: return@launch
                getComplaintsByUserUseCase(uid).collect { complaints ->
                    _uiState.value = RepairUiState.Success(complaints)
                }
            } catch (e: Exception) {
                _uiState.value = RepairUiState.Error(e.message ?: "Failed to load complaints")
            }
        }
    }

    fun refresh() {
        _uiState.value = RepairUiState.Loading
        loadComplaints()
    }
}
