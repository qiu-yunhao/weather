package com.example.weatherapp.presentation.ui.weather.viewmodel;

import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase;
import com.example.weatherapp.domain.usecase.weather.GetCurrentWeatherUseCase;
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
public final class CurrentWeatherViewModel_Factory implements Factory<CurrentWeatherViewModel> {
  private final Provider<GetCurrentWeatherUseCase> getCurrentWeatherUseCaseProvider;

  private final Provider<GetCitiesUseCase> getCitiesUseCaseProvider;

  public CurrentWeatherViewModel_Factory(
      Provider<GetCurrentWeatherUseCase> getCurrentWeatherUseCaseProvider,
      Provider<GetCitiesUseCase> getCitiesUseCaseProvider) {
    this.getCurrentWeatherUseCaseProvider = getCurrentWeatherUseCaseProvider;
    this.getCitiesUseCaseProvider = getCitiesUseCaseProvider;
  }

  @Override
  public CurrentWeatherViewModel get() {
    return newInstance(getCurrentWeatherUseCaseProvider.get(), getCitiesUseCaseProvider.get());
  }

  public static CurrentWeatherViewModel_Factory create(
      Provider<GetCurrentWeatherUseCase> getCurrentWeatherUseCaseProvider,
      Provider<GetCitiesUseCase> getCitiesUseCaseProvider) {
    return new CurrentWeatherViewModel_Factory(getCurrentWeatherUseCaseProvider, getCitiesUseCaseProvider);
  }

  public static CurrentWeatherViewModel newInstance(
      GetCurrentWeatherUseCase getCurrentWeatherUseCase, GetCitiesUseCase getCitiesUseCase) {
    return new CurrentWeatherViewModel(getCurrentWeatherUseCase, getCitiesUseCase);
  }
}
