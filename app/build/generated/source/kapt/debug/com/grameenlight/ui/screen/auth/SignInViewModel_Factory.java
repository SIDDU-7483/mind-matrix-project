package com.grameenlight.ui.screen.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.SignInEmailUseCase;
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
public final class SignInViewModel_Factory implements Factory<SignInViewModel> {
  private final Provider<SignInEmailUseCase> signInEmailUseCaseProvider;

  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public SignInViewModel_Factory(Provider<SignInEmailUseCase> signInEmailUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.signInEmailUseCaseProvider = signInEmailUseCaseProvider;
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public SignInViewModel get() {
    return newInstance(signInEmailUseCaseProvider.get(), getUserProfileUseCaseProvider.get(), authProvider.get());
  }

  public static SignInViewModel_Factory create(
      Provider<SignInEmailUseCase> signInEmailUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new SignInViewModel_Factory(signInEmailUseCaseProvider, getUserProfileUseCaseProvider, authProvider);
  }

  public static SignInViewModel newInstance(SignInEmailUseCase signInEmailUseCase,
      GetUserProfileUseCase getUserProfileUseCase, FirebaseAuth auth) {
    return new SignInViewModel(signInEmailUseCase, getUserProfileUseCase, auth);
  }
}
