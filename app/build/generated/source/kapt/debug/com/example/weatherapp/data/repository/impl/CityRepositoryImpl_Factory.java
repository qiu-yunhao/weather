package com.example.weatherapp.data.repository.impl;

import com.example.weatherapp.data.local.PreferencesManager;
import com.example.weatherapp.data.local.dao.CityDao;
import com.example.weatherapp.data.remote.api.WeatherApi;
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
public final class CityRepositoryImpl_Factory implements Factory<CityRepositoryImpl> {
  private final Provider<CityDao> cityDaoProvider;

  private final Provider<WeatherApi> weatherApiProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public CityRepositoryImpl_Factory(Provider<CityDao> cityDaoProvider,
      Provider<WeatherApi> weatherApiProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.cityDaoProvider = cityDaoProvider;
    this.weatherApiProvider = weatherApiProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public CityRepositoryImpl get() {
    return newInstance(cityDaoProvider.get(), weatherApiProvider.get(), preferencesManagerProvider.get());
  }

  public static CityRepositoryImpl_Factory create(Provider<CityDao> cityDaoProvider,
      Provider<WeatherApi> weatherApiProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new CityRepositoryImpl_Factory(cityDaoProvider, weatherApiProvider, preferencesManagerProvider);
  }

  public static CityRepositoryImpl newInstance(CityDao cityDao, WeatherApi weatherApi,
      PreferencesManager preferencesManager) {
    return new CityRepositoryImpl(cityDao, weatherApi, preferencesManager);
  }
}
