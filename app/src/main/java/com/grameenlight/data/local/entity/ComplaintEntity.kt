package com.grameenlight.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "complaints")
data class ComplaintEntity(
    @PrimaryKey val complaintId: String,
    val poleId: String,
    val reportedBy: String,
    val status: String,
    val resolutionStatus: String,
    val reportedAt: Long,
    val villageName: String
)
