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
public final class AddCityUseCase_Factory implements Factory<AddCityUseCase> {
  private final Provider<CityRepository> cityRepositoryProvider;

  public AddCityUseCase_Factory(Provider<CityRepository> cityRepositoryProvider) {
    this.cityRepositoryProvider = cityRepositoryProvider;
  }

  @Override
  public AddCityUseCase get() {
    return newInstance(cityRepositoryProvider.get());
  }

  public static AddCityUseCase_Factory create(Provider<CityRepository> cityRepositoryProvider) {
    return new AddCityUseCase_Factory(cityRepositoryProvider);
  }

  public static AddCityUseCase newInstance(CityRepository cityRepository) {
    return new AddCityUseCase(cityRepository);
  }
}
