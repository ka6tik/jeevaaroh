package com.nivora.app.ui.home;

import android.content.Context;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import com.nivora.app.health.HealthConnectManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GetHealthProfileUseCase> getHealthProfileProvider;

  private final Provider<UserPreferences> userPreferencesProvider;

  private final Provider<FoodRepository> foodRepositoryProvider;

  private final Provider<HealthConnectManager> healthConnectProvider;

  private final Provider<Context> contextProvider;

  public HomeViewModel_Factory(Provider<GetHealthProfileUseCase> getHealthProfileProvider,
      Provider<UserPreferences> userPreferencesProvider,
      Provider<FoodRepository> foodRepositoryProvider,
      Provider<HealthConnectManager> healthConnectProvider, Provider<Context> contextProvider) {
    this.getHealthProfileProvider = getHealthProfileProvider;
    this.userPreferencesProvider = userPreferencesProvider;
    this.foodRepositoryProvider = foodRepositoryProvider;
    this.healthConnectProvider = healthConnectProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getHealthProfileProvider.get(), userPreferencesProvider.get(), foodRepositoryProvider.get(), healthConnectProvider.get(), contextProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<GetHealthProfileUseCase> getHealthProfileProvider,
      Provider<UserPreferences> userPreferencesProvider,
      Provider<FoodRepository> foodRepositoryProvider,
      Provider<HealthConnectManager> healthConnectProvider, Provider<Context> contextProvider) {
    return new HomeViewModel_Factory(getHealthProfileProvider, userPreferencesProvider, foodRepositoryProvider, healthConnectProvider, contextProvider);
  }

  public static HomeViewModel newInstance(GetHealthProfileUseCase getHealthProfile,
      UserPreferences userPreferences, FoodRepository foodRepository,
      HealthConnectManager healthConnect, Context context) {
    return new HomeViewModel(getHealthProfile, userPreferences, foodRepository, healthConnect, context);
  }
}
