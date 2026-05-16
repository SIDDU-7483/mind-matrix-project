package com.grameenlight.ui.screen.map;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetPolesUseCase;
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
public final class PoleMapViewModel_Factory implements Factory<PoleMapViewModel> {
  private final Provider<GetPolesUseCase> getPolesUseCaseProvider;

  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public PoleMapViewModel_Factory(Provider<GetPolesUseCase> getPolesUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.getPolesUseCaseProvider = getPolesUseCaseProvider;
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public PoleMapViewModel get() {
    return newInstance(getPolesUseCaseProvider.get(), getUserProfileUseCaseProvider.get(), authProvider.get());
  }

  public static PoleMapViewModel_Factory create(Provider<GetPolesUseCase> getPolesUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new PoleMapViewModel_Factory(getPolesUseCaseProvider, getUserProfileUseCaseProvider, authProvider);
  }

  public static PoleMapViewModel newInstance(GetPolesUseCase getPolesUseCase,
      GetUserProfileUseCase getUserProfileUseCase, FirebaseAuth auth) {
    return new PoleMapViewModel(getPolesUseCase, getUserProfileUseCase, auth);
  }
}
