package com.grameenlight.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.grameenlight.domain.model.Complaint
import com.grameenlight.domain.repository.ComplaintRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class ComplaintRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : ComplaintRepository {

    private val complaintsCollection = firestore.collection("complaints")

    override suspend fun submitComplaint(complaint: Complaint): Result<Unit> {
        return runCatching {
            val data = hashMapOf(
                "complaintId" to complaint.complaintId,
                "poleId" to complaint.poleId,
                "reportedBy" to complaint.reportedBy,
                "status" to complaint.status,
                "resolutionStatus" to complaint.resolutionStatus,
                "reportedAt" to complaint.reportedAt,
                "villageName" to complaint.villageName
            )
            complaintsCollection.document(complaint.complaintId).set(data).await()
            Unit
        }
    }

    override fun getComplaintsByUser(uid: String): Flow<List<Complaint>> = callbackFlow {
        val listener = complaintsCollection
            .whereEqualTo("reportedBy", uid)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val complaints = snapshot?.documents?.map { doc ->
                    Complaint(
                        complaintId = doc.getString("complaintId") ?: doc.id,
                        poleId = doc.getString("poleId") ?: "",
                        reportedBy = doc.getString("reportedBy") ?: "",
                        status = doc.getString("status") ?: "Pending",
                        resolutionStatus = doc.getString("resolutionStatus") ?: "Open",
                        reportedAt = doc.getLong("reportedAt") ?: System.currentTimeMillis(),
                        villageName = doc.getString("villageName") ?: ""
                    )
                } ?: emptyList()

                trySend(complaints)
            }

        awaitClose { listener.remove() }
    }

    override fun getAllComplaints(): Flow<List<Complaint>> = callbackFlow {
        val listener = complaintsCollection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }

            val complaints = snapshot?.documents?.map { doc ->
                Complaint(
                    complaintId = doc.getString("complaintId") ?: doc.id,
                    poleId = doc.getString("poleId") ?: "",
                    reportedBy = doc.getString("reportedBy") ?: "",
                    status = doc.getString("status") ?: "Pending",
                    resolutionStatus = doc.getString("resolutionStatus") ?: "Open",
                    reportedAt = doc.getLong("reportedAt") ?: System.currentTimeMillis(),
                    villageName = doc.getString("villageName") ?: ""
                )
            } ?: emptyList()

            trySend(complaints)
        }

        awaitClose { listener.remove() }
    }
}
