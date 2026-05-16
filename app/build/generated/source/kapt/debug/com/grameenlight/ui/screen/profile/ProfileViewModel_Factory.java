package com.grameenlight.ui.screen.profile;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.repository.UserRepository;
import com.grameenlight.domain.usecase.DeleteAccountUseCase;
import com.grameenlight.domain.usecase.GetEnergyStatsUseCase;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.SignOutUseCase;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  private final Provider<GetEnergyStatsUseCase> getEnergyStatsUseCaseProvider;

  private final Provider<SignOutUseCase> signOutUseCaseProvider;

  private final Provider<DeleteAccountUseCase> deleteAccountUseCaseProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<FirebaseAuth> authProvider;

  public ProfileViewModel_Factory(Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<GetEnergyStatsUseCase> getEnergyStatsUseCaseProvider,
      Provider<SignOutUseCase> signOutUseCaseProvider,
      Provider<DeleteAccountUseCase> deleteAccountUseCaseProvider,
      Provider<UserRepository> userRepositoryProvider, Provider<FirebaseAuth> authProvider) {
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
    this.getEnergyStatsUseCaseProvider = getEnergyStatsUseCaseProvider;
    this.signOutUseCaseProvider = signOutUseCaseProvider;
    this.deleteAccountUseCaseProvider = deleteAccountUseCaseProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.authProvider = authProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(getUserProfileUseCaseProvider.get(), getEnergyStatsUseCaseProvider.get(), signOutUseCaseProvider.get(), deleteAccountUseCaseProvider.get(), userRepositoryProvider.get(), authProvider.get());
  }

  public static ProfileViewModel_Factory create(
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<GetEnergyStatsUseCase> getEnergyStatsUseCaseProvider,
      Provider<SignOutUseCase> signOutUseCaseProvider,
      Provider<DeleteAccountUseCase> deleteAccountUseCaseProvider,
      Provider<UserRepository> userRepositoryProvider, Provider<FirebaseAuth> authProvider) {
    return new ProfileViewModel_Factory(getUserProfileUseCaseProvider, getEnergyStatsUseCaseProvider, signOutUseCaseProvider, deleteAccountUseCaseProvider, userRepositoryProvider, authProvider);
  }

  public static ProfileViewModel newInstance(GetUserProfileUseCase getUserProfileUseCase,
      GetEnergyStatsUseCase getEnergyStatsUseCase, SignOutUseCase signOutUseCase,
      DeleteAccountUseCase deleteAccountUseCase, UserRepository userRepository, FirebaseAuth auth) {
    return new ProfileViewModel(getUserProfileUseCase, getEnergyStatsUseCase, signOutUseCase, deleteAccountUseCase, userRepository, auth);
  }
}
