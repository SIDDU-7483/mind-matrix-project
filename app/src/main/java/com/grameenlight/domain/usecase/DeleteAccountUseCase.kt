package com.grameenlight.domain.usecase

import com.grameenlight.domain.repository.AuthRepository
import com.grameenlight.domain.repository.UserRepository
import javax.inject.Inject

class DeleteAccountUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(uid: String): Result<Unit> {
        val deleteProfileResult = userRepository.deleteUserProfile(uid)
        if (deleteProfileResult.isFailure) {
            return deleteProfileResult
        }
        val deleteAuthResult = authRepository.deleteAccount()
        if (deleteAuthResult.isSuccess) {
            userRepository.clearLocalData()
        }
        return deleteAuthResult
    }
}
