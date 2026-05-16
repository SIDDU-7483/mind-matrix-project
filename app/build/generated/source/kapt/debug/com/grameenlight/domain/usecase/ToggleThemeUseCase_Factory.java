package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.ThemeRepository;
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
public final class ToggleThemeUseCase_Factory implements Factory<ToggleThemeUseCase> {
  private final Provider<ThemeRepository> themeRepositoryProvider;

  public ToggleThemeUseCase_Factory(Provider<ThemeRepository> themeRepositoryProvider) {
    this.themeRepositoryProvider = themeRepositoryProvider;
  }

  @Override
  public ToggleThemeUseCase get() {
    return newInstance(themeRepositoryProvider.get());
  }

  public static ToggleThemeUseCase_Factory create(
      Provider<ThemeRepository> themeRepositoryProvider) {
    return new ToggleThemeUseCase_Factory(themeRepositoryProvider);
  }

  public static ToggleThemeUseCase newInstance(ThemeRepository themeRepository) {
    return new ToggleThemeUseCase(themeRepository);
  }
}
