package com.shaalevikas.app.data.remote;

import com.shaalevikas.app.data.local.SessionManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.ktor.client.HttpClient;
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
public final class SupabaseManager_Factory implements Factory<SupabaseManager> {
  private final Provider<HttpClient> httpClientProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public SupabaseManager_Factory(Provider<HttpClient> httpClientProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.httpClientProvider = httpClientProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public SupabaseManager get() {
    return newInstance(httpClientProvider.get(), sessionManagerProvider.get());
  }

  public static SupabaseManager_Factory create(Provider<HttpClient> httpClientProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new SupabaseManager_Factory(httpClientProvider, sessionManagerProvider);
  }

  public static SupabaseManager newInstance(HttpClient httpClient, SessionManager sessionManager) {
    return new SupabaseManager(httpClient, sessionManager);
  }
}
