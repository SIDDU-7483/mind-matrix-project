package com.grameenlight.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "poles")
data class PoleEntity(
    @PrimaryKey val poleId: String,
    val latitude: Double,
    val longitude: Double,
    val currentStatus: String,
    val lastUpdated: Long,
    val villageName: String
)
