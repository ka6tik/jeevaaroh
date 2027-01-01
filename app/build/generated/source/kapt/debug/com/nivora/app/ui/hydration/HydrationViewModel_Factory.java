package com.nivora.app.ui.hydration;

import com.nivora.app.data.datastore.UserPreferences;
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
public final class HydrationViewModel_Factory implements Factory<HydrationViewModel> {
  private final Provider<UserPreferences> prefsProvider;

  public HydrationViewModel_Factory(Provider<UserPreferences> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public HydrationViewModel get() {
    return newInstance(prefsProvider.get());
  }

  public static HydrationViewModel_Factory create(Provider<UserPreferences> prefsProvider) {
    return new HydrationViewModel_Factory(prefsProvider);
  }

  public static HydrationViewModel newInstance(UserPreferences prefs) {
    return new HydrationViewModel(prefs);
  }
}
