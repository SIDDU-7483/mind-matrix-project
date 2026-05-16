package com.grameenlight.ui.screen.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.di.ActivityProvider;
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
public final class PhoneOtpViewModel_Factory implements Factory<PhoneOtpViewModel> {
  private final Provider<FirebaseAuth> authProvider;

  private final Provider<ActivityProvider> activityProvider;

  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  public PhoneOtpViewModel_Factory(Provider<FirebaseAuth> authProvider,
      Provider<ActivityProvider> activityProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider) {
    this.authProvider = authProvider;
    this.activityProvider = activityProvider;
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
  }

  @Override
  public PhoneOtpViewModel get() {
    return newInstance(authProvider.get(), activityProvider.get(), getUserProfileUseCaseProvider.get());
  }

  public static PhoneOtpViewModel_Factory create(Provider<FirebaseAuth> authProvider,
      Provider<ActivityProvider> activityProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider) {
    return new PhoneOtpViewModel_Factory(authProvider, activityProvider, getUserProfileUseCaseProvider);
  }

  public static PhoneOtpViewModel newInstance(FirebaseAuth auth, ActivityProvider activityProvider,
      GetUserProfileUseCase getUserProfileUseCase) {
    return new PhoneOtpViewModel(auth, activityProvider, getUserProfileUseCase);
  }
}
