package com.shaalevikas.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.shaalevikas.app.data.local.SessionManager;
import com.shaalevikas.app.data.remote.SupabaseManager;
import com.shaalevikas.app.data.remote.SupabaseRealtimeService;
import com.shaalevikas.app.data.repository.SupabaseAuthRepository;
import com.shaalevikas.app.data.repository.SupabaseNeedRepository;
import com.shaalevikas.app.data.repository.SupabasePledgeRepository;
import com.shaalevikas.app.data.repository.SupabaseStorageRepository;
import com.shaalevikas.app.di.NetworkModule_ProvideHttpClientFactory;
import com.shaalevikas.app.di.NetworkModule_ProvideJsonFactory;
import com.shaalevikas.app.presentation.viewmodel.AdminNeedViewModel;
import com.shaalevikas.app.presentation.viewmodel.AdminNeedViewModel_HiltModules;
import com.shaalevikas.app.presentation.viewmodel.AuthViewModel;
import com.shaalevikas.app.presentation.viewmodel.AuthViewModel_HiltModules;
import com.shaalevikas.app.presentation.viewmodel.GalleryViewModel;
import com.shaalevikas.app.presentation.viewmodel.GalleryViewModel_HiltModules;
import com.shaalevikas.app.presentation.viewmodel.HallOfFameViewModel;
import com.shaalevikas.app.presentation.viewmodel.HallOfFameViewModel_HiltModules;
import com.shaalevikas.app.presentation.viewmodel.HomeViewModel;
import com.shaalevikas.app.presentation.viewmodel.HomeViewModel_HiltModules;
import com.shaalevikas.app.presentation.viewmodel.NeedDetailViewModel;
import com.shaalevikas.app.presentation.viewmodel.NeedDetailViewModel_HiltModules;
import com.shaalevikas.app.presentation.viewmodel.ProfileViewModel;
import com.shaalevikas.app.presentation.viewmodel.ProfileViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import io.ktor.client.HttpClient;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import kotlinx.serialization.json.Json;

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
public final class DaggerShaaleVikasApplication_HiltComponents_SingletonC {
  private DaggerShaaleVikasApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public ShaaleVikasApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements ShaaleVikasApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements ShaaleVikasApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements ShaaleVikasApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements ShaaleVikasApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements ShaaleVikasApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements ShaaleVikasApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements ShaaleVikasApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public ShaaleVikasApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends ShaaleVikasApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends ShaaleVikasApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends ShaaleVikasApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends ShaaleVikasApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(7).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_AdminNeedViewModel, AdminNeedViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_GalleryViewModel, GalleryViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_HallOfFameViewModel, HallOfFameViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_NeedDetailViewModel, NeedDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_shaalevikas_app_presentation_viewmodel_HomeViewModel = "com.shaalevikas.app.presentation.viewmodel.HomeViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_ProfileViewModel = "com.shaalevikas.app.presentation.viewmodel.ProfileViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_NeedDetailViewModel = "com.shaalevikas.app.presentation.viewmodel.NeedDetailViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_HallOfFameViewModel = "com.shaalevikas.app.presentation.viewmodel.HallOfFameViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_AuthViewModel = "com.shaalevikas.app.presentation.viewmodel.AuthViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_AdminNeedViewModel = "com.shaalevikas.app.presentation.viewmodel.AdminNeedViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_GalleryViewModel = "com.shaalevikas.app.presentation.viewmodel.GalleryViewModel";

      @KeepFieldType
      HomeViewModel com_shaalevikas_app_presentation_viewmodel_HomeViewModel2;

      @KeepFieldType
      ProfileViewModel com_shaalevikas_app_presentation_viewmodel_ProfileViewModel2;

      @KeepFieldType
      NeedDetailViewModel com_shaalevikas_app_presentation_viewmodel_NeedDetailViewModel2;

      @KeepFieldType
      HallOfFameViewModel com_shaalevikas_app_presentation_viewmodel_HallOfFameViewModel2;

