package com.nivora.app.ui.food;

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
public final class FoodViewModel_Factory implements Factory<FoodViewModel> {
  private final Provider<FoodRepository> foodRepositoryProvider;

  private final Provider<UserPreferences> userPreferencesProvider;

  private final Provider<GetHealthProfileUseCase> getHealthProfileProvider;

  public FoodViewModel_Factory(Provider<FoodRepository> foodRepositoryProvider,
      Provider<UserPreferences> userPreferencesProvider,
      Provider<GetHealthProfileUseCase> getHealthProfileProvider) {
    this.foodRepositoryProvider = foodRepositoryProvider;
    this.userPreferencesProvider = userPreferencesProvider;
    this.getHealthProfileProvider = getHealthProfileProvider;
  }

  @Override
  public FoodViewModel get() {
    return newInstance(foodRepositoryProvider.get(), userPreferencesProvider.get(), getHealthProfileProvider.get());
  }

  public static FoodViewModel_Factory create(Provider<FoodRepository> foodRepositoryProvider,
      Provider<UserPreferences> userPreferencesProvider,
      Provider<GetHealthProfileUseCase> getHealthProfileProvider) {
    return new FoodViewModel_Factory(foodRepositoryProvider, userPreferencesProvider, getHealthProfileProvider);
  }

  public static FoodViewModel newInstance(FoodRepository foodRepository,
      UserPreferences userPreferences, GetHealthProfileUseCase getHealthProfile) {
    return new FoodViewModel(foodRepository, userPreferences, getHealthProfile);
  }
}
