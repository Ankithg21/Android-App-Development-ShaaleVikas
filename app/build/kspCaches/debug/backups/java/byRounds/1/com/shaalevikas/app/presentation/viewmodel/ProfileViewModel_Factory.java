package com.shaalevikas.app.presentation.viewmodel;

import com.shaalevikas.app.domain.repository.AuthRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<PledgeRepository> pledgeRepositoryProvider;

  public ProfileViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<PledgeRepository> pledgeRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.pledgeRepositoryProvider = pledgeRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(authRepositoryProvider.get(), pledgeRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<PledgeRepository> pledgeRepositoryProvider) {
    return new ProfileViewModel_Factory(authRepositoryProvider, pledgeRepositoryProvider);
  }

  public static ProfileViewModel newInstance(AuthRepository authRepository,
      PledgeRepository pledgeRepository) {
    return new ProfileViewModel(authRepository, pledgeRepository);
  }
}
