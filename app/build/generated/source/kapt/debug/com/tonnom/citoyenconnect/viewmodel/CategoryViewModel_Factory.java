package com.tonnom.citoyenconnect.viewmodel;

import com.tonnom.citoyenconnect.data.repository.CategoryRepository;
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
public final class CategoryViewModel_Factory implements Factory<CategoryViewModel> {
  private final Provider<CategoryRepository> repositoryProvider;

  public CategoryViewModel_Factory(Provider<CategoryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CategoryViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CategoryViewModel_Factory create(Provider<CategoryRepository> repositoryProvider) {
    return new CategoryViewModel_Factory(repositoryProvider);
  }

  public static CategoryViewModel newInstance(CategoryRepository repository) {
    return new CategoryViewModel(repository);
  }
}
