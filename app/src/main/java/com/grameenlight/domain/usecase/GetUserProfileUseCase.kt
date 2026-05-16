package com.grameenlight.domain.usecase

import com.grameenlight.domain.model.User
import com.grameenlight.domain.repository.UserRepository
import javax.inject.Inject

class GetUserProfileUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(uid: String): User? {
        return userRepository.getUserProfile(uid)
    }
}
