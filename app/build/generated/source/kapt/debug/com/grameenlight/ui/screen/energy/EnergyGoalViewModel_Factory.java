package com.grameenlight.ui.screen.energy;

import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetEnergyStatsUseCase;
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
public final class EnergyGoalViewModel_Factory implements Factory<EnergyGoalViewModel> {
  private final Provider<GetEnergyStatsUseCase> getEnergyStatsUseCaseProvider;

  private final Provider<FirebaseAuth> authProvider;

  public EnergyGoalViewModel_Factory(Provider<GetEnergyStatsUseCase> getEnergyStatsUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    this.getEnergyStatsUseCaseProvider = getEnergyStatsUseCaseProvider;
    this.authProvider = authProvider;
  }

  @Override
  public EnergyGoalViewModel get() {
    return newInstance(getEnergyStatsUseCaseProvider.get(), authProvider.get());
  }

  public static EnergyGoalViewModel_Factory create(
      Provider<GetEnergyStatsUseCase> getEnergyStatsUseCaseProvider,
      Provider<FirebaseAuth> authProvider) {
    return new EnergyGoalViewModel_Factory(getEnergyStatsUseCaseProvider, authProvider);
  }

  public static EnergyGoalViewModel newInstance(GetEnergyStatsUseCase getEnergyStatsUseCase,
      FirebaseAuth auth) {
    return new EnergyGoalViewModel(getEnergyStatsUseCase, auth);
  }
}
