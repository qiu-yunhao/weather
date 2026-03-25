package com.example.weatherapp.presentation.ui.city.viewmodel;

import com.example.weatherapp.domain.usecase.city.AddCityUseCase;
import com.example.weatherapp.domain.usecase.city.SearchCityUseCase;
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
public final class CitySearchViewModel_Factory implements Factory<CitySearchViewModel> {
  private final Provider<SearchCityUseCase> searchCityUseCaseProvider;

  private final Provider<AddCityUseCase> addCityUseCaseProvider;

  public CitySearchViewModel_Factory(Provider<SearchCityUseCase> searchCityUseCaseProvider,
      Provider<AddCityUseCase> addCityUseCaseProvider) {
    this.searchCityUseCaseProvider = searchCityUseCaseProvider;
    this.addCityUseCaseProvider = addCityUseCaseProvider;
  }

  @Override
  public CitySearchViewModel get() {
    return newInstance(searchCityUseCaseProvider.get(), addCityUseCaseProvider.get());
  }

  public static CitySearchViewModel_Factory create(
      Provider<SearchCityUseCase> searchCityUseCaseProvider,
      Provider<AddCityUseCase> addCityUseCaseProvider) {
    return new CitySearchViewModel_Factory(searchCityUseCaseProvider, addCityUseCaseProvider);
  }

  public static CitySearchViewModel newInstance(SearchCityUseCase searchCityUseCase,
      AddCityUseCase addCityUseCase) {
    return new CitySearchViewModel(searchCityUseCase, addCityUseCase);
  }
}
