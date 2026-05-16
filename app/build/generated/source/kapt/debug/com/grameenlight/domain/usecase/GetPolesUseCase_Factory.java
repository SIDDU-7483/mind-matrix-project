package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.PoleRepository;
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
public final class GetPolesUseCase_Factory implements Factory<GetPolesUseCase> {
  private final Provider<PoleRepository> poleRepositoryProvider;

  public GetPolesUseCase_Factory(Provider<PoleRepository> poleRepositoryProvider) {
    this.poleRepositoryProvider = poleRepositoryProvider;
  }

  @Override
  public GetPolesUseCase get() {
    return newInstance(poleRepositoryProvider.get());
  }

  public static GetPolesUseCase_Factory create(Provider<PoleRepository> poleRepositoryProvider) {
    return new GetPolesUseCase_Factory(poleRepositoryProvider);
  }

  public static GetPolesUseCase newInstance(PoleRepository poleRepository) {
    return new GetPolesUseCase(poleRepository);
  }
}
