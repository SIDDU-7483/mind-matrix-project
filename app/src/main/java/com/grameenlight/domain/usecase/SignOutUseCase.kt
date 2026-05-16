package com.grameenlight.domain.usecase

import com.grameenlight.domain.repository.AuthRepository
import com.grameenlight.domain.repository.UserRepository
import javax.inject.Inject

class SignOutUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) {
    suspend operator fun invoke() {
        authRepository.signOut()
        userRepository.clearLocalData()
    }
}
