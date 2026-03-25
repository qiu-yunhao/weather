package com.example.weatherapp;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.weatherapp.data.local.PreferencesManager;
import com.example.weatherapp.data.local.WeatherDatabase;
import com.example.weatherapp.data.local.dao.CityDao;
import com.example.weatherapp.data.local.dao.WeatherDao;
import com.example.weatherapp.data.remote.api.WeatherApi;
import com.example.weatherapp.data.repository.impl.CityRepositoryImpl;
import com.example.weatherapp.data.repository.impl.WeatherRepositoryImpl;
import com.example.weatherapp.di.AppModule_ProvidePreferencesManagerFactory;
import com.example.weatherapp.di.DatabaseModule_ProvideCityDaoFactory;
import com.example.weatherapp.di.DatabaseModule_ProvideWeatherDaoFactory;
import com.example.weatherapp.di.DatabaseModule_ProvideWeatherDatabaseFactory;
import com.example.weatherapp.di.NetworkModule_ProvideMoshiFactory;
import com.example.weatherapp.di.NetworkModule_ProvideOkHttpClientFactory;
import com.example.weatherapp.di.NetworkModule_ProvideRetrofitFactory;
import com.example.weatherapp.di.NetworkModule_ProvideWeatherApiFactory;
import com.example.weatherapp.domain.usecase.city.AddCityUseCase;
import com.example.weatherapp.domain.usecase.city.DeleteCityUseCase;
import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase;
import com.example.weatherapp.domain.usecase.city.SearchCityUseCase;
import com.example.weatherapp.domain.usecase.city.SetCurrentCityUseCase;
import com.example.weatherapp.domain.usecase.weather.GetAirQualityUseCase;
import com.example.weatherapp.domain.usecase.weather.GetCurrentWeatherUseCase;
import com.example.weatherapp.domain.usecase.weather.GetDailyForecastUseCase;
import com.example.weatherapp.domain.usecase.weather.GetHourlyForecastUseCase;
import com.example.weatherapp.domain.usecase.weather.GetLifeIndicesUseCase;
import com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel;
import com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel_HiltModules;
import com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel;
import com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel_HiltModules;
import com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel;
import com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel_HiltModules;
import com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel;
import com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel_HiltModules;
import com.squareup.moshi.Moshi;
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
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerApp_HiltComponents_SingletonC {
  private DaggerApp_HiltComponents_SingletonC() {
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

    public App_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements App_HiltComponents.ActivityRetainedC.Builder {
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
    public App_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements App_HiltComponents.ActivityC.Builder {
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
    public App_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements App_HiltComponents.FragmentC.Builder {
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
    public App_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements App_HiltComponents.ViewWithFragmentC.Builder {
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
    public App_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements App_HiltComponents.ViewC.Builder {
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
    public App_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements App_HiltComponents.ViewModelC.Builder {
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
    public App_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements App_HiltComponents.ServiceC.Builder {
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
    public App_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends App_HiltComponents.ViewWithFragmentC {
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

  private static final class FragmentCImpl extends App_HiltComponents.FragmentC {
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

  private static final class ViewCImpl extends App_HiltComponents.ViewC {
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

  private static final class ActivityCImpl extends App_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(4).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_city_viewmodel_CityListViewModel, CityListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_city_viewmodel_CitySearchViewModel, CitySearchViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_weather_viewmodel_CurrentWeatherViewModel, CurrentWeatherViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_weather_viewmodel_ForecastViewModel, ForecastViewModel_HiltModules.KeyModule.provide()).build());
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
      static String com_example_weatherapp_presentation_ui_weather_viewmodel_ForecastViewModel = "com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel";

      static String com_example_weatherapp_presentation_ui_city_viewmodel_CitySearchViewModel = "com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel";

      static String com_example_weatherapp_presentation_ui_weather_viewmodel_CurrentWeatherViewModel = "com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel";

      static String com_example_weatherapp_presentation_ui_city_viewmodel_CityListViewModel = "com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel";

      @KeepFieldType
      ForecastViewModel com_example_weatherapp_presentation_ui_weather_viewmodel_ForecastViewModel2;

      @KeepFieldType
      CitySearchViewModel com_example_weatherapp_presentation_ui_city_viewmodel_CitySearchViewModel2;

      @KeepFieldType
      CurrentWeatherViewModel com_example_weatherapp_presentation_ui_weather_viewmodel_CurrentWeatherViewModel2;

      @KeepFieldType
      CityListViewModel com_example_weatherapp_presentation_ui_city_viewmodel_CityListViewModel2;
    }
  }

  private static final class ViewModelCImpl extends App_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<CityListViewModel> cityListViewModelProvider;

    private Provider<CitySearchViewModel> citySearchViewModelProvider;

    private Provider<CurrentWeatherViewModel> currentWeatherViewModelProvider;

    private Provider<ForecastViewModel> forecastViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private GetCitiesUseCase getCitiesUseCase() {
      return new GetCitiesUseCase(singletonCImpl.cityRepositoryImplProvider.get());
    }

    private DeleteCityUseCase deleteCityUseCase() {
      return new DeleteCityUseCase(singletonCImpl.cityRepositoryImplProvider.get());
    }

    private SetCurrentCityUseCase setCurrentCityUseCase() {
      return new SetCurrentCityUseCase(singletonCImpl.cityRepositoryImplProvider.get());
    }

    private SearchCityUseCase searchCityUseCase() {
      return new SearchCityUseCase(singletonCImpl.cityRepositoryImplProvider.get());
    }

    private AddCityUseCase addCityUseCase() {
      return new AddCityUseCase(singletonCImpl.cityRepositoryImplProvider.get());
    }

    private GetCurrentWeatherUseCase getCurrentWeatherUseCase() {
      return new GetCurrentWeatherUseCase(singletonCImpl.weatherRepositoryImplProvider.get());
    }

    private GetDailyForecastUseCase getDailyForecastUseCase() {
      return new GetDailyForecastUseCase(singletonCImpl.weatherRepositoryImplProvider.get());
    }

    private GetHourlyForecastUseCase getHourlyForecastUseCase() {
      return new GetHourlyForecastUseCase(singletonCImpl.weatherRepositoryImplProvider.get());
    }

    private GetAirQualityUseCase getAirQualityUseCase() {
      return new GetAirQualityUseCase(singletonCImpl.weatherRepositoryImplProvider.get());
    }

    private GetLifeIndicesUseCase getLifeIndicesUseCase() {
      return new GetLifeIndicesUseCase(singletonCImpl.weatherRepositoryImplProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.cityListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.citySearchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.currentWeatherViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.forecastViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(4).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_city_viewmodel_CityListViewModel, ((Provider) cityListViewModelProvider)).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_city_viewmodel_CitySearchViewModel, ((Provider) citySearchViewModelProvider)).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_weather_viewmodel_CurrentWeatherViewModel, ((Provider) currentWeatherViewModelProvider)).put(LazyClassKeyProvider.com_example_weatherapp_presentation_ui_weather_viewmodel_ForecastViewModel, ((Provider) forecastViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_weatherapp_presentation_ui_city_viewmodel_CitySearchViewModel = "com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel";

      static String com_example_weatherapp_presentation_ui_weather_viewmodel_ForecastViewModel = "com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel";

      static String com_example_weatherapp_presentation_ui_weather_viewmodel_CurrentWeatherViewModel = "com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel";

      static String com_example_weatherapp_presentation_ui_city_viewmodel_CityListViewModel = "com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel";

      @KeepFieldType
      CitySearchViewModel com_example_weatherapp_presentation_ui_city_viewmodel_CitySearchViewModel2;

      @KeepFieldType
      ForecastViewModel com_example_weatherapp_presentation_ui_weather_viewmodel_ForecastViewModel2;

      @KeepFieldType
      CurrentWeatherViewModel com_example_weatherapp_presentation_ui_weather_viewmodel_CurrentWeatherViewModel2;

      @KeepFieldType
      CityListViewModel com_example_weatherapp_presentation_ui_city_viewmodel_CityListViewModel2;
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
          case 0: // com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel 
          return (T) new CityListViewModel(viewModelCImpl.getCitiesUseCase(), viewModelCImpl.deleteCityUseCase(), viewModelCImpl.setCurrentCityUseCase());

          case 1: // com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel 
          return (T) new CitySearchViewModel(viewModelCImpl.searchCityUseCase(), viewModelCImpl.addCityUseCase());

          case 2: // com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel 
          return (T) new CurrentWeatherViewModel(viewModelCImpl.getCurrentWeatherUseCase(), viewModelCImpl.getCitiesUseCase());

          case 3: // com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel 
          return (T) new ForecastViewModel(viewModelCImpl.getDailyForecastUseCase(), viewModelCImpl.getHourlyForecastUseCase(), viewModelCImpl.getAirQualityUseCase(), viewModelCImpl.getLifeIndicesUseCase(), viewModelCImpl.getCitiesUseCase());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends App_HiltComponents.ActivityRetainedC {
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

  private static final class ServiceCImpl extends App_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends App_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<WeatherDatabase> provideWeatherDatabaseProvider;

    private Provider<CityDao> provideCityDaoProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Moshi> provideMoshiProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<WeatherApi> provideWeatherApiProvider;

    private Provider<PreferencesManager> providePreferencesManagerProvider;

    private Provider<CityRepositoryImpl> cityRepositoryImplProvider;

    private Provider<WeatherDao> provideWeatherDaoProvider;

    private Provider<WeatherRepositoryImpl> weatherRepositoryImplProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideWeatherDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<WeatherDatabase>(singletonCImpl, 2));
      this.provideCityDaoProvider = DoubleCheck.provider(new SwitchingProvider<CityDao>(singletonCImpl, 1));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 5));
      this.provideMoshiProvider = DoubleCheck.provider(new SwitchingProvider<Moshi>(singletonCImpl, 6));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 4));
      this.provideWeatherApiProvider = DoubleCheck.provider(new SwitchingProvider<WeatherApi>(singletonCImpl, 3));
      this.providePreferencesManagerProvider = DoubleCheck.provider(new SwitchingProvider<PreferencesManager>(singletonCImpl, 7));
      this.cityRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<CityRepositoryImpl>(singletonCImpl, 0));
      this.provideWeatherDaoProvider = DoubleCheck.provider(new SwitchingProvider<WeatherDao>(singletonCImpl, 9));
      this.weatherRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<WeatherRepositoryImpl>(singletonCImpl, 8));
    }

    @Override
    public void injectApp(App app) {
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
          case 0: // com.example.weatherapp.data.repository.impl.CityRepositoryImpl 
          return (T) new CityRepositoryImpl(singletonCImpl.provideCityDaoProvider.get(), singletonCImpl.provideWeatherApiProvider.get(), singletonCImpl.providePreferencesManagerProvider.get());

          case 1: // com.example.weatherapp.data.local.dao.CityDao 
          return (T) DatabaseModule_ProvideCityDaoFactory.provideCityDao(singletonCImpl.provideWeatherDatabaseProvider.get());

          case 2: // com.example.weatherapp.data.local.WeatherDatabase 
          return (T) DatabaseModule_ProvideWeatherDatabaseFactory.provideWeatherDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.example.weatherapp.data.remote.api.WeatherApi 
          return (T) NetworkModule_ProvideWeatherApiFactory.provideWeatherApi(singletonCImpl.provideRetrofitProvider.get());

          case 4: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideMoshiProvider.get());

          case 5: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient();

          case 6: // com.squareup.moshi.Moshi 
          return (T) NetworkModule_ProvideMoshiFactory.provideMoshi();

          case 7: // com.example.weatherapp.data.local.PreferencesManager 
          return (T) AppModule_ProvidePreferencesManagerFactory.providePreferencesManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.example.weatherapp.data.repository.impl.WeatherRepositoryImpl 
          return (T) new WeatherRepositoryImpl(singletonCImpl.provideWeatherApiProvider.get(), singletonCImpl.provideWeatherDaoProvider.get());

          case 9: // com.example.weatherapp.data.local.dao.WeatherDao 
          return (T) DatabaseModule_ProvideWeatherDaoFactory.provideWeatherDao(singletonCImpl.provideWeatherDatabaseProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
