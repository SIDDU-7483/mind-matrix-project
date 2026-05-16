package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.AuthRepository;
import com.grameenlight.domain.repository.UserRepository;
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
public final class DeleteAccountUseCase_Factory implements Factory<DeleteAccountUseCase> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public DeleteAccountUseCase_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public DeleteAccountUseCase get() {
    return newInstance(authRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static DeleteAccountUseCase_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new DeleteAccountUseCase_Factory(authRepositoryProvider, userRepositoryProvider);
  }

  public static DeleteAccountUseCase newInstance(AuthRepository authRepository,
      UserRepository userRepository) {
    return new DeleteAccountUseCase(authRepository, userRepository);
  }
}
