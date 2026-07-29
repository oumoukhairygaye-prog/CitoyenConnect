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
public final class IncidentViewModel_Factory implements Factory<IncidentViewModel> {
  private final Provider<IncidentRepository> repositoryProvider;

  public IncidentViewModel_Factory(Provider<IncidentRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public IncidentViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static IncidentViewModel_Factory create(Provider<IncidentRepository> repositoryProvider) {
    return new IncidentViewModel_Factory(repositoryProvider);
  }

  public static IncidentViewModel newInstance(IncidentRepository repository) {
    return new IncidentViewModel(repository);
  }
}
