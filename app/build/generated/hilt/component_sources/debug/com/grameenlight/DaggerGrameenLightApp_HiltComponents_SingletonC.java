package com.grameenlight;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.grameenlight.data.local.AppDatabase;
import com.grameenlight.data.local.dao.PoleDao;
import com.grameenlight.data.repository.AuthRepositoryImpl;
import com.grameenlight.data.repository.ComplaintRepositoryImpl;
import com.grameenlight.data.repository.EnergyRepositoryImpl;
import com.grameenlight.data.repository.PoleRepositoryImpl;
import com.grameenlight.data.repository.UserRepositoryImpl;
import com.grameenlight.di.ActivityModule_ProvideActivityProviderFactory;
import com.grameenlight.di.ActivityProvider;
import com.grameenlight.di.DatabaseModule_ProvideDatabaseFactory;
import com.grameenlight.di.DatabaseModule_ProvidePoleDaoFactory;
import com.grameenlight.di.FirebaseModule_ProvideFirebaseAuthFactory;
import com.grameenlight.di.FirebaseModule_ProvideFirebaseFirestoreFactory;
import com.grameenlight.domain.repository.AuthRepository;
import com.grameenlight.domain.repository.ComplaintRepository;
import com.grameenlight.domain.repository.EnergyRepository;
import com.grameenlight.domain.repository.PoleRepository;
import com.grameenlight.domain.repository.UserRepository;
import com.grameenlight.domain.usecase.DeleteAccountUseCase;
import com.grameenlight.domain.usecase.GetComplaintsByUserUseCase;
import com.grameenlight.domain.usecase.GetEnergyStatsUseCase;
import com.grameenlight.domain.usecase.GetPolesUseCase;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.GoogleSignInUseCase;
import com.grameenlight.domain.usecase.SaveUserProfileUseCase;
import com.grameenlight.domain.usecase.SignInEmailUseCase;
import com.grameenlight.domain.usecase.SignOutUseCase;
import com.grameenlight.domain.usecase.SignUpEmailUseCase;
import com.grameenlight.domain.usecase.SubmitComplaintUseCase;
import com.grameenlight.ui.screen.auth.PhoneOtpViewModel;
import com.grameenlight.ui.screen.auth.PhoneOtpViewModel_HiltModules;
import com.grameenlight.ui.screen.auth.ProfileSetupViewModel;
import com.grameenlight.ui.screen.auth.ProfileSetupViewModel_HiltModules;
import com.grameenlight.ui.screen.auth.SignInViewModel;
import com.grameenlight.ui.screen.auth.SignInViewModel_HiltModules;
import com.grameenlight.ui.screen.auth.SignUpViewModel;
import com.grameenlight.ui.screen.auth.SignUpViewModel_HiltModules;
import com.grameenlight.ui.screen.auth.SplashViewModel;
import com.grameenlight.ui.screen.auth.SplashViewModel_HiltModules;
import com.grameenlight.ui.screen.auth.WelcomeViewModel;
import com.grameenlight.ui.screen.auth.WelcomeViewModel_HiltModules;
import com.grameenlight.ui.screen.energy.EnergyGoalViewModel;
import com.grameenlight.ui.screen.energy.EnergyGoalViewModel_HiltModules;
import com.grameenlight.ui.screen.map.PoleMapViewModel;
import com.grameenlight.ui.screen.map.PoleMapViewModel_HiltModules;
import com.grameenlight.ui.screen.profile.ProfileViewModel;
import com.grameenlight.ui.screen.profile.ProfileViewModel_HiltModules;
import com.grameenlight.ui.screen.repair.RepairTrackerViewModel;
import com.grameenlight.ui.screen.repair.RepairTrackerViewModel_HiltModules;
import com.grameenlight.ui.screen.report.QuickReportViewModel;
import com.grameenlight.ui.screen.report.QuickReportViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerGrameenLightApp_HiltComponents_SingletonC {
  private DaggerGrameenLightApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public GrameenLightApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements GrameenLightApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements GrameenLightApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements GrameenLightApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements GrameenLightApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements GrameenLightApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements GrameenLightApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements GrameenLightApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public GrameenLightApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends GrameenLightApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends GrameenLightApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends GrameenLightApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends GrameenLightApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(11).put(LazyClassKeyProvider.com_grameenlight_ui_screen_energy_EnergyGoalViewModel, EnergyGoalViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_PhoneOtpViewModel, PhoneOtpViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_map_PoleMapViewModel, PoleMapViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_ProfileSetupViewModel, ProfileSetupViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_report_QuickReportViewModel, QuickReportViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_repair_RepairTrackerViewModel, RepairTrackerViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_SignInViewModel, SignInViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_SignUpViewModel, SignUpViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_WelcomeViewModel, WelcomeViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectActivityProvider(instance, singletonCImpl.provideActivityProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_grameenlight_ui_screen_auth_ProfileSetupViewModel = "com.grameenlight.ui.screen.auth.ProfileSetupViewModel";

      static String com_grameenlight_ui_screen_profile_ProfileViewModel = "com.grameenlight.ui.screen.profile.ProfileViewModel";

      static String com_grameenlight_ui_screen_auth_WelcomeViewModel = "com.grameenlight.ui.screen.auth.WelcomeViewModel";

      static String com_grameenlight_ui_screen_auth_PhoneOtpViewModel = "com.grameenlight.ui.screen.auth.PhoneOtpViewModel";

      static String com_grameenlight_ui_screen_auth_SignInViewModel = "com.grameenlight.ui.screen.auth.SignInViewModel";

      static String com_grameenlight_ui_screen_energy_EnergyGoalViewModel = "com.grameenlight.ui.screen.energy.EnergyGoalViewModel";

      static String com_grameenlight_ui_screen_map_PoleMapViewModel = "com.grameenlight.ui.screen.map.PoleMapViewModel";

      static String com_grameenlight_ui_screen_auth_SplashViewModel = "com.grameenlight.ui.screen.auth.SplashViewModel";

      static String com_grameenlight_ui_screen_auth_SignUpViewModel = "com.grameenlight.ui.screen.auth.SignUpViewModel";

      static String com_grameenlight_ui_screen_report_QuickReportViewModel = "com.grameenlight.ui.screen.report.QuickReportViewModel";

      static String com_grameenlight_ui_screen_repair_RepairTrackerViewModel = "com.grameenlight.ui.screen.repair.RepairTrackerViewModel";

      @KeepFieldType
      ProfileSetupViewModel com_grameenlight_ui_screen_auth_ProfileSetupViewModel2;

      @KeepFieldType
      ProfileViewModel com_grameenlight_ui_screen_profile_ProfileViewModel2;

      @KeepFieldType
      WelcomeViewModel com_grameenlight_ui_screen_auth_WelcomeViewModel2;

      @KeepFieldType
      PhoneOtpViewModel com_grameenlight_ui_screen_auth_PhoneOtpViewModel2;

      @KeepFieldType
      SignInViewModel com_grameenlight_ui_screen_auth_SignInViewModel2;

      @KeepFieldType
      EnergyGoalViewModel com_grameenlight_ui_screen_energy_EnergyGoalViewModel2;

      @KeepFieldType
      PoleMapViewModel com_grameenlight_ui_screen_map_PoleMapViewModel2;

      @KeepFieldType
      SplashViewModel com_grameenlight_ui_screen_auth_SplashViewModel2;

      @KeepFieldType
      SignUpViewModel com_grameenlight_ui_screen_auth_SignUpViewModel2;

      @KeepFieldType
      QuickReportViewModel com_grameenlight_ui_screen_report_QuickReportViewModel2;

      @KeepFieldType
      RepairTrackerViewModel com_grameenlight_ui_screen_repair_RepairTrackerViewModel2;
    }
  }

  private static final class ViewModelCImpl extends GrameenLightApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<EnergyGoalViewModel> energyGoalViewModelProvider;

    private Provider<PhoneOtpViewModel> phoneOtpViewModelProvider;

    private Provider<PoleMapViewModel> poleMapViewModelProvider;

    private Provider<ProfileSetupViewModel> profileSetupViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<QuickReportViewModel> quickReportViewModelProvider;

    private Provider<RepairTrackerViewModel> repairTrackerViewModelProvider;

    private Provider<SignInViewModel> signInViewModelProvider;

    private Provider<SignUpViewModel> signUpViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private Provider<WelcomeViewModel> welcomeViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private GetEnergyStatsUseCase getEnergyStatsUseCase() {
      return new GetEnergyStatsUseCase(singletonCImpl.bindEnergyRepositoryProvider.get());
    }

    private GetUserProfileUseCase getUserProfileUseCase() {
      return new GetUserProfileUseCase(singletonCImpl.bindUserRepositoryProvider.get());
    }

    private GetPolesUseCase getPolesUseCase() {
      return new GetPolesUseCase(singletonCImpl.bindPoleRepositoryProvider.get());
    }

    private SaveUserProfileUseCase saveUserProfileUseCase() {
      return new SaveUserProfileUseCase(singletonCImpl.bindUserRepositoryProvider.get());
    }

    private SignOutUseCase signOutUseCase() {
      return new SignOutUseCase(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get());
    }

    private DeleteAccountUseCase deleteAccountUseCase() {
      return new DeleteAccountUseCase(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get());
    }

    private SubmitComplaintUseCase submitComplaintUseCase() {
      return new SubmitComplaintUseCase(singletonCImpl.bindComplaintRepositoryProvider.get());
    }

    private GetComplaintsByUserUseCase getComplaintsByUserUseCase() {
      return new GetComplaintsByUserUseCase(singletonCImpl.bindComplaintRepositoryProvider.get());
    }

    private SignInEmailUseCase signInEmailUseCase() {
      return new SignInEmailUseCase(singletonCImpl.bindAuthRepositoryProvider.get());
    }

    private SignUpEmailUseCase signUpEmailUseCase() {
      return new SignUpEmailUseCase(singletonCImpl.bindAuthRepositoryProvider.get());
    }

    private GoogleSignInUseCase googleSignInUseCase() {
      return new GoogleSignInUseCase(singletonCImpl.bindAuthRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.energyGoalViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.phoneOtpViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.poleMapViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.profileSetupViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.quickReportViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.repairTrackerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.signInViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.signUpViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.welcomeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(11).put(LazyClassKeyProvider.com_grameenlight_ui_screen_energy_EnergyGoalViewModel, ((Provider) energyGoalViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_PhoneOtpViewModel, ((Provider) phoneOtpViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_map_PoleMapViewModel, ((Provider) poleMapViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_ProfileSetupViewModel, ((Provider) profileSetupViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_report_QuickReportViewModel, ((Provider) quickReportViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_repair_RepairTrackerViewModel, ((Provider) repairTrackerViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_SignInViewModel, ((Provider) signInViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_SignUpViewModel, ((Provider) signUpViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_SplashViewModel, ((Provider) splashViewModelProvider)).put(LazyClassKeyProvider.com_grameenlight_ui_screen_auth_WelcomeViewModel, ((Provider) welcomeViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_grameenlight_ui_screen_auth_PhoneOtpViewModel = "com.grameenlight.ui.screen.auth.PhoneOtpViewModel";

      static String com_grameenlight_ui_screen_repair_RepairTrackerViewModel = "com.grameenlight.ui.screen.repair.RepairTrackerViewModel";

      static String com_grameenlight_ui_screen_report_QuickReportViewModel = "com.grameenlight.ui.screen.report.QuickReportViewModel";

      static String com_grameenlight_ui_screen_auth_WelcomeViewModel = "com.grameenlight.ui.screen.auth.WelcomeViewModel";

      static String com_grameenlight_ui_screen_auth_SplashViewModel = "com.grameenlight.ui.screen.auth.SplashViewModel";

      static String com_grameenlight_ui_screen_auth_SignInViewModel = "com.grameenlight.ui.screen.auth.SignInViewModel";

      static String com_grameenlight_ui_screen_auth_SignUpViewModel = "com.grameenlight.ui.screen.auth.SignUpViewModel";

      static String com_grameenlight_ui_screen_profile_ProfileViewModel = "com.grameenlight.ui.screen.profile.ProfileViewModel";

      static String com_grameenlight_ui_screen_energy_EnergyGoalViewModel = "com.grameenlight.ui.screen.energy.EnergyGoalViewModel";

      static String com_grameenlight_ui_screen_map_PoleMapViewModel = "com.grameenlight.ui.screen.map.PoleMapViewModel";

      static String com_grameenlight_ui_screen_auth_ProfileSetupViewModel = "com.grameenlight.ui.screen.auth.ProfileSetupViewModel";

      @KeepFieldType
      PhoneOtpViewModel com_grameenlight_ui_screen_auth_PhoneOtpViewModel2;

      @KeepFieldType
      RepairTrackerViewModel com_grameenlight_ui_screen_repair_RepairTrackerViewModel2;

      @KeepFieldType
      QuickReportViewModel com_grameenlight_ui_screen_report_QuickReportViewModel2;

      @KeepFieldType
      WelcomeViewModel com_grameenlight_ui_screen_auth_WelcomeViewModel2;

      @KeepFieldType
      SplashViewModel com_grameenlight_ui_screen_auth_SplashViewModel2;

      @KeepFieldType
      SignInViewModel com_grameenlight_ui_screen_auth_SignInViewModel2;

      @KeepFieldType
      SignUpViewModel com_grameenlight_ui_screen_auth_SignUpViewModel2;

      @KeepFieldType
      ProfileViewModel com_grameenlight_ui_screen_profile_ProfileViewModel2;

      @KeepFieldType
      EnergyGoalViewModel com_grameenlight_ui_screen_energy_EnergyGoalViewModel2;

      @KeepFieldType
      PoleMapViewModel com_grameenlight_ui_screen_map_PoleMapViewModel2;

      @KeepFieldType
      ProfileSetupViewModel com_grameenlight_ui_screen_auth_ProfileSetupViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.grameenlight.ui.screen.energy.EnergyGoalViewModel 
          return (T) new EnergyGoalViewModel(viewModelCImpl.getEnergyStatsUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 1: // com.grameenlight.ui.screen.auth.PhoneOtpViewModel 
          return (T) new PhoneOtpViewModel(singletonCImpl.provideFirebaseAuthProvider.get(), singletonCImpl.provideActivityProvider.get(), viewModelCImpl.getUserProfileUseCase());

          case 2: // com.grameenlight.ui.screen.map.PoleMapViewModel 
          return (T) new PoleMapViewModel(viewModelCImpl.getPolesUseCase(), viewModelCImpl.getUserProfileUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 3: // com.grameenlight.ui.screen.auth.ProfileSetupViewModel 
          return (T) new ProfileSetupViewModel(viewModelCImpl.saveUserProfileUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 4: // com.grameenlight.ui.screen.profile.ProfileViewModel 
          return (T) new ProfileViewModel(viewModelCImpl.getUserProfileUseCase(), viewModelCImpl.getEnergyStatsUseCase(), viewModelCImpl.signOutUseCase(), viewModelCImpl.deleteAccountUseCase(), singletonCImpl.bindUserRepositoryProvider.get(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 5: // com.grameenlight.ui.screen.report.QuickReportViewModel 
          return (T) new QuickReportViewModel(viewModelCImpl.submitComplaintUseCase(), viewModelCImpl.getUserProfileUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 6: // com.grameenlight.ui.screen.repair.RepairTrackerViewModel 
          return (T) new RepairTrackerViewModel(viewModelCImpl.getComplaintsByUserUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 7: // com.grameenlight.ui.screen.auth.SignInViewModel 
          return (T) new SignInViewModel(viewModelCImpl.signInEmailUseCase(), viewModelCImpl.getUserProfileUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 8: // com.grameenlight.ui.screen.auth.SignUpViewModel 
          return (T) new SignUpViewModel(viewModelCImpl.signUpEmailUseCase());

          case 9: // com.grameenlight.ui.screen.auth.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.provideFirebaseAuthProvider.get(), viewModelCImpl.getUserProfileUseCase());

          case 10: // com.grameenlight.ui.screen.auth.WelcomeViewModel 
          return (T) new WelcomeViewModel(viewModelCImpl.googleSignInUseCase(), viewModelCImpl.getUserProfileUseCase(), singletonCImpl.provideFirebaseAuthProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends GrameenLightApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends GrameenLightApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends GrameenLightApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<ActivityProvider> provideActivityProvider;

    private Provider<FirebaseFirestore> provideFirebaseFirestoreProvider;

    private Provider<EnergyRepositoryImpl> energyRepositoryImplProvider;

    private Provider<EnergyRepository> bindEnergyRepositoryProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<UserRepositoryImpl> userRepositoryImplProvider;

    private Provider<UserRepository> bindUserRepositoryProvider;

    private Provider<PoleRepositoryImpl> poleRepositoryImplProvider;

    private Provider<PoleRepository> bindPoleRepositoryProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<AuthRepository> bindAuthRepositoryProvider;

    private Provider<ComplaintRepositoryImpl> complaintRepositoryImplProvider;

    private Provider<ComplaintRepository> bindComplaintRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private PoleDao poleDao() {
      return DatabaseModule_ProvidePoleDaoFactory.providePoleDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideActivityProvider = DoubleCheck.provider(new SwitchingProvider<ActivityProvider>(singletonCImpl, 0));
      this.provideFirebaseFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 2));
      this.energyRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 1);
      this.bindEnergyRepositoryProvider = DoubleCheck.provider((Provider) energyRepositoryImplProvider);
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 3));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 5));
      this.userRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 4);
      this.bindUserRepositoryProvider = DoubleCheck.provider((Provider) userRepositoryImplProvider);
      this.poleRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 6);
      this.bindPoleRepositoryProvider = DoubleCheck.provider((Provider) poleRepositoryImplProvider);
      this.authRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 7);
      this.bindAuthRepositoryProvider = DoubleCheck.provider((Provider) authRepositoryImplProvider);
      this.complaintRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 8);
      this.bindComplaintRepositoryProvider = DoubleCheck.provider((Provider) complaintRepositoryImplProvider);
    }

    @Override
    public void injectGrameenLightApp(GrameenLightApp grameenLightApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.grameenlight.di.ActivityProvider 
          return (T) ActivityModule_ProvideActivityProviderFactory.provideActivityProvider();

          case 1: // com.grameenlight.data.repository.EnergyRepositoryImpl 
          return (T) new EnergyRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 2: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) FirebaseModule_ProvideFirebaseFirestoreFactory.provideFirebaseFirestore();

          case 3: // com.google.firebase.auth.FirebaseAuth 
          return (T) FirebaseModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 4: // com.grameenlight.data.repository.UserRepositoryImpl 
          return (T) new UserRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get(), singletonCImpl.provideDatabaseProvider.get());

          case 5: // com.grameenlight.data.local.AppDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.grameenlight.data.repository.PoleRepositoryImpl 
          return (T) new PoleRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get(), singletonCImpl.poleDao());

          case 7: // com.grameenlight.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(singletonCImpl.provideFirebaseAuthProvider.get());

          case 8: // com.grameenlight.data.repository.ComplaintRepositoryImpl 
          return (T) new ComplaintRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
