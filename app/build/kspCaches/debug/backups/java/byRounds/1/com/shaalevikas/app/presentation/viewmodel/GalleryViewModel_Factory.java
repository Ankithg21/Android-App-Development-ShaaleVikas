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
public final class GalleryViewModel_Factory implements Factory<GalleryViewModel> {
  private final Provider<NeedRepository> needRepositoryProvider;

  public GalleryViewModel_Factory(Provider<NeedRepository> needRepositoryProvider) {
    this.needRepositoryProvider = needRepositoryProvider;
  }

  @Override
  public GalleryViewModel get() {
    return newInstance(needRepositoryProvider.get());
  }

  public static GalleryViewModel_Factory create(Provider<NeedRepository> needRepositoryProvider) {
    return new GalleryViewModel_Factory(needRepositoryProvider);
  }

  public static GalleryViewModel newInstance(NeedRepository needRepository) {
    return new GalleryViewModel(needRepository);
  }
}
