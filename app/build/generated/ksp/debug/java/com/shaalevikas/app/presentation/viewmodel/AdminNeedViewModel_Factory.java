package com.shaalevikas.app.presentation.viewmodel;

import com.shaalevikas.app.domain.repository.AuthRepository;
import com.shaalevikas.app.domain.repository.NeedRepository;
import com.shaalevikas.app.domain.repository.StorageRepository;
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
public final class AdminNeedViewModel_Factory implements Factory<AdminNeedViewModel> {
  private final Provider<NeedRepository> needRepositoryProvider;

  private final Provider<StorageRepository> storageRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public AdminNeedViewModel_Factory(Provider<NeedRepository> needRepositoryProvider,
      Provider<StorageRepository> storageRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.needRepositoryProvider = needRepositoryProvider;
    this.storageRepositoryProvider = storageRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public AdminNeedViewModel get() {
    return newInstance(needRepositoryProvider.get(), storageRepositoryProvider.get(), authRepositoryProvider.get());
  }

  public static AdminNeedViewModel_Factory create(Provider<NeedRepository> needRepositoryProvider,
      Provider<StorageRepository> storageRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new AdminNeedViewModel_Factory(needRepositoryProvider, storageRepositoryProvider, authRepositoryProvider);
  }

  public static AdminNeedViewModel newInstance(NeedRepository needRepository,
      StorageRepository storageRepository, AuthRepository authRepository) {
    return new AdminNeedViewModel(needRepository, storageRepository, authRepository);
  }
}
