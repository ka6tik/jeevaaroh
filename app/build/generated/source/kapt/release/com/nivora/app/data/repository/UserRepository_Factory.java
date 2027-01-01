package com.nivora.app.data.repository;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.UserDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class UserRepository_Factory implements Factory<UserRepository> {
  private final Provider<UserDao> userDaoProvider;

  private final Provider<UserPreferences> prefsProvider;

  public UserRepository_Factory(Provider<UserDao> userDaoProvider,
      Provider<UserPreferences> prefsProvider) {
    this.userDaoProvider = userDaoProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public UserRepository get() {
    return newInstance(userDaoProvider.get(), prefsProvider.get());
  }

  public static UserRepository_Factory create(Provider<UserDao> userDaoProvider,
      Provider<UserPreferences> prefsProvider) {
    return new UserRepository_Factory(userDaoProvider, prefsProvider);
  }

  public static UserRepository newInstance(UserDao userDao, UserPreferences prefs) {
    return new UserRepository(userDao, prefs);
  }
}
