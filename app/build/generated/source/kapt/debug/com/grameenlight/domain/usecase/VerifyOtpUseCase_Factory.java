package com.grameenlight.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class VerifyOtpUseCase_Factory implements Factory<VerifyOtpUseCase> {
  @Override
  public VerifyOtpUseCase get() {
    return newInstance();
  }

  public static VerifyOtpUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static VerifyOtpUseCase newInstance() {
    return new VerifyOtpUseCase();
  }

  private static final class InstanceHolder {
    private static final VerifyOtpUseCase_Factory INSTANCE = new VerifyOtpUseCase_Factory();
  }
}
