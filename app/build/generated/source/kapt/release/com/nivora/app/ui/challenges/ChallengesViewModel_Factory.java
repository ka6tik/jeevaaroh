package com.nivora.app.ui.challenges;

import com.nivora.app.data.db.ChallengeDao;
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
public final class ChallengesViewModel_Factory implements Factory<ChallengesViewModel> {
  private final Provider<ChallengeDao> daoProvider;

  public ChallengesViewModel_Factory(Provider<ChallengeDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public ChallengesViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static ChallengesViewModel_Factory create(Provider<ChallengeDao> daoProvider) {
    return new ChallengesViewModel_Factory(daoProvider);
  }

  public static ChallengesViewModel newInstance(ChallengeDao dao) {
    return new ChallengesViewModel(dao);
  }
}
