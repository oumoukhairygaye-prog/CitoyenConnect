package com.tonnom.citoyenconnect.di;

import com.tonnom.citoyenconnect.data.remote.api.IncidentApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class NetworkModule_ProvideIncidentApiServiceFactory implements Factory<IncidentApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideIncidentApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public IncidentApiService get() {
    return provideIncidentApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideIncidentApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideIncidentApiServiceFactory(retrofitProvider);
  }

  public static IncidentApiService provideIncidentApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideIncidentApiService(retrofit));
  }
}
