package com.nivora.app.ui.doctors;

import com.nivora.app.data.db.DoctorDao;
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
public final class DoctorViewModel_Factory implements Factory<DoctorViewModel> {
  private final Provider<DoctorDao> daoProvider;

  public DoctorViewModel_Factory(Provider<DoctorDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public DoctorViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static DoctorViewModel_Factory create(Provider<DoctorDao> daoProvider) {
    return new DoctorViewModel_Factory(daoProvider);
  }

  public static DoctorViewModel newInstance(DoctorDao dao) {
    return new DoctorViewModel(dao);
  }
}
