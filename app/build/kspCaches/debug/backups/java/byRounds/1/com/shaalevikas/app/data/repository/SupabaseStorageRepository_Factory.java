package com.shaalevikas.app.data.repository;

import android.content.Context;
import com.shaalevikas.app.data.local.SessionManager;
import com.shaalevikas.app.data.remote.SupabaseManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class SupabaseStorageRepository_Factory implements Factory<SupabaseStorageRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<SupabaseManager> managerProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public SupabaseStorageRepository_Factory(Provider<Context> contextProvider,
      Provider<SupabaseManager> managerProvider, Provider<SessionManager> sessionManagerProvider) {
    this.contextProvider = contextProvider;
    this.managerProvider = managerProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public SupabaseStorageRepository get() {
    return newInstance(contextProvider.get(), managerProvider.get(), sessionManagerProvider.get());
  }

  public static SupabaseStorageRepository_Factory create(Provider<Context> contextProvider,
      Provider<SupabaseManager> managerProvider, Provider<SessionManager> sessionManagerProvider) {
    return new SupabaseStorageRepository_Factory(contextProvider, managerProvider, sessionManagerProvider);
  }

  public static SupabaseStorageRepository newInstance(Context context, SupabaseManager manager,
      SessionManager sessionManager) {
    return new SupabaseStorageRepository(context, manager, sessionManager);
  }
}
