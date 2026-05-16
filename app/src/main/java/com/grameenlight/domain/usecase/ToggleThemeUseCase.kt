package com.grameenlight.domain.usecase

import com.grameenlight.domain.repository.ThemeRepository
import javax.inject.Inject

class ToggleThemeUseCase @Inject constructor(
    private val themeRepository: ThemeRepository
) {
    suspend operator fun invoke() {
        themeRepository.toggleTheme()
    }
}
