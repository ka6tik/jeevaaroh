package com.nivora.app.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.nivora.app.data.datastore.UserPreferences;
import dagger.internal.DaggerGenerated;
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
public final class ReminderWorker_Factory {
  private final Provider<UserPreferences> prefsProvider;

  public ReminderWorker_Factory(Provider<UserPreferences> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  public ReminderWorker get(Context appContext, WorkerParameters params) {
    return newInstance(appContext, params, prefsProvider.get());
  }

  public static ReminderWorker_Factory create(Provider<UserPreferences> prefsProvider) {
    return new ReminderWorker_Factory(prefsProvider);
  }

  public static ReminderWorker newInstance(Context appContext, WorkerParameters params,
      UserPreferences prefs) {
    return new ReminderWorker(appContext, params, prefs);
  }
}
