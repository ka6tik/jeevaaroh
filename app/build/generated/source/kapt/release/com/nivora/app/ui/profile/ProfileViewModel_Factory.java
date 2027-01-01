package com.nivora.app.ui.profile;

import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<GetHealthProfileUseCase> getHealthProfileProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<MeasurementRepository> measurementRepositoryProvider;

  public ProfileViewModel_Factory(Provider<GetHealthProfileUseCase> getHealthProfileProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<MeasurementRepository> measurementRepositoryProvider) {
    this.getHealthProfileProvider = getHealthProfileProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.measurementRepositoryProvider = measurementRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(getHealthProfileProvider.get(), userRepositoryProvider.get(), measurementRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(
      Provider<GetHealthProfileUseCase> getHealthProfileProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<MeasurementRepository> measurementRepositoryProvider) {
    return new ProfileViewModel_Factory(getHealthProfileProvider, userRepositoryProvider, measurementRepositoryProvider);
  }

  public static ProfileViewModel newInstance(GetHealthProfileUseCase getHealthProfile,
      UserRepository userRepository, MeasurementRepository measurementRepository) {
    return new ProfileViewModel(getHealthProfile, userRepository, measurementRepository);
  }
}
