package com.nivora.app.di;

import com.nivora.app.data.db.FoodItemDao;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.repository.FoodRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RepositoryModule_ProvideFoodRepositoryFactory implements Factory<FoodRepository> {
  private final Provider<FoodItemDao> foodItemDaoProvider;

  private final Provider<FoodLogDao> foodLogDaoProvider;

  public RepositoryModule_ProvideFoodRepositoryFactory(Provider<FoodItemDao> foodItemDaoProvider,
      Provider<FoodLogDao> foodLogDaoProvider) {
    this.foodItemDaoProvider = foodItemDaoProvider;
    this.foodLogDaoProvider = foodLogDaoProvider;
  }

  @Override
  public FoodRepository get() {
    return provideFoodRepository(foodItemDaoProvider.get(), foodLogDaoProvider.get());
  }

  public static RepositoryModule_ProvideFoodRepositoryFactory create(
      Provider<FoodItemDao> foodItemDaoProvider, Provider<FoodLogDao> foodLogDaoProvider) {
    return new RepositoryModule_ProvideFoodRepositoryFactory(foodItemDaoProvider, foodLogDaoProvider);
  }

  public static FoodRepository provideFoodRepository(FoodItemDao foodItemDao,
      FoodLogDao foodLogDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideFoodRepository(foodItemDao, foodLogDao));
  }
}
