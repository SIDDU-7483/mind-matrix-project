package com.grameenlight.di

import com.grameenlight.data.repository.AuthRepositoryImpl
import com.grameenlight.data.repository.ComplaintRepositoryImpl
import com.grameenlight.data.repository.EnergyRepositoryImpl
import com.grameenlight.data.repository.PoleRepositoryImpl
import com.grameenlight.data.repository.ThemeRepositoryImpl
import com.grameenlight.data.repository.UserRepositoryImpl
import com.grameenlight.domain.repository.AuthRepository
import com.grameenlight.domain.repository.ComplaintRepository
import com.grameenlight.domain.repository.EnergyRepository
import com.grameenlight.domain.repository.PoleRepository
import com.grameenlight.domain.repository.ThemeRepository
import com.grameenlight.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    @Singleton
    abstract fun bindPoleRepository(impl: PoleRepositoryImpl): PoleRepository

    @Binds
    @Singleton
    abstract fun bindComplaintRepository(impl: ComplaintRepositoryImpl): ComplaintRepository

    @Binds
    @Singleton
    abstract fun bindEnergyRepository(impl: EnergyRepositoryImpl): EnergyRepository

    @Binds
    @Singleton
    abstract fun bindThemeRepository(impl: ThemeRepositoryImpl): ThemeRepository
}
