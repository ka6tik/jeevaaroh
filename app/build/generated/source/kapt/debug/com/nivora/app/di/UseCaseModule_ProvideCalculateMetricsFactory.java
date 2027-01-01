package com.nivora.app.di;

import com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class UseCaseModule_ProvideCalculateMetricsFactory implements Factory<CalculateHealthMetricsUseCase> {
  @Override
  public CalculateHealthMetricsUseCase get() {
    return provideCalculateMetrics();
  }

  public static UseCaseModule_ProvideCalculateMetricsFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CalculateHealthMetricsUseCase provideCalculateMetrics() {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideCalculateMetrics());
  }

  private static final class InstanceHolder {
    private static final UseCaseModule_ProvideCalculateMetricsFactory INSTANCE = new UseCaseModule_ProvideCalculateMetricsFactory();
  }
}
