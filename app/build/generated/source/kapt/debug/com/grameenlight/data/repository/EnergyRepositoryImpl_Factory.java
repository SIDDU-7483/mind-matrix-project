package com.grameenlight.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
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
public final class EnergyRepositoryImpl_Factory implements Factory<EnergyRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public EnergyRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public EnergyRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static EnergyRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new EnergyRepositoryImpl_Factory(firestoreProvider);
  }

  public static EnergyRepositoryImpl newInstance(FirebaseFirestore firestore) {
    return new EnergyRepositoryImpl(firestore);
  }
}
