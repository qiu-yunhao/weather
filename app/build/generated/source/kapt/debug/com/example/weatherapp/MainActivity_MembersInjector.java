package com.example.weatherapp;

import com.example.weatherapp.data.location.GeoService;
import com.example.weatherapp.data.location.LocationService;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import error.NonExistentClass;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<LocationService> locationServiceProvider;

  private final Provider<NonExistentClass> cityRepositoryProvider;

  private final Provider<GeoService> geoServiceProvider;

  public MainActivity_MembersInjector(Provider<LocationService> locationServiceProvider,
      Provider<NonExistentClass> cityRepositoryProvider, Provider<GeoService> geoServiceProvider) {
    this.locationServiceProvider = locationServiceProvider;
    this.cityRepositoryProvider = cityRepositoryProvider;
    this.geoServiceProvider = geoServiceProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<LocationService> locationServiceProvider,
      Provider<NonExistentClass> cityRepositoryProvider, Provider<GeoService> geoServiceProvider) {
    return new MainActivity_MembersInjector(locationServiceProvider, cityRepositoryProvider, geoServiceProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectLocationService(instance, locationServiceProvider.get());
    injectCityRepository(instance, cityRepositoryProvider.get());
    injectGeoService(instance, geoServiceProvider.get());
  }

  @InjectedFieldSignature("com.example.weatherapp.MainActivity.locationService")
  public static void injectLocationService(MainActivity instance, LocationService locationService) {
    instance.locationService = locationService;
  }

  @InjectedFieldSignature("com.example.weatherapp.MainActivity.cityRepository")
  public static void injectCityRepository(MainActivity instance, NonExistentClass cityRepository) {
    instance.cityRepository = cityRepository;
  }

  @InjectedFieldSignature("com.example.weatherapp.MainActivity.geoService")
  public static void injectGeoService(MainActivity instance, GeoService geoService) {
    instance.geoService = geoService;
  }
}
