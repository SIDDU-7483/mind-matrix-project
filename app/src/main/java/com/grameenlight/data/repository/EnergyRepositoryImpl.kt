package com.grameenlight.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.grameenlight.domain.model.EnergyStats
import com.grameenlight.domain.repository.EnergyRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class EnergyRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : EnergyRepository {

    override fun getEnergyStats(uid: String): Flow<EnergyStats> = callbackFlow {
        val listener = firestore.collection("complaints")
            .whereEqualTo("reportedBy", uid)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(EnergyStats())
                    return@addSnapshotListener
                }

                val docs = snapshot?.documents ?: emptyList()
                val totalReports = docs.size
                val fixedPoles = docs.count { doc ->
                    doc.getString("status") == "Fixed"
                }
                val kwhSaved = fixedPoles * 15.5

                trySend(
                    EnergyStats(
                        totalReports = totalReports,
                        fixedPoles = fixedPoles,
                        kwhSaved = kwhSaved
                    )
                )
            }

        awaitClose { listener.remove() }
    }
}
