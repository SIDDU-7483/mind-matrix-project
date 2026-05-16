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
public final class GetComplaintsByUserUseCase_Factory implements Factory<GetComplaintsByUserUseCase> {
  private final Provider<ComplaintRepository> complaintRepositoryProvider;

  public GetComplaintsByUserUseCase_Factory(
      Provider<ComplaintRepository> complaintRepositoryProvider) {
    this.complaintRepositoryProvider = complaintRepositoryProvider;
  }

  @Override
  public GetComplaintsByUserUseCase get() {
    return newInstance(complaintRepositoryProvider.get());
  }

  public static GetComplaintsByUserUseCase_Factory create(
      Provider<ComplaintRepository> complaintRepositoryProvider) {
    return new GetComplaintsByUserUseCase_Factory(complaintRepositoryProvider);
  }

  public static GetComplaintsByUserUseCase newInstance(ComplaintRepository complaintRepository) {
    return new GetComplaintsByUserUseCase(complaintRepository);
  }
}
