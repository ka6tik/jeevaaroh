package com.nivora.app.ui.food;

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
    "KotlinInternalInJava"
})
public final class FoodScanViewModel_Factory implements Factory<FoodScanViewModel> {
  @Override
  public FoodScanViewModel get() {
    return newInstance();
  }

  public static FoodScanViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FoodScanViewModel newInstance() {
    return new FoodScanViewModel();
  }

  private static final class InstanceHolder {
    private static final FoodScanViewModel_Factory INSTANCE = new FoodScanViewModel_Factory();
  }
}
