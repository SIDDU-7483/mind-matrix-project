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
public final class SendOtpUseCase_Factory implements Factory<SendOtpUseCase> {
  @Override
  public SendOtpUseCase get() {
    return newInstance();
  }

  public static SendOtpUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SendOtpUseCase newInstance() {
    return new SendOtpUseCase();
  }

  private static final class InstanceHolder {
    private static final SendOtpUseCase_Factory INSTANCE = new SendOtpUseCase_Factory();
  }
}
