package com.shaalevikas.app.data.repository;

import com.shaalevikas.app.data.local.SessionManager;
import com.shaalevikas.app.data.remote.SupabaseManager;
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
public final class SupabaseAuthRepository_Factory implements Factory<SupabaseAuthRepository> {
  private final Provider<SupabaseManager> managerProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public SupabaseAuthRepository_Factory(Provider<SupabaseManager> managerProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.managerProvider = managerProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public SupabaseAuthRepository get() {
    return newInstance(managerProvider.get(), sessionManagerProvider.get());
  }

  public static SupabaseAuthRepository_Factory create(Provider<SupabaseManager> managerProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new SupabaseAuthRepository_Factory(managerProvider, sessionManagerProvider);
  }

  public static SupabaseAuthRepository newInstance(SupabaseManager manager,
      SessionManager sessionManager) {
    return new SupabaseAuthRepository(manager, sessionManager);
  }
}
