package com.shaalevikas.app.presentation.viewmodel;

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
public final class HallOfFameViewModel_Factory implements Factory<HallOfFameViewModel> {
  private final Provider<PledgeRepository> pledgeRepositoryProvider;

  public HallOfFameViewModel_Factory(Provider<PledgeRepository> pledgeRepositoryProvider) {
    this.pledgeRepositoryProvider = pledgeRepositoryProvider;
  }

  @Override
  public HallOfFameViewModel get() {
    return newInstance(pledgeRepositoryProvider.get());
  }

  public static HallOfFameViewModel_Factory create(
      Provider<PledgeRepository> pledgeRepositoryProvider) {
    return new HallOfFameViewModel_Factory(pledgeRepositoryProvider);
  }

  public static HallOfFameViewModel newInstance(PledgeRepository pledgeRepository) {
    return new HallOfFameViewModel(pledgeRepository);
  }
}
