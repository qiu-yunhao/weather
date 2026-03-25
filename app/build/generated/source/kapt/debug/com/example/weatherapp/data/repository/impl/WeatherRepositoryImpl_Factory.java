package com.example.weatherapp.data.repository.impl;

import com.example.weatherapp.data.local.dao.WeatherDao;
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
public final class WeatherRepositoryImpl_Factory implements Factory<WeatherRepositoryImpl> {
  private final Provider<WeatherApi> weatherApiProvider;

  private final Provider<WeatherDao> weatherDaoProvider;

  public WeatherRepositoryImpl_Factory(Provider<WeatherApi> weatherApiProvider,
      Provider<WeatherDao> weatherDaoProvider) {
    this.weatherApiProvider = weatherApiProvider;
    this.weatherDaoProvider = weatherDaoProvider;
  }

  @Override
  public WeatherRepositoryImpl get() {
    return newInstance(weatherApiProvider.get(), weatherDaoProvider.get());
  }

  public static WeatherRepositoryImpl_Factory create(Provider<WeatherApi> weatherApiProvider,
      Provider<WeatherDao> weatherDaoProvider) {
    return new WeatherRepositoryImpl_Factory(weatherApiProvider, weatherDaoProvider);
  }

  public static WeatherRepositoryImpl newInstance(WeatherApi weatherApi, WeatherDao weatherDao) {
    return new WeatherRepositoryImpl(weatherApi, weatherDao);
  }
}
