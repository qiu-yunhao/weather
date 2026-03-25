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
public final class DeleteCityUseCase_Factory implements Factory<DeleteCityUseCase> {
  private final Provider<CityRepository> cityRepositoryProvider;

  public DeleteCityUseCase_Factory(Provider<CityRepository> cityRepositoryProvider) {
    this.cityRepositoryProvider = cityRepositoryProvider;
  }

  @Override
  public DeleteCityUseCase get() {
    return newInstance(cityRepositoryProvider.get());
  }

  public static DeleteCityUseCase_Factory create(Provider<CityRepository> cityRepositoryProvider) {
    return new DeleteCityUseCase_Factory(cityRepositoryProvider);
  }

  public static DeleteCityUseCase newInstance(CityRepository cityRepository) {
    return new DeleteCityUseCase(cityRepository);
  }
}
