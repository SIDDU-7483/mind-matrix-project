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
public final class ComplaintRepositoryImpl_Factory implements Factory<ComplaintRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public ComplaintRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public ComplaintRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static ComplaintRepositoryImpl_Factory create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new ComplaintRepositoryImpl_Factory(firestoreProvider);
  }

  public static ComplaintRepositoryImpl newInstance(FirebaseFirestore firestore) {
    return new ComplaintRepositoryImpl(firestore);
  }
}
