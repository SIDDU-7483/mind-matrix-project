package com.grameenlight.data.repository;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ThemeRepositoryImpl_Factory implements Factory<ThemeRepositoryImpl> {
  private final Provider<Context> contextProvider;

  public ThemeRepositoryImpl_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ThemeRepositoryImpl get() {
    return newInstance(contextProvider.get());
  }

  public static ThemeRepositoryImpl_Factory create(Provider<Context> contextProvider) {
    return new ThemeRepositoryImpl_Factory(contextProvider);
  }

  public static ThemeRepositoryImpl newInstance(Context context) {
    return new ThemeRepositoryImpl(context);
  }
}
