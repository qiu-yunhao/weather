package com.example.weatherapp.domain.usecase.weather;

import com.example.weatherapp.domain.repository.WeatherRepository;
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
public final class GetLifeIndicesUseCase_Factory implements Factory<GetLifeIndicesUseCase> {
  private final Provider<WeatherRepository> weatherRepositoryProvider;

  public GetLifeIndicesUseCase_Factory(Provider<WeatherRepository> weatherRepositoryProvider) {
    this.weatherRepositoryProvider = weatherRepositoryProvider;
  }

  @Override
  public GetLifeIndicesUseCase get() {
    return newInstance(weatherRepositoryProvider.get());
  }

  public static GetLifeIndicesUseCase_Factory create(
      Provider<WeatherRepository> weatherRepositoryProvider) {
    return new GetLifeIndicesUseCase_Factory(weatherRepositoryProvider);
  }

  public static GetLifeIndicesUseCase newInstance(WeatherRepository weatherRepository) {
    return new GetLifeIndicesUseCase(weatherRepository);
  }
}
