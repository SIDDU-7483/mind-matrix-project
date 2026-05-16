package com.grameenlight.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.grameenlight.data.local.AppDatabase;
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
public final class UserRepositoryImpl_Factory implements Factory<UserRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<AppDatabase> databaseProvider;

  public UserRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<AppDatabase> databaseProvider) {
    this.firestoreProvider = firestoreProvider;
    this.databaseProvider = databaseProvider;
  }

  @Override
  public UserRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), databaseProvider.get());
  }

  public static UserRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<AppDatabase> databaseProvider) {
    return new UserRepositoryImpl_Factory(firestoreProvider, databaseProvider);
  }

  public static UserRepositoryImpl newInstance(FirebaseFirestore firestore, AppDatabase database) {
    return new UserRepositoryImpl(firestore, database);
  }
}
