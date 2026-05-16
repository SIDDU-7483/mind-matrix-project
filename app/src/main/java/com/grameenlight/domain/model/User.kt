package com.grameenlight.domain.model

data class User(
    val uid: String = "",
    val displayName: String = "",
    val villageName: String = "",
    val state: String = "",
    val avatarBase64: String = "",
    val authMethod: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val totalReports: Int = 0,
    val isProfileComplete: Boolean = false
)
