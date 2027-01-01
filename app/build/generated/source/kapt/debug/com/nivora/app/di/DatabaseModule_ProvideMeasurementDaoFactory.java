package com.nivora.app.di;

import com.nivora.app.data.db.MeasurementDao;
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
public final class DatabaseModule_ProvideMeasurementDaoFactory implements Factory<MeasurementDao> {
  private final Provider<NivoraDatabase> dbProvider;

  public DatabaseModule_ProvideMeasurementDaoFactory(Provider<NivoraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MeasurementDao get() {
    return provideMeasurementDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideMeasurementDaoFactory create(
      Provider<NivoraDatabase> dbProvider) {
    return new DatabaseModule_ProvideMeasurementDaoFactory(dbProvider);
  }

  public static MeasurementDao provideMeasurementDao(NivoraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMeasurementDao(db));
  }
}
