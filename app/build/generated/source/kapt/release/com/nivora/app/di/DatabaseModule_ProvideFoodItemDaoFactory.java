package com.nivora.app.di;

import com.nivora.app.data.db.FoodItemDao;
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
public final class DatabaseModule_ProvideFoodItemDaoFactory implements Factory<FoodItemDao> {
  private final Provider<NivoraDatabase> dbProvider;

  public DatabaseModule_ProvideFoodItemDaoFactory(Provider<NivoraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public FoodItemDao get() {
    return provideFoodItemDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideFoodItemDaoFactory create(
      Provider<NivoraDatabase> dbProvider) {
    return new DatabaseModule_ProvideFoodItemDaoFactory(dbProvider);
  }

  public static FoodItemDao provideFoodItemDao(NivoraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideFoodItemDao(db));
  }
}
