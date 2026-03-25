package com.example.weatherapp.data.location;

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
public final class GeoService_Factory implements Factory<GeoService> {
  private final Provider<WeatherApi> weatherApiProvider;

  public GeoService_Factory(Provider<WeatherApi> weatherApiProvider) {
    this.weatherApiProvider = weatherApiProvider;
  }

  @Override
  public GeoService get() {
    return newInstance(weatherApiProvider.get());
  }

  public static GeoService_Factory create(Provider<WeatherApi> weatherApiProvider) {
    return new GeoService_Factory(weatherApiProvider);
  }

  public static GeoService newInstance(WeatherApi weatherApi) {
    return new GeoService(weatherApi);
  }
}
