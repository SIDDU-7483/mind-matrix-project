package com.grameenlight.domain.model

data class Complaint(
    val complaintId: String = "",
    val poleId: String = "",
    val reportedBy: String = "",
    val status: String = "Pending",
    val resolutionStatus: String = "Open",
    val reportedAt: Long = System.currentTimeMillis(),
    val villageName: String = ""
)
