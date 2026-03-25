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
public final class SearchCityUseCase_Factory implements Factory<SearchCityUseCase> {
  private final Provider<CityRepository> cityRepositoryProvider;

  public SearchCityUseCase_Factory(Provider<CityRepository> cityRepositoryProvider) {
    this.cityRepositoryProvider = cityRepositoryProvider;
  }

  @Override
  public SearchCityUseCase get() {
    return newInstance(cityRepositoryProvider.get());
  }

  public static SearchCityUseCase_Factory create(Provider<CityRepository> cityRepositoryProvider) {
    return new SearchCityUseCase_Factory(cityRepositoryProvider);
  }

  public static SearchCityUseCase newInstance(CityRepository cityRepository) {
    return new SearchCityUseCase(cityRepository);
  }
}
