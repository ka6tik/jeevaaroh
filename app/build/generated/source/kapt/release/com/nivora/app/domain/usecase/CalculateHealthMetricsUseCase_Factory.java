package com.nivora.app.domain.usecase;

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
public final class CalculateHealthMetricsUseCase_Factory implements Factory<CalculateHealthMetricsUseCase> {
  @Override
  public CalculateHealthMetricsUseCase get() {
    return newInstance();
  }

  public static CalculateHealthMetricsUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CalculateHealthMetricsUseCase newInstance() {
    return new CalculateHealthMetricsUseCase();
  }

  private static final class InstanceHolder {
    private static final CalculateHealthMetricsUseCase_Factory INSTANCE = new CalculateHealthMetricsUseCase_Factory();
  }
}
