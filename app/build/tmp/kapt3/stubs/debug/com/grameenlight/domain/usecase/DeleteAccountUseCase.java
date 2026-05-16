package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.AuthRepository;
import com.grameenlight.domain.repository.UserRepository;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/grameenlight/domain/usecase/DeleteAccountUseCase;", "", "authRepository", "Lcom/grameenlight/domain/repository/AuthRepository;", "userRepository", "Lcom/grameenlight/domain/repository/UserRepository;", "(Lcom/grameenlight/domain/repository/AuthRepository;Lcom/grameenlight/domain/repository/UserRepository;)V", "invoke", "Lkotlin/Result;", "", "uid", "", "invoke-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class DeleteAccountUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.repository.UserRepository userRepository = null;
    
    @javax.inject.Inject()
    public DeleteAccountUseCase(@org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.repository.UserRepository userRepository) {
        super();
    }
}