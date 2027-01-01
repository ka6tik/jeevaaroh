package com.nivora.app.di;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.repository.MeasurementRepository;
import com.nivora.app.data.repository.UserRepository;
import com.nivora.app.domain.usecase.SaveUserProfileUseCase;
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
public final class UseCaseModule_ProvideSaveUserProfileFactory implements Factory<SaveUserProfileUseCase> {
  private final Provider<UserRepository> userRepoProvider;

  private final Provider<MeasurementRepository> measurementRepoProvider;

  private final Provider<UserPreferences> prefsProvider;

  public UseCaseModule_ProvideSaveUserProfileFactory(Provider<UserRepository> userRepoProvider,
      Provider<MeasurementRepository> measurementRepoProvider,
      Provider<UserPreferences> prefsProvider) {
    this.userRepoProvider = userRepoProvider;
    this.measurementRepoProvider = measurementRepoProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public SaveUserProfileUseCase get() {
    return provideSaveUserProfile(userRepoProvider.get(), measurementRepoProvider.get(), prefsProvider.get());
  }

  public static UseCaseModule_ProvideSaveUserProfileFactory create(
      Provider<UserRepository> userRepoProvider,
      Provider<MeasurementRepository> measurementRepoProvider,
      Provider<UserPreferences> prefsProvider) {
    return new UseCaseModule_ProvideSaveUserProfileFactory(userRepoProvider, measurementRepoProvider, prefsProvider);
  }

  public static SaveUserProfileUseCase provideSaveUserProfile(UserRepository userRepo,
      MeasurementRepository measurementRepo, UserPreferences prefs) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideSaveUserProfile(userRepo, measurementRepo, prefs));
  }
}
