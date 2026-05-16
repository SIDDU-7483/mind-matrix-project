package com.grameenlight.domain.repository;

import com.grameenlight.domain.model.Pole;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\n2\u0006\u0010\f\u001a\u00020\rH&\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u000e"}, d2 = {"Lcom/grameenlight/domain/repository/PoleRepository;", "", "addPole", "Lkotlin/Result;", "", "pole", "Lcom/grameenlight/domain/model/Pole;", "addPole-gIAlu-s", "(Lcom/grameenlight/domain/model/Pole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPoles", "Lkotlinx/coroutines/flow/Flow;", "", "villageName", "", "app_debug"})
public abstract interface PoleRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.grameenlight.domain.model.Pole>> getPoles(@org.jetbrains.annotations.NotNull()
    java.lang.String villageName);
}