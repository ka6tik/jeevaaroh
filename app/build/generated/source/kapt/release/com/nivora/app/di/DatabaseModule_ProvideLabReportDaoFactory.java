package com.nivora.app.di;

import com.nivora.app.data.db.LabReportDao;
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
public final class DatabaseModule_ProvideLabReportDaoFactory implements Factory<LabReportDao> {
  private final Provider<NivoraDatabase> dbProvider;

  public DatabaseModule_ProvideLabReportDaoFactory(Provider<NivoraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public LabReportDao get() {
    return provideLabReportDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideLabReportDaoFactory create(
      Provider<NivoraDatabase> dbProvider) {
    return new DatabaseModule_ProvideLabReportDaoFactory(dbProvider);
  }

  public static LabReportDao provideLabReportDao(NivoraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideLabReportDao(db));
  }
}
