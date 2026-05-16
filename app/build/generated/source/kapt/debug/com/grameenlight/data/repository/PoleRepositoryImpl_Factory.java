package com.grameenlight.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.grameenlight.data.local.dao.PoleDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class PoleRepositoryImpl_Factory implements Factory<PoleRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<PoleDao> poleDaoProvider;

  public PoleRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<PoleDao> poleDaoProvider) {
    this.firestoreProvider = firestoreProvider;
    this.poleDaoProvider = poleDaoProvider;
  }

  @Override
  public PoleRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), poleDaoProvider.get());
  }

  public static PoleRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<PoleDao> poleDaoProvider) {
    return new PoleRepositoryImpl_Factory(firestoreProvider, poleDaoProvider);
  }

  public static PoleRepositoryImpl newInstance(FirebaseFirestore firestore, PoleDao poleDao) {
    return new PoleRepositoryImpl(firestore, poleDao);
  }
}
