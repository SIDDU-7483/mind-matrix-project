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
public final class SignUpEmailUseCase_Factory implements Factory<SignUpEmailUseCase> {
  private final Provider<AuthRepository> authRepositoryProvider;

  public SignUpEmailUseCase_Factory(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public SignUpEmailUseCase get() {
    return newInstance(authRepositoryProvider.get());
  }

  public static SignUpEmailUseCase_Factory create(Provider<AuthRepository> authRepositoryProvider) {
    return new SignUpEmailUseCase_Factory(authRepositoryProvider);
  }

  public static SignUpEmailUseCase newInstance(AuthRepository authRepository) {
    return new SignUpEmailUseCase(authRepository);
  }
}
