package com.nivora.app.di;

import com.nivora.app.data.db.ChallengeDao;
import com.nivora.app.data.db.NivoraDatabase;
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
public final class DatabaseModule_ProvideChallengeDaoFactory implements Factory<ChallengeDao> {
  private final Provider<NivoraDatabase> dbProvider;

  public DatabaseModule_ProvideChallengeDaoFactory(Provider<NivoraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ChallengeDao get() {
    return provideChallengeDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideChallengeDaoFactory create(
      Provider<NivoraDatabase> dbProvider) {
    return new DatabaseModule_ProvideChallengeDaoFactory(dbProvider);
  }

  public static ChallengeDao provideChallengeDao(NivoraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideChallengeDao(db));
  }
}
