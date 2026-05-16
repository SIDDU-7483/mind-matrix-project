package com.grameenlight.ui.screen.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.grameenlight.domain.usecase.GetUserProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SplashDestination {
    object Loading : SplashDestination()
    object Welcome : SplashDestination()
    object Map : SplashDestination()
    object ProfileSetup : SplashDestination()
}

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val getUserProfileUseCase: GetUserProfileUseCase
) : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination>(SplashDestination.Loading)
    val destination: StateFlow<SplashDestination> = _destination

    init {
        checkAuthState()
    }

    private fun checkAuthState() {
        viewModelScope.launch {
            kotlinx.coroutines.delay(2000)
            val currentUser = auth.currentUser
            if (currentUser == null) {
                _destination.value = SplashDestination.Welcome
            } else {
                val profile = getUserProfileUseCase(currentUser.uid)
                if (profile != null && profile.isProfileComplete) {
                    _destination.value = SplashDestination.Map
                } else {
                    _destination.value = SplashDestination.ProfileSetup
                }
            }
        }
    }
}
