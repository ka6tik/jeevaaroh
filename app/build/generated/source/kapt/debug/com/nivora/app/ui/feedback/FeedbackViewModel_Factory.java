package com.nivora.app.ui.feedback;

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
public final class FeedbackViewModel_Factory implements Factory<FeedbackViewModel> {
  private final Provider<UserPreferences> prefsProvider;

  public FeedbackViewModel_Factory(Provider<UserPreferences> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public FeedbackViewModel get() {
    return newInstance(prefsProvider.get());
  }

  public static FeedbackViewModel_Factory create(Provider<UserPreferences> prefsProvider) {
    return new FeedbackViewModel_Factory(prefsProvider);
  }

  public static FeedbackViewModel newInstance(UserPreferences prefs) {
    return new FeedbackViewModel(prefs);
  }
}
