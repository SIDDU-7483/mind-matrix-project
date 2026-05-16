package com.grameenlight.domain.usecase;

import com.grameenlight.domain.repository.ComplaintRepository;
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
public final class SubmitComplaintUseCase_Factory implements Factory<SubmitComplaintUseCase> {
  private final Provider<ComplaintRepository> complaintRepositoryProvider;

  public SubmitComplaintUseCase_Factory(Provider<ComplaintRepository> complaintRepositoryProvider) {
    this.complaintRepositoryProvider = complaintRepositoryProvider;
  }

  @Override
  public SubmitComplaintUseCase get() {
    return newInstance(complaintRepositoryProvider.get());
  }

  public static SubmitComplaintUseCase_Factory create(
      Provider<ComplaintRepository> complaintRepositoryProvider) {
    return new SubmitComplaintUseCase_Factory(complaintRepositoryProvider);
  }

  public static SubmitComplaintUseCase newInstance(ComplaintRepository complaintRepository) {
    return new SubmitComplaintUseCase(complaintRepository);
  }
}
