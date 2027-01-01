package com.nivora.app.ui.fitness;

import com.nivora.app.health.HealthConnectManager;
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
public final class FitnessViewModel_Factory implements Factory<FitnessViewModel> {
  private final Provider<HealthConnectManager> healthConnectProvider;

  public FitnessViewModel_Factory(Provider<HealthConnectManager> healthConnectProvider) {
    this.healthConnectProvider = healthConnectProvider;
  }

  @Override
  public FitnessViewModel get() {
    return newInstance(healthConnectProvider.get());
  }

  public static FitnessViewModel_Factory create(
      Provider<HealthConnectManager> healthConnectProvider) {
    return new FitnessViewModel_Factory(healthConnectProvider);
  }

  public static FitnessViewModel newInstance(HealthConnectManager healthConnect) {
    return new FitnessViewModel(healthConnect);
  }
}
