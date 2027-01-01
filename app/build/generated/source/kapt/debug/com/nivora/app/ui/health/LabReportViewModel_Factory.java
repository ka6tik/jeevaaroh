package com.nivora.app.ui.health;

import android.content.Context;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.LabReportDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class LabReportViewModel_Factory implements Factory<LabReportViewModel> {
  private final Provider<LabReportDao> daoProvider;

  private final Provider<UserPreferences> prefsProvider;

  private final Provider<Context> contextProvider;

  public LabReportViewModel_Factory(Provider<LabReportDao> daoProvider,
      Provider<UserPreferences> prefsProvider, Provider<Context> contextProvider) {
    this.daoProvider = daoProvider;
    this.prefsProvider = prefsProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public LabReportViewModel get() {
    return newInstance(daoProvider.get(), prefsProvider.get(), contextProvider.get());
  }

  public static LabReportViewModel_Factory create(Provider<LabReportDao> daoProvider,
      Provider<UserPreferences> prefsProvider, Provider<Context> contextProvider) {
    return new LabReportViewModel_Factory(daoProvider, prefsProvider, contextProvider);
  }

  public static LabReportViewModel newInstance(LabReportDao dao, UserPreferences prefs,
      Context context) {
    return new LabReportViewModel(dao, prefs, context);
  }
}
