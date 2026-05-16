package com.grameenlight.ui.screen.report

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.model.Complaint
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import com.grameenlight.domain.usecase.SubmitComplaintUseCase
import com.grameenlight.util.ComplaintIdGenerator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ReportUiState {
    object Idle : ReportUiState()
    object Loading : ReportUiState()
    object Success : ReportUiState()
    data class Error(val message: String) : ReportUiState()
}

@HiltViewModel
class QuickReportViewModel @Inject constructor(
    private val submitComplaintUseCase: SubmitComplaintUseCase,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow<ReportUiState>(ReportUiState.Idle)
    val uiState: StateFlow<ReportUiState> = _uiState

    fun submitReport(poleId: String, status: String) {
        val uid = auth.currentUser?.uid ?: return

        viewModelScope.launch {
            _uiState.value = ReportUiState.Loading
            val profile = getUserProfileUseCase(uid)
            val complaint = Complaint(
                complaintId = ComplaintIdGenerator.generate(),
                poleId = poleId,
                reportedBy = uid,
                status = status,
                resolutionStatus = "Open",
                reportedAt = System.currentTimeMillis(),
                villageName = profile?.villageName ?: ""
            )
            submitComplaintUseCase(complaint)
                .onSuccess { _uiState.value = ReportUiState.Success }
                .onFailure { e ->
                    _uiState.value = ReportUiState.Error(e.message ?: "Failed to submit report")
                }
        }
    }

    fun resetState() {
        _uiState.value = ReportUiState.Idle
    }
}
