package com.shaalevikas.app.data.remote;

import com.shaalevikas.app.data.local.SessionManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;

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
public final class SupabaseRealtimeService_Factory implements Factory<SupabaseRealtimeService> {
  private final Provider<SupabaseManager> managerProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  private final Provider<Json> jsonProvider;

  public SupabaseRealtimeService_Factory(Provider<SupabaseManager> managerProvider,
      Provider<SessionManager> sessionManagerProvider, Provider<Json> jsonProvider) {
    this.managerProvider = managerProvider;
    this.sessionManagerProvider = sessionManagerProvider;
    this.jsonProvider = jsonProvider;
  }

  @Override
  public SupabaseRealtimeService get() {
    return newInstance(managerProvider.get(), sessionManagerProvider.get(), jsonProvider.get());
  }

  public static SupabaseRealtimeService_Factory create(Provider<SupabaseManager> managerProvider,
      Provider<SessionManager> sessionManagerProvider, Provider<Json> jsonProvider) {
    return new SupabaseRealtimeService_Factory(managerProvider, sessionManagerProvider, jsonProvider);
  }

  public static SupabaseRealtimeService newInstance(SupabaseManager manager,
      SessionManager sessionManager, Json json) {
    return new SupabaseRealtimeService(manager, sessionManager, json);
  }
}