      @KeepFieldType
      AuthViewModel com_shaalevikas_app_presentation_viewmodel_AuthViewModel2;

      @KeepFieldType
      AdminNeedViewModel com_shaalevikas_app_presentation_viewmodel_AdminNeedViewModel2;

      @KeepFieldType
      GalleryViewModel com_shaalevikas_app_presentation_viewmodel_GalleryViewModel2;
    }
  }

  private static final class ViewModelCImpl extends ShaaleVikasApplication_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AdminNeedViewModel> adminNeedViewModelProvider;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<GalleryViewModel> galleryViewModelProvider;

    private Provider<HallOfFameViewModel> hallOfFameViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<NeedDetailViewModel> needDetailViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.adminNeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.galleryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.hallOfFameViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.needDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(7).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_AdminNeedViewModel, ((Provider) adminNeedViewModelProvider)).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_GalleryViewModel, ((Provider) galleryViewModelProvider)).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_HallOfFameViewModel, ((Provider) hallOfFameViewModelProvider)).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_NeedDetailViewModel, ((Provider) needDetailViewModelProvider)).put(LazyClassKeyProvider.com_shaalevikas_app_presentation_viewmodel_ProfileViewModel, ((Provider) profileViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_shaalevikas_app_presentation_viewmodel_AuthViewModel = "com.shaalevikas.app.presentation.viewmodel.AuthViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_NeedDetailViewModel = "com.shaalevikas.app.presentation.viewmodel.NeedDetailViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_ProfileViewModel = "com.shaalevikas.app.presentation.viewmodel.ProfileViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_HomeViewModel = "com.shaalevikas.app.presentation.viewmodel.HomeViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_AdminNeedViewModel = "com.shaalevikas.app.presentation.viewmodel.AdminNeedViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_GalleryViewModel = "com.shaalevikas.app.presentation.viewmodel.GalleryViewModel";

      static String com_shaalevikas_app_presentation_viewmodel_HallOfFameViewModel = "com.shaalevikas.app.presentation.viewmodel.HallOfFameViewModel";

      @KeepFieldType
      AuthViewModel com_shaalevikas_app_presentation_viewmodel_AuthViewModel2;

      @KeepFieldType
      NeedDetailViewModel com_shaalevikas_app_presentation_viewmodel_NeedDetailViewModel2;

      @KeepFieldType
      ProfileViewModel com_shaalevikas_app_presentation_viewmodel_ProfileViewModel2;

      @KeepFieldType
      HomeViewModel com_shaalevikas_app_presentation_viewmodel_HomeViewModel2;

      @KeepFieldType
      AdminNeedViewModel com_shaalevikas_app_presentation_viewmodel_AdminNeedViewModel2;

      @KeepFieldType
      GalleryViewModel com_shaalevikas_app_presentation_viewmodel_GalleryViewModel2;

      @KeepFieldType
      HallOfFameViewModel com_shaalevikas_app_presentation_viewmodel_HallOfFameViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.shaalevikas.app.presentation.viewmodel.AdminNeedViewModel 
          return (T) new AdminNeedViewModel(singletonCImpl.supabaseNeedRepositoryProvider.get(), singletonCImpl.supabaseStorageRepositoryProvider.get(), singletonCImpl.supabaseAuthRepositoryProvider.get());

          case 1: // com.shaalevikas.app.presentation.viewmodel.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.supabaseAuthRepositoryProvider.get());

          case 2: // com.shaalevikas.app.presentation.viewmodel.GalleryViewModel 
          return (T) new GalleryViewModel(singletonCImpl.supabaseNeedRepositoryProvider.get());

          case 3: // com.shaalevikas.app.presentation.viewmodel.HallOfFameViewModel 
          return (T) new HallOfFameViewModel(singletonCImpl.supabasePledgeRepositoryProvider.get());

          case 4: // com.shaalevikas.app.presentation.viewmodel.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.supabaseNeedRepositoryProvider.get());

          case 5: // com.shaalevikas.app.presentation.viewmodel.NeedDetailViewModel 
          return (T) new NeedDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.supabaseNeedRepositoryProvider.get(), singletonCImpl.supabasePledgeRepositoryProvider.get());

          case 6: // com.shaalevikas.app.presentation.viewmodel.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.supabaseAuthRepositoryProvider.get(), singletonCImpl.supabasePledgeRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends ShaaleVikasApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends ShaaleVikasApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends ShaaleVikasApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<Json> provideJsonProvider;

    private Provider<HttpClient> provideHttpClientProvider;

    private Provider<SessionManager> sessionManagerProvider;

    private Provider<SupabaseManager> supabaseManagerProvider;

    private Provider<SupabaseRealtimeService> supabaseRealtimeServiceProvider;

    private Provider<SupabaseNeedRepository> supabaseNeedRepositoryProvider;

    private Provider<SupabaseStorageRepository> supabaseStorageRepositoryProvider;

    private Provider<SupabaseAuthRepository> supabaseAuthRepositoryProvider;

    private Provider<SupabasePledgeRepository> supabasePledgeRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideJsonProvider = DoubleCheck.provider(new SwitchingProvider<Json>(singletonCImpl, 3));
      this.provideHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<HttpClient>(singletonCImpl, 2));
      this.sessionManagerProvider = DoubleCheck.provider(new SwitchingProvider<SessionManager>(singletonCImpl, 4));
      this.supabaseManagerProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseManager>(singletonCImpl, 1));
      this.supabaseRealtimeServiceProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseRealtimeService>(singletonCImpl, 5));
      this.supabaseNeedRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseNeedRepository>(singletonCImpl, 0));
      this.supabaseStorageRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseStorageRepository>(singletonCImpl, 6));
      this.supabaseAuthRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseAuthRepository>(singletonCImpl, 7));
      this.supabasePledgeRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SupabasePledgeRepository>(singletonCImpl, 8));
    }

    @Override
    public void injectShaaleVikasApplication(ShaaleVikasApplication arg0) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.shaalevikas.app.data.repository.SupabaseNeedRepository 
          return (T) new SupabaseNeedRepository(singletonCImpl.supabaseManagerProvider.get(), singletonCImpl.supabaseRealtimeServiceProvider.get());

          case 1: // com.shaalevikas.app.data.remote.SupabaseManager 
          return (T) new SupabaseManager(singletonCImpl.provideHttpClientProvider.get(), singletonCImpl.sessionManagerProvider.get());

          case 2: // io.ktor.client.HttpClient 
          return (T) NetworkModule_ProvideHttpClientFactory.provideHttpClient(singletonCImpl.provideJsonProvider.get());

          case 3: // kotlinx.serialization.json.Json 
          return (T) NetworkModule_ProvideJsonFactory.provideJson();

          case 4: // com.shaalevikas.app.data.local.SessionManager 
          return (T) new SessionManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.shaalevikas.app.data.remote.SupabaseRealtimeService 
          return (T) new SupabaseRealtimeService(singletonCImpl.supabaseManagerProvider.get(), singletonCImpl.sessionManagerProvider.get(), singletonCImpl.provideJsonProvider.get());

          case 6: // com.shaalevikas.app.data.repository.SupabaseStorageRepository 
          return (T) new SupabaseStorageRepository(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.supabaseManagerProvider.get(), singletonCImpl.sessionManagerProvider.get());

          case 7: // com.shaalevikas.app.data.repository.SupabaseAuthRepository 
          return (T) new SupabaseAuthRepository(singletonCImpl.supabaseManagerProvider.get(), singletonCImpl.sessionManagerProvider.get());

          case 8: // com.shaalevikas.app.data.repository.SupabasePledgeRepository 
          return (T) new SupabasePledgeRepository(singletonCImpl.supabaseManagerProvider.get(), singletonCImpl.sessionManagerProvider.get(), singletonCImpl.supabaseRealtimeServiceProvider.get(), singletonCImpl.supabaseNeedRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
