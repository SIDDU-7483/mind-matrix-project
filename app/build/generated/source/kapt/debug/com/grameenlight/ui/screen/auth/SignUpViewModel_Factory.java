package com.grameenlight.ui.screen.auth;

import com.grameenlight.domain.usecase.SignUpEmailUseCase;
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
public final class SignUpViewModel_Factory implements Factory<SignUpViewModel> {
  private final Provider<SignUpEmailUseCase> signUpEmailUseCaseProvider;

  public SignUpViewModel_Factory(Provider<SignUpEmailUseCase> signUpEmailUseCaseProvider) {
    this.signUpEmailUseCaseProvider = signUpEmailUseCaseProvider;
  }

  @Override
  public SignUpViewModel get() {
    return newInstance(signUpEmailUseCaseProvider.get());
  }

  public static SignUpViewModel_Factory create(
      Provider<SignUpEmailUseCase> signUpEmailUseCaseProvider) {
    return new SignUpViewModel_Factory(signUpEmailUseCaseProvider);
  }

  public static SignUpViewModel newInstance(SignUpEmailUseCase signUpEmailUseCase) {
    return new SignUpViewModel(signUpEmailUseCase);
  }
}
