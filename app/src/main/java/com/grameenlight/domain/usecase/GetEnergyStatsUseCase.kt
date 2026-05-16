package com.grameenlight.domain.usecase

import com.grameenlight.domain.model.EnergyStats
import com.grameenlight.domain.repository.EnergyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEnergyStatsUseCase @Inject constructor(
    private val energyRepository: EnergyRepository
) {
    operator fun invoke(uid: String): Flow<EnergyStats> {
        return energyRepository.getEnergyStats(uid)
    }
}
