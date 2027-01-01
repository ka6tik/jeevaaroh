package com.nivora.app.di;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.UserDao;
import com.nivora.app.data.repository.UserRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class RepositoryModule_ProvideUserRepositoryFactory implements Factory<UserRepository> {
  private final Provider<UserDao> daoProvider;

  private final Provider<UserPreferences> prefsProvider;

  public RepositoryModule_ProvideUserRepositoryFactory(Provider<UserDao> daoProvider,
      Provider<UserPreferences> prefsProvider) {
    this.daoProvider = daoProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public UserRepository get() {
    return provideUserRepository(daoProvider.get(), prefsProvider.get());
  }

  public static RepositoryModule_ProvideUserRepositoryFactory create(Provider<UserDao> daoProvider,
      Provider<UserPreferences> prefsProvider) {
    return new RepositoryModule_ProvideUserRepositoryFactory(daoProvider, prefsProvider);
  }

  public static UserRepository provideUserRepository(UserDao dao, UserPreferences prefs) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideUserRepository(dao, prefs));
  }
}
