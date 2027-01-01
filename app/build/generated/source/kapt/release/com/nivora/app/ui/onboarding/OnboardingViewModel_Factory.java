package com.nivora.app.ui.onboarding;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.domain.usecase.SaveUserProfileUseCase;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<SaveUserProfileUseCase> saveProfileProvider;

  private final Provider<UserPreferences> prefsProvider;

  public OnboardingViewModel_Factory(Provider<SaveUserProfileUseCase> saveProfileProvider,
      Provider<UserPreferences> prefsProvider) {
    this.saveProfileProvider = saveProfileProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(saveProfileProvider.get(), prefsProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<SaveUserProfileUseCase> saveProfileProvider,
      Provider<UserPreferences> prefsProvider) {
    return new OnboardingViewModel_Factory(saveProfileProvider, prefsProvider);
  }

  public static OnboardingViewModel newInstance(SaveUserProfileUseCase saveProfile,
      UserPreferences prefs) {
    return new OnboardingViewModel(saveProfile, prefs);
  }
}
