package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.AuthRepository;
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
public final class SignInEmailUseCase_Factory implements Factory<SignInEmailUseCase> {
  private final Provider<AuthRepository> authRepositoryProvider;

  public SignInEmailUseCase_Factory(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public SignInEmailUseCase get() {
    return newInstance(authRepositoryProvider.get());
  }

  public static SignInEmailUseCase_Factory create(Provider<AuthRepository> authRepositoryProvider) {
    return new SignInEmailUseCase_Factory(authRepositoryProvider);
  }

  public static SignInEmailUseCase newInstance(AuthRepository authRepository) {
    return new SignInEmailUseCase(authRepository);
  }
}
