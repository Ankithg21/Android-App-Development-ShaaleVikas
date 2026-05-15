package com.shaalevikas.app.data.repository;

import com.shaalevikas.app.data.remote.SupabaseManager;
import com.shaalevikas.app.data.remote.SupabaseRealtimeService;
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
public final class SupabaseNeedRepository_Factory implements Factory<SupabaseNeedRepository> {
  private final Provider<SupabaseManager> managerProvider;

  private final Provider<SupabaseRealtimeService> realtimeServiceProvider;

  public SupabaseNeedRepository_Factory(Provider<SupabaseManager> managerProvider,
      Provider<SupabaseRealtimeService> realtimeServiceProvider) {
    this.managerProvider = managerProvider;
    this.realtimeServiceProvider = realtimeServiceProvider;
  }

  @Override
  public SupabaseNeedRepository get() {
    return newInstance(managerProvider.get(), realtimeServiceProvider.get());
  }

  public static SupabaseNeedRepository_Factory create(Provider<SupabaseManager> managerProvider,
      Provider<SupabaseRealtimeService> realtimeServiceProvider) {
    return new SupabaseNeedRepository_Factory(managerProvider, realtimeServiceProvider);
  }

  public static SupabaseNeedRepository newInstance(SupabaseManager manager,
      SupabaseRealtimeService realtimeService) {
    return new SupabaseNeedRepository(manager, realtimeService);
  }
}
