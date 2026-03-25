package com.example.weatherapp.presentation.ui.weather.viewmodel;

import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase;
import com.example.weatherapp.domain.usecase.weather.GetAirQualityUseCase;
import com.example.weatherapp.domain.usecase.weather.GetDailyForecastUseCase;
import com.example.weatherapp.domain.usecase.weather.GetHourlyForecastUseCase;
import com.example.weatherapp.domain.usecase.weather.GetLifeIndicesUseCase;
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
public final class ForecastViewModel_Factory implements Factory<ForecastViewModel> {
  private final Provider<GetDailyForecastUseCase> getDailyForecastUseCaseProvider;

  private final Provider<GetHourlyForecastUseCase> getHourlyForecastUseCaseProvider;

  private final Provider<GetAirQualityUseCase> getAirQualityUseCaseProvider;

  private final Provider<GetLifeIndicesUseCase> getLifeIndicesUseCaseProvider;

  private final Provider<GetCitiesUseCase> getCitiesUseCaseProvider;

  public ForecastViewModel_Factory(
      Provider<GetDailyForecastUseCase> getDailyForecastUseCaseProvider,
      Provider<GetHourlyForecastUseCase> getHourlyForecastUseCaseProvider,
      Provider<GetAirQualityUseCase> getAirQualityUseCaseProvider,
      Provider<GetLifeIndicesUseCase> getLifeIndicesUseCaseProvider,
      Provider<GetCitiesUseCase> getCitiesUseCaseProvider) {
    this.getDailyForecastUseCaseProvider = getDailyForecastUseCaseProvider;
    this.getHourlyForecastUseCaseProvider = getHourlyForecastUseCaseProvider;
    this.getAirQualityUseCaseProvider = getAirQualityUseCaseProvider;
    this.getLifeIndicesUseCaseProvider = getLifeIndicesUseCaseProvider;
    this.getCitiesUseCaseProvider = getCitiesUseCaseProvider;
  }

  @Override
  public ForecastViewModel get() {
    return newInstance(getDailyForecastUseCaseProvider.get(), getHourlyForecastUseCaseProvider.get(), getAirQualityUseCaseProvider.get(), getLifeIndicesUseCaseProvider.get(), getCitiesUseCaseProvider.get());
  }

  public static ForecastViewModel_Factory create(
      Provider<GetDailyForecastUseCase> getDailyForecastUseCaseProvider,
      Provider<GetHourlyForecastUseCase> getHourlyForecastUseCaseProvider,
      Provider<GetAirQualityUseCase> getAirQualityUseCaseProvider,
      Provider<GetLifeIndicesUseCase> getLifeIndicesUseCaseProvider,
      Provider<GetCitiesUseCase> getCitiesUseCaseProvider) {
    return new ForecastViewModel_Factory(getDailyForecastUseCaseProvider, getHourlyForecastUseCaseProvider, getAirQualityUseCaseProvider, getLifeIndicesUseCaseProvider, getCitiesUseCaseProvider);
  }

  public static ForecastViewModel newInstance(GetDailyForecastUseCase getDailyForecastUseCase,
      GetHourlyForecastUseCase getHourlyForecastUseCase, GetAirQualityUseCase getAirQualityUseCase,
      GetLifeIndicesUseCase getLifeIndicesUseCase, GetCitiesUseCase getCitiesUseCase) {
    return new ForecastViewModel(getDailyForecastUseCase, getHourlyForecastUseCase, getAirQualityUseCase, getLifeIndicesUseCase, getCitiesUseCase);
  }
}
