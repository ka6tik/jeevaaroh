package com.nivora.app;

import androidx.hilt.work.HiltWorkerFactory;
import com.nivora.app.data.db.FoodDatabaseSeeder;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class NivoraApp_MembersInjector implements MembersInjector<NivoraApp> {
  private final Provider<FoodDatabaseSeeder> seederProvider;

  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public NivoraApp_MembersInjector(Provider<FoodDatabaseSeeder> seederProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.seederProvider = seederProvider;
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<NivoraApp> create(Provider<FoodDatabaseSeeder> seederProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new NivoraApp_MembersInjector(seederProvider, workerFactoryProvider);
  }

  @Override
  public void injectMembers(NivoraApp instance) {
    injectSeeder(instance, seederProvider.get());
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.nivora.app.NivoraApp.seeder")
  public static void injectSeeder(NivoraApp instance, FoodDatabaseSeeder seeder) {
    instance.seeder = seeder;
  }

  @InjectedFieldSignature("com.nivora.app.NivoraApp.workerFactory")
  public static void injectWorkerFactory(NivoraApp instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
