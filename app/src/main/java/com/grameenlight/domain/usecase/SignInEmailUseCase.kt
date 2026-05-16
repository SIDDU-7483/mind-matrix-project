package com.grameenlight.domain.usecase

import com.grameenlight.domain.repository.AuthRepository
import javax.inject.Inject

class SignInEmailUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        return authRepository.signInWithEmail(email, password)
    }
}
