package com.nivora.app.di;

import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.repository.MeasurementRepository;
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
public final class RepositoryModule_ProvideMeasurementRepositoryFactory implements Factory<MeasurementRepository> {
  private final Provider<MeasurementDao> daoProvider;

  public RepositoryModule_ProvideMeasurementRepositoryFactory(
      Provider<MeasurementDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public MeasurementRepository get() {
    return provideMeasurementRepository(daoProvider.get());
  }

  public static RepositoryModule_ProvideMeasurementRepositoryFactory create(
      Provider<MeasurementDao> daoProvider) {
    return new RepositoryModule_ProvideMeasurementRepositoryFactory(daoProvider);
  }

  public static MeasurementRepository provideMeasurementRepository(MeasurementDao dao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideMeasurementRepository(dao));
  }
}
