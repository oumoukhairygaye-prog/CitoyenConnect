package com.tonnom.citoyenconnect.data.repository;

import com.tonnom.citoyenconnect.data.local.dao.IncidentDao;
import com.tonnom.citoyenconnect.data.remote.api.IncidentApiService;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class IncidentRepository_Factory implements Factory<IncidentRepository> {
  private final Provider<IncidentDao> daoProvider;

  private final Provider<IncidentApiService> apiProvider;

  public IncidentRepository_Factory(Provider<IncidentDao> daoProvider,
      Provider<IncidentApiService> apiProvider) {
    this.daoProvider = daoProvider;
    this.apiProvider = apiProvider;
  }

  @Override
  public IncidentRepository get() {
    return newInstance(daoProvider.get(), apiProvider.get());
  }

  public static IncidentRepository_Factory create(Provider<IncidentDao> daoProvider,
      Provider<IncidentApiService> apiProvider) {
    return new IncidentRepository_Factory(daoProvider, apiProvider);
  }

  public static IncidentRepository newInstance(IncidentDao dao, IncidentApiService api) {
    return new IncidentRepository(dao, api);
  }
}
