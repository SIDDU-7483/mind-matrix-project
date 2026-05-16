package com.grameenlight.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.grameenlight.data.local.AppDatabase
import com.grameenlight.domain.model.User
import com.grameenlight.domain.repository.UserRepository
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val database: AppDatabase
) : UserRepository {

    private val usersCollection = firestore.collection("users")

    override suspend fun getUserProfile(uid: String): User? {
        return runCatching {
            val snapshot = usersCollection.document(uid).get().await()
            if (snapshot.exists()) {
                User(
                    uid = snapshot.getString("uid") ?: uid,
                    displayName = snapshot.getString("displayName") ?: "",
                    villageName = snapshot.getString("villageName") ?: "",
                    state = snapshot.getString("state") ?: "",
                    avatarBase64 = snapshot.getString("avatarBase64") ?: "",
                    authMethod = snapshot.getString("authMethod") ?: "",
                    createdAt = snapshot.getLong("createdAt") ?: System.currentTimeMillis(),
                    totalReports = (snapshot.getLong("totalReports") ?: 0).toInt(),
                    isProfileComplete = snapshot.getBoolean("isProfileComplete") ?: false
                )
            } else {
                null
            }
        }.getOrNull()
    }

    override suspend fun saveUserProfile(user: User): Result<Unit> {
        return runCatching {
            val data = hashMapOf(
                "uid" to user.uid,
                "displayName" to user.displayName,
                "villageName" to user.villageName,
                "state" to user.state,
                "avatarBase64" to user.avatarBase64,
                "authMethod" to user.authMethod,
                "createdAt" to user.createdAt,
                "totalReports" to user.totalReports,
                "isProfileComplete" to user.isProfileComplete
            )
            usersCollection.document(user.uid).set(data).await()
            Unit
        }
    }

    override suspend fun updateUserProfile(uid: String, fields: Map<String, Any>): Result<Unit> {
        return runCatching {
            usersCollection.document(uid).update(fields).await()
            Unit
        }
    }

    override suspend fun deleteUserProfile(uid: String): Result<Unit> {
        return runCatching {
            usersCollection.document(uid).delete().await()
            Unit
        }
    }

    override suspend fun clearLocalData() {
        database.poleDao().clearAll()
        database.complaintDao().clearAll()
    }
}
