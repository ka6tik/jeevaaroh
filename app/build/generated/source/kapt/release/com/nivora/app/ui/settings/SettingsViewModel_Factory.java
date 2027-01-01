package com.nivora.app.ui.settings;

import android.content.Context;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.db.UserDao;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<UserPreferences> prefsProvider;

  private final Provider<UserDao> userDaoProvider;

  private final Provider<FoodLogDao> foodLogDaoProvider;

  private final Provider<MeasurementDao> measurementDaoProvider;

  private final Provider<Context> contextProvider;

  public SettingsViewModel_Factory(Provider<UserPreferences> prefsProvider,
      Provider<UserDao> userDaoProvider, Provider<FoodLogDao> foodLogDaoProvider,
      Provider<MeasurementDao> measurementDaoProvider, Provider<Context> contextProvider) {
    this.prefsProvider = prefsProvider;
    this.userDaoProvider = userDaoProvider;
    this.foodLogDaoProvider = foodLogDaoProvider;
    this.measurementDaoProvider = measurementDaoProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(prefsProvider.get(), userDaoProvider.get(), foodLogDaoProvider.get(), measurementDaoProvider.get(), contextProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<UserPreferences> prefsProvider,
      Provider<UserDao> userDaoProvider, Provider<FoodLogDao> foodLogDaoProvider,
      Provider<MeasurementDao> measurementDaoProvider, Provider<Context> contextProvider) {
    return new SettingsViewModel_Factory(prefsProvider, userDaoProvider, foodLogDaoProvider, measurementDaoProvider, contextProvider);
  }

  public static SettingsViewModel newInstance(UserPreferences prefs, UserDao userDao,
      FoodLogDao foodLogDao, MeasurementDao measurementDao, Context context) {
    return new SettingsViewModel(prefs, userDao, foodLogDao, measurementDao, context);
  }
}
