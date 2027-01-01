package com.nivora.app.data.repository;

import com.nivora.app.data.db.FoodItemDao;
import com.nivora.app.data.db.FoodLogDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class FoodRepository_Factory implements Factory<FoodRepository> {
  private final Provider<FoodItemDao> foodItemDaoProvider;

  private final Provider<FoodLogDao> foodLogDaoProvider;

  public FoodRepository_Factory(Provider<FoodItemDao> foodItemDaoProvider,
      Provider<FoodLogDao> foodLogDaoProvider) {
    this.foodItemDaoProvider = foodItemDaoProvider;
    this.foodLogDaoProvider = foodLogDaoProvider;
  }

  @Override
  public FoodRepository get() {
    return newInstance(foodItemDaoProvider.get(), foodLogDaoProvider.get());
  }

  public static FoodRepository_Factory create(Provider<FoodItemDao> foodItemDaoProvider,
      Provider<FoodLogDao> foodLogDaoProvider) {
    return new FoodRepository_Factory(foodItemDaoProvider, foodLogDaoProvider);
  }

  public static FoodRepository newInstance(FoodItemDao foodItemDao, FoodLogDao foodLogDao) {
    return new FoodRepository(foodItemDao, foodLogDao);
  }
}
