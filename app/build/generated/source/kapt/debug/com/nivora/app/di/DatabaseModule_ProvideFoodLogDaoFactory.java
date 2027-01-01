package com.nivora.app.di;

import com.nivora.app.data.db.FoodLogDao;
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
public final class DatabaseModule_ProvideFoodLogDaoFactory implements Factory<FoodLogDao> {
  private final Provider<NivoraDatabase> dbProvider;

  public DatabaseModule_ProvideFoodLogDaoFactory(Provider<NivoraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public FoodLogDao get() {
    return provideFoodLogDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideFoodLogDaoFactory create(
      Provider<NivoraDatabase> dbProvider) {
    return new DatabaseModule_ProvideFoodLogDaoFactory(dbProvider);
  }

  public static FoodLogDao provideFoodLogDao(NivoraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideFoodLogDao(db));
  }
}
