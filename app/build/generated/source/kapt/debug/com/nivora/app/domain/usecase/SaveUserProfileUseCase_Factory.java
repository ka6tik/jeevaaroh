package com.nivora.app.domain.usecase;

import com.nivora.app.data.datastore.UserPreferences;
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
public final class SaveUserProfileUseCase_Factory implements Factory<SaveUserProfileUseCase> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<MeasurementRepository> measurementRepositoryProvider;

  private final Provider<UserPreferences> prefsProvider;

  public SaveUserProfileUseCase_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<MeasurementRepository> measurementRepositoryProvider,
      Provider<UserPreferences> prefsProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.measurementRepositoryProvider = measurementRepositoryProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public SaveUserProfileUseCase get() {
    return newInstance(userRepositoryProvider.get(), measurementRepositoryProvider.get(), prefsProvider.get());
  }

  public static SaveUserProfileUseCase_Factory create(
      Provider<UserRepository> userRepositoryProvider,
      Provider<MeasurementRepository> measurementRepositoryProvider,
      Provider<UserPreferences> prefsProvider) {
    return new SaveUserProfileUseCase_Factory(userRepositoryProvider, measurementRepositoryProvider, prefsProvider);
  }

  public static SaveUserProfileUseCase newInstance(UserRepository userRepository,
      MeasurementRepository measurementRepository, UserPreferences prefs) {
    return new SaveUserProfileUseCase(userRepository, measurementRepository, prefs);
  }
}
