package com.shaalevikas.app.presentation.viewmodel;

import com.shaalevikas.app.domain.repository.NeedRepository;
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
    "cast"
})
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<NeedRepository> needRepositoryProvider;

  public HomeViewModel_Factory(Provider<NeedRepository> needRepositoryProvider) {
    this.needRepositoryProvider = needRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(needRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<NeedRepository> needRepositoryProvider) {
    return new HomeViewModel_Factory(needRepositoryProvider);
  }

  public static HomeViewModel newInstance(NeedRepository needRepository) {
    return new HomeViewModel(needRepository);
  }
}
