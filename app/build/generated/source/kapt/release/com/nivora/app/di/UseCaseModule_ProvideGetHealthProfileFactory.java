package com.nivora.app.di;

import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class UseCaseModule_ProvideGetHealthProfileFactory implements Factory<GetHealthProfileUseCase> {
  private final Provider<UserRepository> userRepoProvider;

  private final Provider<MeasurementRepository> measurementRepoProvider;

  private final Provider<CalculateHealthMetricsUseCase> calculateProvider;

  public UseCaseModule_ProvideGetHealthProfileFactory(Provider<UserRepository> userRepoProvider,
      Provider<MeasurementRepository> measurementRepoProvider,
      Provider<CalculateHealthMetricsUseCase> calculateProvider) {
    this.userRepoProvider = userRepoProvider;
    this.measurementRepoProvider = measurementRepoProvider;
    this.calculateProvider = calculateProvider;
  }

  @Override
  public GetHealthProfileUseCase get() {
    return provideGetHealthProfile(userRepoProvider.get(), measurementRepoProvider.get(), calculateProvider.get());
  }

  public static UseCaseModule_ProvideGetHealthProfileFactory create(
      Provider<UserRepository> userRepoProvider,
      Provider<MeasurementRepository> measurementRepoProvider,
      Provider<CalculateHealthMetricsUseCase> calculateProvider) {
    return new UseCaseModule_ProvideGetHealthProfileFactory(userRepoProvider, measurementRepoProvider, calculateProvider);
  }

  public static GetHealthProfileUseCase provideGetHealthProfile(UserRepository userRepo,
      MeasurementRepository measurementRepo, CalculateHealthMetricsUseCase calculate) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetHealthProfile(userRepo, measurementRepo, calculate));
  }
}
