package com.grameenlight.domain.repository

import kotlinx.coroutines.flow.Flow

interface ThemeRepository {
    fun isDarkMode(): Flow<Boolean>
    suspend fun toggleTheme()
}
