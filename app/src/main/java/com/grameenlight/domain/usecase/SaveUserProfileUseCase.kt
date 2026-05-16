package com.grameenlight.domain.usecase

import com.grameenlight.domain.model.User
import com.grameenlight.domain.repository.UserRepository
import javax.inject.Inject

class SaveUserProfileUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(user: User): Result<Unit> {
        return userRepository.saveUserProfile(user)
    }
}
