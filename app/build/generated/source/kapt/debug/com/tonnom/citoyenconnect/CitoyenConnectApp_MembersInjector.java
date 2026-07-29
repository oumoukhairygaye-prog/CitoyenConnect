package com.tonnom.citoyenconnect;

import androidx.hilt.work.HiltWorkerFactory;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class CitoyenConnectApp_MembersInjector implements MembersInjector<CitoyenConnectApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public CitoyenConnectApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<CitoyenConnectApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new CitoyenConnectApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(CitoyenConnectApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.tonnom.citoyenconnect.CitoyenConnectApp.workerFactory")
  public static void injectWorkerFactory(CitoyenConnectApp instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
