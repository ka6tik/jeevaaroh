package com.nivora.app.data.db;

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
public final class FoodDatabaseSeeder_Factory implements Factory<FoodDatabaseSeeder> {
  private final Provider<FoodItemDao> foodItemDaoProvider;

  public FoodDatabaseSeeder_Factory(Provider<FoodItemDao> foodItemDaoProvider) {
    this.foodItemDaoProvider = foodItemDaoProvider;
  }

  @Override
  public FoodDatabaseSeeder get() {
    return newInstance(foodItemDaoProvider.get());
  }

  public static FoodDatabaseSeeder_Factory create(Provider<FoodItemDao> foodItemDaoProvider) {
    return new FoodDatabaseSeeder_Factory(foodItemDaoProvider);
  }

  public static FoodDatabaseSeeder newInstance(FoodItemDao foodItemDao) {
    return new FoodDatabaseSeeder(foodItemDao);
  }
}
