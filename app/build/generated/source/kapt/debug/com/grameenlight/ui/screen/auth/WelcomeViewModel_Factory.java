package com.grameenlight.ui.screen.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.GoogleSignInUseCase;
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
public final class WelcomeViewModel_Factory implements Factory<WelcomeViewModel> {
  private final Provider<GoogleSignInUseCase> googleSignInUseCaseProvider;

  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public WelcomeViewModel_Factory(Provider<GoogleSignInUseCase> googleSignInUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.googleSignInUseCaseProvider = googleSignInUseCaseProvider;
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public WelcomeViewModel get() {
    return newInstance(googleSignInUseCaseProvider.get(), getUserProfileUseCaseProvider.get(), authProvider.get());
  }

  public static WelcomeViewModel_Factory create(
      Provider<GoogleSignInUseCase> googleSignInUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new WelcomeViewModel_Factory(googleSignInUseCaseProvider, getUserProfileUseCaseProvider, authProvider);
  }

  public static WelcomeViewModel newInstance(GoogleSignInUseCase googleSignInUseCase,
      GetUserProfileUseCase getUserProfileUseCase, FirebaseAuth auth) {
    return new WelcomeViewModel(googleSignInUseCase, getUserProfileUseCase, auth);
  }
}
