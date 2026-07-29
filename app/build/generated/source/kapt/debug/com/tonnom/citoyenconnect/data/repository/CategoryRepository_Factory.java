package com.tonnom.citoyenconnect.data.repository;

import com.tonnom.citoyenconnect.data.local.dao.CategoryDao;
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
public final class CategoryRepository_Factory implements Factory<CategoryRepository> {
  private final Provider<CategoryDao> daoProvider;

  public CategoryRepository_Factory(Provider<CategoryDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public CategoryRepository get() {
    return newInstance(daoProvider.get());
  }

  public static CategoryRepository_Factory create(Provider<CategoryDao> daoProvider) {
    return new CategoryRepository_Factory(daoProvider);
  }

  public static CategoryRepository newInstance(CategoryDao dao) {
    return new CategoryRepository(dao);
  }
}
