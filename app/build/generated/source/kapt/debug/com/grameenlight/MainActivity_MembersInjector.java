package com.grameenlight;

import com.grameenlight.di.ActivityProvider;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<ActivityProvider> activityProvider;

  public MainActivity_MembersInjector(Provider<ActivityProvider> activityProvider) {
    this.activityProvider = activityProvider;
  }

  public static MembersInjector<MainActivity> create(Provider<ActivityProvider> activityProvider) {
    return new MainActivity_MembersInjector(activityProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectActivityProvider(instance, activityProvider.get());
  }

  @InjectedFieldSignature("com.grameenlight.MainActivity.activityProvider")
  public static void injectActivityProvider(MainActivity instance,
      ActivityProvider activityProvider) {
    instance.activityProvider = activityProvider;
  }
}
