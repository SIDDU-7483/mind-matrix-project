package com.grameenlight.di;

import com.grameenlight.data.local.AppDatabase;
import com.grameenlight.data.local.dao.PoleDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvidePoleDaoFactory implements Factory<PoleDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvidePoleDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PoleDao get() {
    return providePoleDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvidePoleDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvidePoleDaoFactory(databaseProvider);
  }

  public static PoleDao providePoleDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePoleDao(database));
  }
}
