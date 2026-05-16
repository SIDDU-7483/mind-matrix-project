package com.grameenlight.domain.repository

import com.grameenlight.domain.model.Pole
import kotlinx.coroutines.flow.Flow

interface PoleRepository {
    fun getPoles(villageName: String): Flow<List<Pole>>
    suspend fun addPole(pole: Pole): Result<Unit>
}
