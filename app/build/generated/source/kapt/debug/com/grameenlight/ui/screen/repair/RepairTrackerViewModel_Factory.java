package com.grameenlight.ui.screen.repair;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetComplaintsByUserUseCase;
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
public final class RepairTrackerViewModel_Factory implements Factory<RepairTrackerViewModel> {
  private final Provider<GetComplaintsByUserUseCase> getComplaintsByUserUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public RepairTrackerViewModel_Factory(
      Provider<GetComplaintsByUserUseCase> getComplaintsByUserUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.getComplaintsByUserUseCaseProvider = getComplaintsByUserUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public RepairTrackerViewModel get() {
    return newInstance(getComplaintsByUserUseCaseProvider.get(), authProvider.get());
  }

  public static RepairTrackerViewModel_Factory create(
      Provider<GetComplaintsByUserUseCase> getComplaintsByUserUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new RepairTrackerViewModel_Factory(getComplaintsByUserUseCaseProvider, authProvider);
  }

  public static RepairTrackerViewModel newInstance(
      GetComplaintsByUserUseCase getComplaintsByUserUseCase, FirebaseAuth auth) {
    return new RepairTrackerViewModel(getComplaintsByUserUseCase, auth);
  }
}
