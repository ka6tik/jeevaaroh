package com.nivora.app.ui.summary;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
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
    "KotlinInternalInJava"
})
public final class WeeklySummaryViewModel_Factory implements Factory<WeeklySummaryViewModel> {
  private final Provider<GetHealthProfileUseCase> getHealthProfileProvider;

  private final Provider<UserPreferences> prefsProvider;

  private final Provider<FoodRepository> foodRepoProvider;

  public WeeklySummaryViewModel_Factory(Provider<GetHealthProfileUseCase> getHealthProfileProvider,
      Provider<UserPreferences> prefsProvider, Provider<FoodRepository> foodRepoProvider) {
    this.getHealthProfileProvider = getHealthProfileProvider;
    this.prefsProvider = prefsProvider;
    this.foodRepoProvider = foodRepoProvider;
  }

  @Override
  public WeeklySummaryViewModel get() {
    return newInstance(getHealthProfileProvider.get(), prefsProvider.get(), foodRepoProvider.get());
  }

  public static WeeklySummaryViewModel_Factory create(
      Provider<GetHealthProfileUseCase> getHealthProfileProvider,
      Provider<UserPreferences> prefsProvider, Provider<FoodRepository> foodRepoProvider) {
    return new WeeklySummaryViewModel_Factory(getHealthProfileProvider, prefsProvider, foodRepoProvider);
  }

  public static WeeklySummaryViewModel newInstance(GetHealthProfileUseCase getHealthProfile,
      UserPreferences prefs, FoodRepository foodRepo) {
    return new WeeklySummaryViewModel(getHealthProfile, prefs, foodRepo);
  }
}
