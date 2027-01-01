package com.nivora.app.data.repository;

import com.nivora.app.data.db.MeasurementDao;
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
public final class MeasurementRepository_Factory implements Factory<MeasurementRepository> {
  private final Provider<MeasurementDao> measurementDaoProvider;

  public MeasurementRepository_Factory(Provider<MeasurementDao> measurementDaoProvider) {
    this.measurementDaoProvider = measurementDaoProvider;
  }

  @Override
  public MeasurementRepository get() {
    return newInstance(measurementDaoProvider.get());
  }

  public static MeasurementRepository_Factory create(
      Provider<MeasurementDao> measurementDaoProvider) {
    return new MeasurementRepository_Factory(measurementDaoProvider);
  }

  public static MeasurementRepository newInstance(MeasurementDao measurementDao) {
    return new MeasurementRepository(measurementDao);
  }
}
