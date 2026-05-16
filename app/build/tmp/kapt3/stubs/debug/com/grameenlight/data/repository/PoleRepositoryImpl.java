package com.grameenlight.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.grameenlight.data.local.dao.PoleDao;
import com.grameenlight.data.local.entity.PoleEntity;
import com.grameenlight.domain.model.Pole;
import com.grameenlight.domain.repository.PoleRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0015"}, d2 = {"Lcom/grameenlight/data/repository/PoleRepositoryImpl;", "Lcom/grameenlight/domain/repository/PoleRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "poleDao", "Lcom/grameenlight/data/local/dao/PoleDao;", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/grameenlight/data/local/dao/PoleDao;)V", "polesCollection", "Lcom/google/firebase/firestore/CollectionReference;", "addPole", "Lkotlin/Result;", "", "pole", "Lcom/grameenlight/domain/model/Pole;", "addPole-gIAlu-s", "(Lcom/grameenlight/domain/model/Pole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPoles", "Lkotlinx/coroutines/flow/Flow;", "", "villageName", "", "app_debug"})
public final class PoleRepositoryImpl implements com.grameenlight.domain.repository.PoleRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.data.local.dao.PoleDao poleDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.CollectionReference polesCollection = null;
    
    @javax.inject.Inject()
    public PoleRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.google.firebase.firestore.FirebaseFirestore firestore, @org.jetbrains.annotations.NotNull()
    com.grameenlight.data.local.dao.PoleDao poleDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.grameenlight.domain.model.Pole>> getPoles(@org.jetbrains.annotations.NotNull()
    java.lang.String villageName) {
        return null;
    }
}