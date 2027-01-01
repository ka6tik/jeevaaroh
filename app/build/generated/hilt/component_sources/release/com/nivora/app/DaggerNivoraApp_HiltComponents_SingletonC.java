package com.nivora.app;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.ChallengeDao;
import com.nivora.app.data.db.DoctorDao;
import com.nivora.app.data.db.FoodDatabaseSeeder;
import com.nivora.app.data.db.FoodItemDao;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.db.LabReportDao;
import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.db.NivoraDatabase;
import com.nivora.app.data.db.UserDao;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.di.DatabaseModule_ProvideChallengeDaoFactory;
import com.nivora.app.di.DatabaseModule_ProvideDatabaseFactory;
import com.nivora.app.di.DatabaseModule_ProvideDoctorDaoFactory;
import com.nivora.app.di.DatabaseModule_ProvideFoodItemDaoFactory;
import com.nivora.app.di.DatabaseModule_ProvideFoodLogDaoFactory;
import com.nivora.app.di.DatabaseModule_ProvideLabReportDaoFactory;
import com.nivora.app.di.DatabaseModule_ProvideMeasurementDaoFactory;
import com.nivora.app.di.DatabaseModule_ProvideUserDaoFactory;
import com.nivora.app.di.HealthModule_ProvideHealthConnectManagerFactory;
import com.nivora.app.di.RepositoryModule_ProvideFoodRepositoryFactory;
import com.nivora.app.di.RepositoryModule_ProvideMeasurementRepositoryFactory;
import com.nivora.app.di.RepositoryModule_ProvideUserRepositoryFactory;
import com.nivora.app.di.UseCaseModule_ProvideCalculateMetricsFactory;
import com.nivora.app.di.UseCaseModule_ProvideGetHealthProfileFactory;
import com.nivora.app.di.UseCaseModule_ProvideSaveUserProfileFactory;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import com.nivora.app.domain.usecase.SaveUserProfileUseCase;
import com.nivora.app.health.HealthConnectManager;
import com.nivora.app.ui.auth.AuthViewModel;
import com.nivora.app.ui.auth.AuthViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.challenges.ChallengesViewModel;
import com.nivora.app.ui.challenges.ChallengesViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.doctors.DoctorViewModel;
import com.nivora.app.ui.doctors.DoctorViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.feedback.FeedbackViewModel;
import com.nivora.app.ui.feedback.FeedbackViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.fitness.FitnessViewModel;
import com.nivora.app.ui.fitness.FitnessViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.food.FoodScanViewModel;
import com.nivora.app.ui.food.FoodScanViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.food.FoodViewModel;
import com.nivora.app.ui.food.FoodViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.health.LabReportViewModel;
import com.nivora.app.ui.health.LabReportViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.home.HomeViewModel;
import com.nivora.app.ui.home.HomeViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.hydration.HydrationViewModel;
import com.nivora.app.ui.hydration.HydrationViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.onboarding.OnboardingViewModel;
import com.nivora.app.ui.onboarding.OnboardingViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.profile.ProfileViewModel;
import com.nivora.app.ui.profile.ProfileViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.settings.SettingsViewModel;
import com.nivora.app.ui.settings.SettingsViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.ui.summary.WeeklySummaryViewModel;
import com.nivora.app.ui.summary.WeeklySummaryViewModel_HiltModules_KeyModule_ProvideFactory;
import com.nivora.app.worker.ReminderWorker;
import com.nivora.app.worker.ReminderWorker_AssistedFactory;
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
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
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
    "KotlinInternalInJava"
})
public final class DaggerNivoraApp_HiltComponents_SingletonC {
  private DaggerNivoraApp_HiltComponents_SingletonC() {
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

    public NivoraApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements NivoraApp_HiltComponents.ActivityRetainedC.Builder {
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
    public NivoraApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements NivoraApp_HiltComponents.ActivityC.Builder {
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
    public NivoraApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements NivoraApp_HiltComponents.FragmentC.Builder {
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
    public NivoraApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements NivoraApp_HiltComponents.ViewWithFragmentC.Builder {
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
    public NivoraApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements NivoraApp_HiltComponents.ViewC.Builder {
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
    public NivoraApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements NivoraApp_HiltComponents.ViewModelC.Builder {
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
    public NivoraApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements NivoraApp_HiltComponents.ServiceC.Builder {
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
    public NivoraApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends NivoraApp_HiltComponents.ViewWithFragmentC {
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

  private static final class FragmentCImpl extends NivoraApp_HiltComponents.FragmentC {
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

  private static final class ViewCImpl extends NivoraApp_HiltComponents.ViewC {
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

  private static final class ActivityCImpl extends NivoraApp_HiltComponents.ActivityC {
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
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Set<String> getViewModelKeys() {
      return ImmutableSet.<String>of(AuthViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ChallengesViewModel_HiltModules_KeyModule_ProvideFactory.provide(), DoctorViewModel_HiltModules_KeyModule_ProvideFactory.provide(), FeedbackViewModel_HiltModules_KeyModule_ProvideFactory.provide(), FitnessViewModel_HiltModules_KeyModule_ProvideFactory.provide(), FoodScanViewModel_HiltModules_KeyModule_ProvideFactory.provide(), FoodViewModel_HiltModules_KeyModule_ProvideFactory.provide(), HomeViewModel_HiltModules_KeyModule_ProvideFactory.provide(), HydrationViewModel_HiltModules_KeyModule_ProvideFactory.provide(), LabReportViewModel_HiltModules_KeyModule_ProvideFactory.provide(), OnboardingViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ProfileViewModel_HiltModules_KeyModule_ProvideFactory.provide(), SettingsViewModel_HiltModules_KeyModule_ProvideFactory.provide(), WeeklySummaryViewModel_HiltModules_KeyModule_ProvideFactory.provide());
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
  }

  private static final class ViewModelCImpl extends NivoraApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<ChallengesViewModel> challengesViewModelProvider;

    private Provider<DoctorViewModel> doctorViewModelProvider;

    private Provider<FeedbackViewModel> feedbackViewModelProvider;

    private Provider<FitnessViewModel> fitnessViewModelProvider;

    private Provider<FoodScanViewModel> foodScanViewModelProvider;

    private Provider<FoodViewModel> foodViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<HydrationViewModel> hydrationViewModelProvider;

    private Provider<LabReportViewModel> labReportViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<WeeklySummaryViewModel> weeklySummaryViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.challengesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.doctorViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.feedbackViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.fitnessViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.foodScanViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.foodViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.hydrationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.labReportViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.weeklySummaryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
    }

    @Override
    public Map<String, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(14).put("com.nivora.app.ui.auth.AuthViewModel", ((Provider) authViewModelProvider)).put("com.nivora.app.ui.challenges.ChallengesViewModel", ((Provider) challengesViewModelProvider)).put("com.nivora.app.ui.doctors.DoctorViewModel", ((Provider) doctorViewModelProvider)).put("com.nivora.app.ui.feedback.FeedbackViewModel", ((Provider) feedbackViewModelProvider)).put("com.nivora.app.ui.fitness.FitnessViewModel", ((Provider) fitnessViewModelProvider)).put("com.nivora.app.ui.food.FoodScanViewModel", ((Provider) foodScanViewModelProvider)).put("com.nivora.app.ui.food.FoodViewModel", ((Provider) foodViewModelProvider)).put("com.nivora.app.ui.home.HomeViewModel", ((Provider) homeViewModelProvider)).put("com.nivora.app.ui.hydration.HydrationViewModel", ((Provider) hydrationViewModelProvider)).put("com.nivora.app.ui.health.LabReportViewModel", ((Provider) labReportViewModelProvider)).put("com.nivora.app.ui.onboarding.OnboardingViewModel", ((Provider) onboardingViewModelProvider)).put("com.nivora.app.ui.profile.ProfileViewModel", ((Provider) profileViewModelProvider)).put("com.nivora.app.ui.settings.SettingsViewModel", ((Provider) settingsViewModelProvider)).put("com.nivora.app.ui.summary.WeeklySummaryViewModel", ((Provider) weeklySummaryViewModelProvider)).build();
    }

    @Override
    public Map<String, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<String, Object>of();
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
          case 0: // com.nivora.app.ui.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.userPreferencesProvider.get());

          case 1: // com.nivora.app.ui.challenges.ChallengesViewModel 
          return (T) new ChallengesViewModel(singletonCImpl.challengeDao());

          case 2: // com.nivora.app.ui.doctors.DoctorViewModel 
          return (T) new DoctorViewModel(singletonCImpl.doctorDao());

          case 3: // com.nivora.app.ui.feedback.FeedbackViewModel 
          return (T) new FeedbackViewModel(singletonCImpl.userPreferencesProvider.get());

          case 4: // com.nivora.app.ui.fitness.FitnessViewModel 
          return (T) new FitnessViewModel(singletonCImpl.provideHealthConnectManagerProvider.get());

          case 5: // com.nivora.app.ui.food.FoodScanViewModel 
          return (T) new FoodScanViewModel();

          case 6: // com.nivora.app.ui.food.FoodViewModel 
          return (T) new FoodViewModel(singletonCImpl.provideFoodRepositoryProvider.get(), singletonCImpl.userPreferencesProvider.get(), singletonCImpl.getHealthProfileUseCase());

          case 7: // com.nivora.app.ui.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.getHealthProfileUseCase(), singletonCImpl.userPreferencesProvider.get(), singletonCImpl.provideFoodRepositoryProvider.get(), singletonCImpl.provideHealthConnectManagerProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.nivora.app.ui.hydration.HydrationViewModel 
          return (T) new HydrationViewModel(singletonCImpl.userPreferencesProvider.get());

          case 9: // com.nivora.app.ui.health.LabReportViewModel 
          return (T) new LabReportViewModel(singletonCImpl.labReportDao(), singletonCImpl.userPreferencesProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 10: // com.nivora.app.ui.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.saveUserProfileUseCase(), singletonCImpl.userPreferencesProvider.get());

          case 11: // com.nivora.app.ui.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.getHealthProfileUseCase(), singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideMeasurementRepositoryProvider.get());

          case 12: // com.nivora.app.ui.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.userPreferencesProvider.get(), singletonCImpl.userDao(), singletonCImpl.foodLogDao(), singletonCImpl.measurementDao(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 13: // com.nivora.app.ui.summary.WeeklySummaryViewModel 
          return (T) new WeeklySummaryViewModel(singletonCImpl.getHealthProfileUseCase(), singletonCImpl.userPreferencesProvider.get(), singletonCImpl.provideFoodRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends NivoraApp_HiltComponents.ActivityRetainedC {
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

  private static final class ServiceCImpl extends NivoraApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends NivoraApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<NivoraDatabase> provideDatabaseProvider;

    private Provider<FoodDatabaseSeeder> foodDatabaseSeederProvider;

    private Provider<UserPreferences> userPreferencesProvider;

    private Provider<ReminderWorker_AssistedFactory> reminderWorker_AssistedFactoryProvider;

    private Provider<UserRepository> provideUserRepositoryProvider;

    private Provider<HealthConnectManager> provideHealthConnectManagerProvider;

    private Provider<FoodRepository> provideFoodRepositoryProvider;

    private Provider<MeasurementRepository> provideMeasurementRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private FoodItemDao foodItemDao() {
      return DatabaseModule_ProvideFoodItemDaoFactory.provideFoodItemDao(provideDatabaseProvider.get());
    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return ImmutableMap.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>of("com.nivora.app.worker.ReminderWorker", ((Provider) reminderWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    private UserDao userDao() {
      return DatabaseModule_ProvideUserDaoFactory.provideUserDao(provideDatabaseProvider.get());
    }

    private ChallengeDao challengeDao() {
      return DatabaseModule_ProvideChallengeDaoFactory.provideChallengeDao(provideDatabaseProvider.get());
    }

    private DoctorDao doctorDao() {
      return DatabaseModule_ProvideDoctorDaoFactory.provideDoctorDao(provideDatabaseProvider.get());
    }

    private FoodLogDao foodLogDao() {
      return DatabaseModule_ProvideFoodLogDaoFactory.provideFoodLogDao(provideDatabaseProvider.get());
    }

    private MeasurementDao measurementDao() {
      return DatabaseModule_ProvideMeasurementDaoFactory.provideMeasurementDao(provideDatabaseProvider.get());
    }

    private GetHealthProfileUseCase getHealthProfileUseCase() {
      return UseCaseModule_ProvideGetHealthProfileFactory.provideGetHealthProfile(provideUserRepositoryProvider.get(), provideMeasurementRepositoryProvider.get(), UseCaseModule_ProvideCalculateMetricsFactory.provideCalculateMetrics());
    }

    private LabReportDao labReportDao() {
      return DatabaseModule_ProvideLabReportDaoFactory.provideLabReportDao(provideDatabaseProvider.get());
    }

    private SaveUserProfileUseCase saveUserProfileUseCase() {
      return UseCaseModule_ProvideSaveUserProfileFactory.provideSaveUserProfile(provideUserRepositoryProvider.get(), provideMeasurementRepositoryProvider.get(), userPreferencesProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<NivoraDatabase>(singletonCImpl, 1));
      this.foodDatabaseSeederProvider = DoubleCheck.provider(new SwitchingProvider<FoodDatabaseSeeder>(singletonCImpl, 0));
      this.userPreferencesProvider = DoubleCheck.provider(new SwitchingProvider<UserPreferences>(singletonCImpl, 3));
      this.reminderWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<ReminderWorker_AssistedFactory>(singletonCImpl, 2));
      this.provideUserRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserRepository>(singletonCImpl, 4));
      this.provideHealthConnectManagerProvider = DoubleCheck.provider(new SwitchingProvider<HealthConnectManager>(singletonCImpl, 5));
      this.provideFoodRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<FoodRepository>(singletonCImpl, 6));
      this.provideMeasurementRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MeasurementRepository>(singletonCImpl, 7));
    }

    @Override
    public void injectNivoraApp(NivoraApp nivoraApp) {
      injectNivoraApp2(nivoraApp);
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

    @CanIgnoreReturnValue
    private NivoraApp injectNivoraApp2(NivoraApp instance) {
      NivoraApp_MembersInjector.injectSeeder(instance, foodDatabaseSeederProvider.get());
      NivoraApp_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      return instance;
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
          case 0: // com.nivora.app.data.db.FoodDatabaseSeeder 
          return (T) new FoodDatabaseSeeder(singletonCImpl.foodItemDao());

          case 1: // com.nivora.app.data.db.NivoraDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.nivora.app.worker.ReminderWorker_AssistedFactory 
          return (T) new ReminderWorker_AssistedFactory() {
            @Override
            public ReminderWorker create(Context appContext, WorkerParameters params) {
              return new ReminderWorker(appContext, params, singletonCImpl.userPreferencesProvider.get());
            }
          };

          case 3: // com.nivora.app.data.datastore.UserPreferences 
          return (T) new UserPreferences(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.nivora.app.data.repository.UserRepository 
          return (T) RepositoryModule_ProvideUserRepositoryFactory.provideUserRepository(singletonCImpl.userDao(), singletonCImpl.userPreferencesProvider.get());

          case 5: // com.nivora.app.health.HealthConnectManager 
          return (T) HealthModule_ProvideHealthConnectManagerFactory.provideHealthConnectManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.nivora.app.data.repository.FoodRepository 
          return (T) RepositoryModule_ProvideFoodRepositoryFactory.provideFoodRepository(singletonCImpl.foodItemDao(), singletonCImpl.foodLogDao());

          case 7: // com.nivora.app.data.repository.MeasurementRepository 
          return (T) RepositoryModule_ProvideMeasurementRepositoryFactory.provideMeasurementRepository(singletonCImpl.measurementDao());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
