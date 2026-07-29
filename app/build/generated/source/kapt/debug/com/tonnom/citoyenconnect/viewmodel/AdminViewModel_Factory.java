package com.tonnom.citoyenconnect.viewmodel;

import android.content.Context;
import com.tonnom.citoyenconnect.data.repository.IncidentRepository;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AdminViewModel_Factory implements Factory<AdminViewModel> {
  private final Provider<IncidentRepository> repositoryProvider;

  private final Provider<Context> contextProvider;

  public AdminViewModel_Factory(Provider<IncidentRepository> repositoryProvider,
      Provider<Context> contextProvider) {
    this.repositoryProvider = repositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public AdminViewModel get() {
    return newInstance(repositoryProvider.get(), contextProvider.get());
  }

  public static AdminViewModel_Factory create(Provider<IncidentRepository> repositoryProvider,
      Provider<Context> contextProvider) {
    return new AdminViewModel_Factory(repositoryProvider, contextProvider);
  }

  public static AdminViewModel newInstance(IncidentRepository repository, Context context) {
    return new AdminViewModel(repository, context);
  }
}
