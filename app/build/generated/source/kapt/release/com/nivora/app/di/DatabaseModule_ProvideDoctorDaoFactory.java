package com.nivora.app.di;

import com.nivora.app.data.db.DoctorDao;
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
public final class DatabaseModule_ProvideDoctorDaoFactory implements Factory<DoctorDao> {
  private final Provider<NivoraDatabase> dbProvider;

  public DatabaseModule_ProvideDoctorDaoFactory(Provider<NivoraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public DoctorDao get() {
    return provideDoctorDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideDoctorDaoFactory create(Provider<NivoraDatabase> dbProvider) {
    return new DatabaseModule_ProvideDoctorDaoFactory(dbProvider);
  }

  public static DoctorDao provideDoctorDao(NivoraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideDoctorDao(db));
  }
}
