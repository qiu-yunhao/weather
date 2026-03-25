package com.example.weatherapp.presentation.ui.city.viewmodel;

import com.example.weatherapp.domain.usecase.city.DeleteCityUseCase;
import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase;
import com.example.weatherapp.domain.usecase.city.SetCurrentCityUseCase;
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
public final class CityListViewModel_Factory implements Factory<CityListViewModel> {
  private final Provider<GetCitiesUseCase> getCitiesUseCaseProvider;

  private final Provider<DeleteCityUseCase> deleteCityUseCaseProvider;

  private final Provider<SetCurrentCityUseCase> setCurrentCityUseCaseProvider;

  public CityListViewModel_Factory(Provider<GetCitiesUseCase> getCitiesUseCaseProvider,
      Provider<DeleteCityUseCase> deleteCityUseCaseProvider,
      Provider<SetCurrentCityUseCase> setCurrentCityUseCaseProvider) {
    this.getCitiesUseCaseProvider = getCitiesUseCaseProvider;
    this.deleteCityUseCaseProvider = deleteCityUseCaseProvider;
    this.setCurrentCityUseCaseProvider = setCurrentCityUseCaseProvider;
  }

  @Override
  public CityListViewModel get() {
    return newInstance(getCitiesUseCaseProvider.get(), deleteCityUseCaseProvider.get(), setCurrentCityUseCaseProvider.get());
  }

  public static CityListViewModel_Factory create(
      Provider<GetCitiesUseCase> getCitiesUseCaseProvider,
      Provider<DeleteCityUseCase> deleteCityUseCaseProvider,
      Provider<SetCurrentCityUseCase> setCurrentCityUseCaseProvider) {
    return new CityListViewModel_Factory(getCitiesUseCaseProvider, deleteCityUseCaseProvider, setCurrentCityUseCaseProvider);
  }

  public static CityListViewModel newInstance(GetCitiesUseCase getCitiesUseCase,
      DeleteCityUseCase deleteCityUseCase, SetCurrentCityUseCase setCurrentCityUseCase) {
    return new CityListViewModel(getCitiesUseCase, deleteCityUseCase, setCurrentCityUseCase);
  }
}
