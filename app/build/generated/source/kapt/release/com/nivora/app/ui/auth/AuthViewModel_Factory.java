package com.nivora.app.ui.auth;

import com.nivora.app.data.datastore.UserPreferences;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<UserPreferences> prefsProvider;

  public AuthViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<UserPreferences> prefsProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(userRepositoryProvider.get(), prefsProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<UserPreferences> prefsProvider) {
    return new AuthViewModel_Factory(userRepositoryProvider, prefsProvider);
  }

  public static AuthViewModel newInstance(UserRepository userRepository, UserPreferences prefs) {
    return new AuthViewModel(userRepository, prefs);
  }
}
