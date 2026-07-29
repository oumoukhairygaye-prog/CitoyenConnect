package com.tonnom.citoyenconnect.viewmodel;

import com.tonnom.citoyenconnect.data.repository.IncidentRepository;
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
public final class StatsViewModel_Factory implements Factory<StatsViewModel> {
  private final Provider<IncidentRepository> repositoryProvider;

  public StatsViewModel_Factory(Provider<IncidentRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public StatsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static StatsViewModel_Factory create(Provider<IncidentRepository> repositoryProvider) {
    return new StatsViewModel_Factory(repositoryProvider);
  }

  public static StatsViewModel newInstance(IncidentRepository repository) {
    return new StatsViewModel(repository);
  }
}
