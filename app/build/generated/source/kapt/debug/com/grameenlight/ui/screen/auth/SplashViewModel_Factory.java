package com.grameenlight.ui.screen.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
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
public final class SplashViewModel_Factory implements Factory<SplashViewModel> {
  private final Provider<FirebaseAuth> authProvider;

  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  public SplashViewModel_Factory(Provider<FirebaseAuth> authProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider) {
    this.authProvider = authProvider;
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
  }

  @Override
  public SplashViewModel get() {
    return newInstance(authProvider.get(), getUserProfileUseCaseProvider.get());
  }

  public static SplashViewModel_Factory create(Provider<FirebaseAuth> authProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider) {
    return new SplashViewModel_Factory(authProvider, getUserProfileUseCaseProvider);
  }

  public static SplashViewModel newInstance(FirebaseAuth auth,
      GetUserProfileUseCase getUserProfileUseCase) {
    return new SplashViewModel(auth, getUserProfileUseCase);
  }
}
