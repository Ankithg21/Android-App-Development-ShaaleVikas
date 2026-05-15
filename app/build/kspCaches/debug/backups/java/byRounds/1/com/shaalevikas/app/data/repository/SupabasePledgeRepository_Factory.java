package com.shaalevikas.app.data.repository;

import com.shaalevikas.app.data.local.SessionManager;
import com.shaalevikas.app.data.remote.SupabaseManager;
import com.shaalevikas.app.data.remote.SupabaseRealtimeService;
import com.shaalevikas.app.domain.repository.NeedRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class SupabasePledgeRepository_Factory implements Factory<SupabasePledgeRepository> {
  private final Provider<SupabaseManager> managerProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  private final Provider<SupabaseRealtimeService> realtimeServiceProvider;

  private final Provider<NeedRepository> needRepositoryProvider;

  public SupabasePledgeRepository_Factory(Provider<SupabaseManager> managerProvider,
      Provider<SessionManager> sessionManagerProvider,
      Provider<SupabaseRealtimeService> realtimeServiceProvider,
      Provider<NeedRepository> needRepositoryProvider) {
    this.managerProvider = managerProvider;
    this.sessionManagerProvider = sessionManagerProvider;
    this.realtimeServiceProvider = realtimeServiceProvider;
    this.needRepositoryProvider = needRepositoryProvider;
  }

  @Override
  public SupabasePledgeRepository get() {
    return newInstance(managerProvider.get(), sessionManagerProvider.get(), realtimeServiceProvider.get(), needRepositoryProvider.get());
  }

  public static SupabasePledgeRepository_Factory create(Provider<SupabaseManager> managerProvider,
      Provider<SessionManager> sessionManagerProvider,
      Provider<SupabaseRealtimeService> realtimeServiceProvider,
      Provider<NeedRepository> needRepositoryProvider) {
    return new SupabasePledgeRepository_Factory(managerProvider, sessionManagerProvider, realtimeServiceProvider, needRepositoryProvider);
  }

  public static SupabasePledgeRepository newInstance(SupabaseManager manager,
      SessionManager sessionManager, SupabaseRealtimeService realtimeService,
      NeedRepository needRepository) {
    return new SupabasePledgeRepository(manager, sessionManager, realtimeService, needRepository);
  }
}
