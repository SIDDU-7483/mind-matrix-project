package com.grameenlight.ui.screen.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.SaveUserProfileUseCase;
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
public final class ProfileSetupViewModel_Factory implements Factory<ProfileSetupViewModel> {
  private final Provider<SaveUserProfileUseCase> saveUserProfileUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public ProfileSetupViewModel_Factory(
      Provider<SaveUserProfileUseCase> saveUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.saveUserProfileUseCaseProvider = saveUserProfileUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public ProfileSetupViewModel get() {
    return newInstance(saveUserProfileUseCaseProvider.get(), authProvider.get());
  }

  public static ProfileSetupViewModel_Factory create(
      Provider<SaveUserProfileUseCase> saveUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new ProfileSetupViewModel_Factory(saveUserProfileUseCaseProvider, authProvider);
  }

  public static ProfileSetupViewModel newInstance(SaveUserProfileUseCase saveUserProfileUseCase,
      FirebaseAuth auth) {
    return new ProfileSetupViewModel(saveUserProfileUseCase, auth);
  }
}
