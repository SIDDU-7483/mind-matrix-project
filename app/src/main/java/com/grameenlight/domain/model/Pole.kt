package com.grameenlight.domain.model

data class Pole(
    val poleId: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val currentStatus: String = "Working",
    val lastUpdated: Long = System.currentTimeMillis(),
    val villageName: String = ""
)
