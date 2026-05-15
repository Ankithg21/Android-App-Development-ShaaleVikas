package com.shaalevikas.app.presentation.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.shaalevikas.app.domain.repository.NeedRepository;
import com.shaalevikas.app.domain.repository.PledgeRepository;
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
public final class NeedDetailViewModel_Factory implements Factory<NeedDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<NeedRepository> needRepositoryProvider;

  private final Provider<PledgeRepository> pledgeRepositoryProvider;

  public NeedDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<NeedRepository> needRepositoryProvider,
      Provider<PledgeRepository> pledgeRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.needRepositoryProvider = needRepositoryProvider;
    this.pledgeRepositoryProvider = pledgeRepositoryProvider;
  }

  @Override
  public NeedDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), needRepositoryProvider.get(), pledgeRepositoryProvider.get());
  }

  public static NeedDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<NeedRepository> needRepositoryProvider,
      Provider<PledgeRepository> pledgeRepositoryProvider) {
    return new NeedDetailViewModel_Factory(savedStateHandleProvider, needRepositoryProvider, pledgeRepositoryProvider);
  }

  public static NeedDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      NeedRepository needRepository, PledgeRepository pledgeRepository) {
    return new NeedDetailViewModel(savedStateHandle, needRepository, pledgeRepository);
  }
}
