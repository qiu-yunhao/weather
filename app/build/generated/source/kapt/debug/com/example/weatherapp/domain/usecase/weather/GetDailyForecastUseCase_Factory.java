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
public final class GetDailyForecastUseCase_Factory implements Factory<GetDailyForecastUseCase> {
  private final Provider<WeatherRepository> weatherRepositoryProvider;

  public GetDailyForecastUseCase_Factory(Provider<WeatherRepository> weatherRepositoryProvider) {
    this.weatherRepositoryProvider = weatherRepositoryProvider;
  }

  @Override
  public GetDailyForecastUseCase get() {
    return newInstance(weatherRepositoryProvider.get());
  }

  public static GetDailyForecastUseCase_Factory create(
      Provider<WeatherRepository> weatherRepositoryProvider) {
    return new GetDailyForecastUseCase_Factory(weatherRepositoryProvider);
  }

  public static GetDailyForecastUseCase newInstance(WeatherRepository weatherRepository) {
    return new GetDailyForecastUseCase(weatherRepository);
  }
}
