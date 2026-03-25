package com.example.weatherapp.presentation.ui.weather.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0014H\u0002J\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0014R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u001e"}, d2 = {"Lcom/example/weatherapp/presentation/ui/weather/viewmodel/CurrentWeatherViewModel;", "Landroidx/lifecycle/ViewModel;", "getCurrentWeatherUseCase", "Lcom/example/weatherapp/domain/usecase/weather/GetCurrentWeatherUseCase;", "getCitiesUseCase", "Lcom/example/weatherapp/domain/usecase/city/GetCitiesUseCase;", "(Lcom/example/weatherapp/domain/usecase/weather/GetCurrentWeatherUseCase;Lcom/example/weatherapp/domain/usecase/city/GetCitiesUseCase;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/weatherapp/presentation/ui/weather/viewmodel/CurrentWeatherState;", "_uiState", "Lcom/example/weatherapp/presentation/common/UiState;", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "getUiState", "clearError", "", "loadCurrentCityAndWeather", "loadWeather", "cityId", "", "forceRefresh", "", "observeCities", "refreshWeather", "retry", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CurrentWeatherViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.weather.GetCurrentWeatherUseCase getCurrentWeatherUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.city.GetCitiesUseCase getCitiesUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.CurrentWeather>> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.CurrentWeather>> uiState = null;
    
    @javax.inject.Inject()
    public CurrentWeatherViewModel(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.weather.GetCurrentWeatherUseCase getCurrentWeatherUseCase, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.city.GetCitiesUseCase getCitiesUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.CurrentWeather>> getUiState() {
        return null;
    }
    
    private final void observeCities() {
    }
    
    public final void loadWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh) {
    }
    
    public final void refreshWeather() {
    }
    
    private final void loadCurrentCityAndWeather() {
    }
    
    public final void retry() {
    }
    
    public final void clearError() {
    }
}