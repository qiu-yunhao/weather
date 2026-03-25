package com.example.weatherapp.domain.usecase.city;

import com.example.weatherapp.domain.repository.CityRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class SetCurrentCityUseCase_Factory implements Factory<SetCurrentCityUseCase> {
  private final Provider<CityRepository> cityRepositoryProvider;

  public SetCurrentCityUseCase_Factory(Provider<CityRepository> cityRepositoryProvider) {
    this.cityRepositoryProvider = cityRepositoryProvider;
  }

  @Override
  public SetCurrentCityUseCase get() {
    return newInstance(cityRepositoryProvider.get());
  }

  public static SetCurrentCityUseCase_Factory create(
      Provider<CityRepository> cityRepositoryProvider) {
    return new SetCurrentCityUseCase_Factory(cityRepositoryProvider);
  }

  public static SetCurrentCityUseCase newInstance(CityRepository cityRepository) {
    return new SetCurrentCityUseCase(cityRepository);
  }
}
