package com.grameenlight.ui.screen.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.grameenlight.di.ActivityProvider
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.concurrent.TimeUnit
import javax.inject.Inject

sealed class PhoneOtpUiState {
    object Idle : PhoneOtpUiState()
    object SendingOtp : PhoneOtpUiState()
    data class OtpSent(val verificationId: String) : PhoneOtpUiState()
    object VerifyingOtp : PhoneOtpUiState()
    data class Success(val profileComplete: Boolean) : PhoneOtpUiState()
    data class Error(val message: String) : PhoneOtpUiState()
}

@HiltViewModel
class PhoneOtpViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val activityProvider: ActivityProvider,
    private val getUserProfileUseCase: GetUserProfileUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PhoneOtpUiState>(PhoneOtpUiState.Idle)
    val uiState: StateFlow<PhoneOtpUiState> = _uiState

    private var storedVerificationId: String = ""
    private var resendToken: PhoneAuthProvider.ForceResendingToken? = null

    private val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
        override fun onVerificationCompleted(credential: PhoneAuthCredential) {
            viewModelScope.launch {
                signInWithCredential(credential)
            }
        }

        override fun onVerificationFailed(e: FirebaseException) {
            _uiState.value = PhoneOtpUiState.Error(e.message ?: "Verification failed")
        }

        override fun onCodeSent(
            verificationId: String,
            token: PhoneAuthProvider.ForceResendingToken
        ) {
            storedVerificationId = verificationId
            resendToken = token
            _uiState.value = PhoneOtpUiState.OtpSent(verificationId)
        }
    }

    fun sendOtp(phoneNumber: String) {
        val activity = activityProvider.activity ?: run {
            _uiState.value = PhoneOtpUiState.Error("Activity not available")
            return
        }

        _uiState.value = PhoneOtpUiState.SendingOtp

        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyOtp(otpCode: String) {
        if (storedVerificationId.isEmpty()) {
            _uiState.value = PhoneOtpUiState.Error("No verification ID. Please resend OTP.")
            return
        }

        _uiState.value = PhoneOtpUiState.VerifyingOtp
        val credential = PhoneAuthProvider.getCredential(storedVerificationId, otpCode)
        viewModelScope.launch {
            signInWithCredential(credential)
        }
    }

    fun resendOtp(phoneNumber: String) {
        val activity = activityProvider.activity ?: run {
            _uiState.value = PhoneOtpUiState.Error("Activity not available")
            return
        }

        _uiState.value = PhoneOtpUiState.SendingOtp

        val optionsBuilder = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)

        resendToken?.let { optionsBuilder.setForceResendingToken(it) }

        PhoneAuthProvider.verifyPhoneNumber(optionsBuilder.build())
    }

    private suspend fun signInWithCredential(credential: PhoneAuthCredential) {
        try {
            auth.signInWithCredential(credential).await()
            val uid = auth.currentUser?.uid ?: ""
            val profile = getUserProfileUseCase(uid)
            val isComplete = profile?.isProfileComplete ?: false
            _uiState.value = PhoneOtpUiState.Success(profileComplete = isComplete)
        } catch (e: Exception) {
            _uiState.value = PhoneOtpUiState.Error(e.message ?: "Sign-in failed")
        }
    }

    fun resetState() {
        _uiState.value = PhoneOtpUiState.Idle
    }
}
