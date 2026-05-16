package com.grameenlight.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.grameenlight.data.local.dao.PoleDao
import com.grameenlight.data.local.entity.PoleEntity
import com.grameenlight.domain.model.Pole
import com.grameenlight.domain.repository.PoleRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class PoleRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val poleDao: PoleDao
) : PoleRepository {

    private val polesCollection = firestore.collection("poles")

    override fun getPoles(villageName: String): Flow<List<Pole>> = callbackFlow {
        val query = if (villageName.isNotEmpty()) {
            polesCollection.whereEqualTo("villageName", villageName)
        } else {
            polesCollection
        }

        val listener = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }

            val poles = snapshot?.documents?.map { doc ->
                Pole(
                    poleId = doc.getString("poleId") ?: doc.id,
                    latitude = doc.getDouble("latitude") ?: 0.0,
                    longitude = doc.getDouble("longitude") ?: 0.0,
                    currentStatus = doc.getString("currentStatus") ?: "Working",
                    lastUpdated = doc.getLong("lastUpdated") ?: System.currentTimeMillis(),
                    villageName = doc.getString("villageName") ?: ""
                )
            } ?: emptyList()

            trySend(poles)
        }

        awaitClose { listener.remove() }
    }

    override suspend fun addPole(pole: Pole): Result<Unit> {
        return runCatching {
            val data = hashMapOf(
                "poleId" to pole.poleId,
                "latitude" to pole.latitude,
                "longitude" to pole.longitude,
                "currentStatus" to pole.currentStatus,
                "lastUpdated" to pole.lastUpdated,
                "villageName" to pole.villageName
            )
            polesCollection.document(pole.poleId).set(data).await()
            poleDao.insertPole(
                PoleEntity(
                    poleId = pole.poleId,
                    latitude = pole.latitude,
                    longitude = pole.longitude,
                    currentStatus = pole.currentStatus,
                    lastUpdated = pole.lastUpdated,
                    villageName = pole.villageName
                )
            )
            Unit
        }
    }
}
