package com.example.weatherapp.presentation.ui.weather.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u001a\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\u0006\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u0017J\b\u0010#\u001a\u00020\u0017H\u0002R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006$"}, d2 = {"Lcom/example/weatherapp/presentation/ui/weather/viewmodel/ForecastViewModel;", "Landroidx/lifecycle/ViewModel;", "getDailyForecastUseCase", "Lcom/example/weatherapp/domain/usecase/weather/GetDailyForecastUseCase;", "getHourlyForecastUseCase", "Lcom/example/weatherapp/domain/usecase/weather/GetHourlyForecastUseCase;", "getAirQualityUseCase", "Lcom/example/weatherapp/domain/usecase/weather/GetAirQualityUseCase;", "getLifeIndicesUseCase", "Lcom/example/weatherapp/domain/usecase/weather/GetLifeIndicesUseCase;", "getCitiesUseCase", "Lcom/example/weatherapp/domain/usecase/city/GetCitiesUseCase;", "(Lcom/example/weatherapp/domain/usecase/weather/GetDailyForecastUseCase;Lcom/example/weatherapp/domain/usecase/weather/GetHourlyForecastUseCase;Lcom/example/weatherapp/domain/usecase/weather/GetAirQualityUseCase;Lcom/example/weatherapp/domain/usecase/weather/GetLifeIndicesUseCase;Lcom/example/weatherapp/domain/usecase/city/GetCitiesUseCase;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/weatherapp/presentation/ui/weather/viewmodel/ForecastDataState;", "currentCityId", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "loadAirQuality", "cityId", "forceRefresh", "", "loadAllData", "loadDailyForecast", "loadHourlyForecast", "loadLifeIndices", "observeCurrentCity", "refreshData", "retry", "updateLoadingState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ForecastViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.weather.GetDailyForecastUseCase getDailyForecastUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.weather.GetHourlyForecastUseCase getHourlyForecastUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.weather.GetAirQualityUseCase getAirQualityUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.weather.GetLifeIndicesUseCase getLifeIndicesUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.usecase.city.GetCitiesUseCase getCitiesUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastDataState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastDataState> state = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentCityId;
    
    @javax.inject.Inject()
    public ForecastViewModel(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.weather.GetDailyForecastUseCase getDailyForecastUseCase, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.weather.GetHourlyForecastUseCase getHourlyForecastUseCase, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.weather.GetAirQualityUseCase getAirQualityUseCase, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.weather.GetLifeIndicesUseCase getLifeIndicesUseCase, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.usecase.city.GetCitiesUseCase getCitiesUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastDataState> getState() {
        return null;
    }
    
    private final void observeCurrentCity() {
    }
    
    public final void loadAllData(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh) {
    }
    
    private final void loadDailyForecast(java.lang.String cityId, boolean forceRefresh) {
    }
    
    private final void loadHourlyForecast(java.lang.String cityId, boolean forceRefresh) {
    }
    
    private final void loadAirQuality(java.lang.String cityId, boolean forceRefresh) {
    }
    
    private final void loadLifeIndices(java.lang.String cityId, boolean forceRefresh) {
    }
    
    private final void updateLoadingState() {
    }
    
    public final void refreshData() {
    }
    
    public final void retry() {
    }
    
    public final void clearError() {
    }
}