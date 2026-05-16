package com.grameenlight.domain.repository

import com.grameenlight.domain.model.EnergyStats
import kotlinx.coroutines.flow.Flow

interface EnergyRepository {
    fun getEnergyStats(uid: String): Flow<EnergyStats>
}
