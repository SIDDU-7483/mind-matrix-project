package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.EnergyRepository;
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
public final class GetEnergyStatsUseCase_Factory implements Factory<GetEnergyStatsUseCase> {
  private final Provider<EnergyRepository> energyRepositoryProvider;

  public GetEnergyStatsUseCase_Factory(Provider<EnergyRepository> energyRepositoryProvider) {
    this.energyRepositoryProvider = energyRepositoryProvider;
  }

  @Override
  public GetEnergyStatsUseCase get() {
    return newInstance(energyRepositoryProvider.get());
  }

  public static GetEnergyStatsUseCase_Factory create(
      Provider<EnergyRepository> energyRepositoryProvider) {
    return new GetEnergyStatsUseCase_Factory(energyRepositoryProvider);
  }

  public static GetEnergyStatsUseCase newInstance(EnergyRepository energyRepository) {
    return new GetEnergyStatsUseCase(energyRepository);
  }
}
