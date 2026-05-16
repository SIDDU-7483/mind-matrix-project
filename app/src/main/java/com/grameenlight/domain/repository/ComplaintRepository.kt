package com.grameenlight.domain.repository

import com.grameenlight.domain.model.Complaint
import kotlinx.coroutines.flow.Flow

interface ComplaintRepository {
    suspend fun submitComplaint(complaint: Complaint): Result<Unit>
    fun getComplaintsByUser(uid: String): Flow<List<Complaint>>
    fun getAllComplaints(): Flow<List<Complaint>>
}
