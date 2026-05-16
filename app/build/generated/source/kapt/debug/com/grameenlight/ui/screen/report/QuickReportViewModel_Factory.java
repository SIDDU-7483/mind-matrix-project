package com.grameenlight.ui.screen.report;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.SubmitComplaintUseCase;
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
public final class QuickReportViewModel_Factory implements Factory<QuickReportViewModel> {
  private final Provider<SubmitComplaintUseCase> submitComplaintUseCaseProvider;

  private final Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public QuickReportViewModel_Factory(
      Provider<SubmitComplaintUseCase> submitComplaintUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.submitComplaintUseCaseProvider = submitComplaintUseCaseProvider;
    this.getUserProfileUseCaseProvider = getUserProfileUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public QuickReportViewModel get() {
    return newInstance(submitComplaintUseCaseProvider.get(), getUserProfileUseCaseProvider.get(), authProvider.get());
  }

  public static QuickReportViewModel_Factory create(
      Provider<SubmitComplaintUseCase> submitComplaintUseCaseProvider,
      Provider<GetUserProfileUseCase> getUserProfileUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new QuickReportViewModel_Factory(submitComplaintUseCaseProvider, getUserProfileUseCaseProvider, authProvider);
  }

  public static QuickReportViewModel newInstance(SubmitComplaintUseCase submitComplaintUseCase,
      GetUserProfileUseCase getUserProfileUseCase, FirebaseAuth auth) {
    return new QuickReportViewModel(submitComplaintUseCase, getUserProfileUseCase, auth);
  }
}
