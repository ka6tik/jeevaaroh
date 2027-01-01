package com.nivora.app.domain.usecase;

import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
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
public final class GetHealthProfileUseCase_Factory implements Factory<GetHealthProfileUseCase> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<MeasurementRepository> measurementRepositoryProvider;

  private final Provider<CalculateHealthMetricsUseCase> calculateMetricsProvider;

  public GetHealthProfileUseCase_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<MeasurementRepository> measurementRepositoryProvider,
      Provider<CalculateHealthMetricsUseCase> calculateMetricsProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.measurementRepositoryProvider = measurementRepositoryProvider;
    this.calculateMetricsProvider = calculateMetricsProvider;
  }

  @Override
  public GetHealthProfileUseCase get() {
    return newInstance(userRepositoryProvider.get(), measurementRepositoryProvider.get(), calculateMetricsProvider.get());
  }

  public static GetHealthProfileUseCase_Factory create(
      Provider<UserRepository> userRepositoryProvider,
      Provider<MeasurementRepository> measurementRepositoryProvider,
      Provider<CalculateHealthMetricsUseCase> calculateMetricsProvider) {
    return new GetHealthProfileUseCase_Factory(userRepositoryProvider, measurementRepositoryProvider, calculateMetricsProvider);
  }

  public static GetHealthProfileUseCase newInstance(UserRepository userRepository,
      MeasurementRepository measurementRepository, CalculateHealthMetricsUseCase calculateMetrics) {
    return new GetHealthProfileUseCase(userRepository, measurementRepository, calculateMetrics);
  }
}
