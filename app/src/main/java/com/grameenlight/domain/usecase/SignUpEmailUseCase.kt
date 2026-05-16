package com.grameenlight.domain.usecase

import com.grameenlight.domain.repository.AuthRepository
import javax.inject.Inject

class SignUpEmailUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(name: String, email: String, password: String): Result<Unit> {
        return authRepository.signUpWithEmail(name, email, password)
    }
}
