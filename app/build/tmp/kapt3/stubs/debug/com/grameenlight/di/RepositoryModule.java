package com.grameenlight.di;

import com.grameenlight.data.repository.AuthRepositoryImpl;
import com.grameenlight.data.repository.ComplaintRepositoryImpl;
import com.grameenlight.data.repository.EnergyRepositoryImpl;
import com.grameenlight.data.repository.PoleRepositoryImpl;
import com.grameenlight.data.repository.ThemeRepositoryImpl;
import com.grameenlight.data.repository.UserRepositoryImpl;
import com.grameenlight.domain.repository.AuthRepository;
import com.grameenlight.domain.repository.ComplaintRepository;
import com.grameenlight.domain.repository.EnergyRepository;
import com.grameenlight.domain.repository.PoleRepository;
import com.grameenlight.domain.repository.ThemeRepository;
import com.grameenlight.domain.repository.UserRepository;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0015H\'\u00a8\u0006\u0016"}, d2 = {"Lcom/grameenlight/di/RepositoryModule;", "", "()V", "bindAuthRepository", "Lcom/grameenlight/domain/repository/AuthRepository;", "impl", "Lcom/grameenlight/data/repository/AuthRepositoryImpl;", "bindComplaintRepository", "Lcom/grameenlight/domain/repository/ComplaintRepository;", "Lcom/grameenlight/data/repository/ComplaintRepositoryImpl;", "bindEnergyRepository", "Lcom/grameenlight/domain/repository/EnergyRepository;", "Lcom/grameenlight/data/repository/EnergyRepositoryImpl;", "bindPoleRepository", "Lcom/grameenlight/domain/repository/PoleRepository;", "Lcom/grameenlight/data/repository/PoleRepositoryImpl;", "bindThemeRepository", "Lcom/grameenlight/domain/repository/ThemeRepository;", "Lcom/grameenlight/data/repository/ThemeRepositoryImpl;", "bindUserRepository", "Lcom/grameenlight/domain/repository/UserRepository;", "Lcom/grameenlight/data/repository/UserRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.domain.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.grameenlight.data.repository.AuthRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.domain.repository.UserRepository bindUserRepository(@org.jetbrains.annotations.NotNull()
    com.grameenlight.data.repository.UserRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.domain.repository.PoleRepository bindPoleRepository(@org.jetbrains.annotations.NotNull()
    com.grameenlight.data.repository.PoleRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.domain.repository.ComplaintRepository bindComplaintRepository(@org.jetbrains.annotations.NotNull()
    com.grameenlight.data.repository.ComplaintRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.domain.repository.EnergyRepository bindEnergyRepository(@org.jetbrains.annotations.NotNull()
    com.grameenlight.data.repository.EnergyRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.domain.repository.ThemeRepository bindThemeRepository(@org.jetbrains.annotations.NotNull()
    com.grameenlight.data.repository.ThemeRepositoryImpl impl);
}