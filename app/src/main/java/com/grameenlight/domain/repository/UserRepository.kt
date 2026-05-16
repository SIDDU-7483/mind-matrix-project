package com.grameenlight.domain.repository

import com.grameenlight.domain.model.User

interface UserRepository {
    suspend fun getUserProfile(uid: String): User?
    suspend fun saveUserProfile(user: User): Result<Unit>
    suspend fun updateUserProfile(uid: String, fields: Map<String, Any>): Result<Unit>
    suspend fun deleteUserProfile(uid: String): Result<Unit>
    suspend fun clearLocalData()
}
