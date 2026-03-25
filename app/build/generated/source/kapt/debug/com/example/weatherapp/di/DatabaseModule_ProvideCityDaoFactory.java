package com.example.weatherapp.di;

import com.example.weatherapp.data.local.WeatherDatabase;
import com.example.weatherapp.data.local.dao.CityDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideCityDaoFactory implements Factory<CityDao> {
  private final Provider<WeatherDatabase> databaseProvider;

  public DatabaseModule_ProvideCityDaoFactory(Provider<WeatherDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CityDao get() {
    return provideCityDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideCityDaoFactory create(
      Provider<WeatherDatabase> databaseProvider) {
    return new DatabaseModule_ProvideCityDaoFactory(databaseProvider);
  }

  public static CityDao provideCityDao(WeatherDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCityDao(database));
  }
}
