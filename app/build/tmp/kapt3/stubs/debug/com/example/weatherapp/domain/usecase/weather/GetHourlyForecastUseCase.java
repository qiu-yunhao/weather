package com.example.weatherapp.domain.usecase.weather;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086B\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/example/weatherapp/domain/usecase/weather/GetHourlyForecastUseCase;", "", "weatherRepository", "Lcom/example/weatherapp/domain/repository/WeatherRepository;", "(Lcom/example/weatherapp/domain/repository/WeatherRepository;)V", "invoke", "Lcom/example/weatherapp/data/Result;", "", "Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "cityId", "", "forceRefresh", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GetHourlyForecastUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.domain.repository.WeatherRepository weatherRepository = null;
    
    @javax.inject.Inject()
    public GetHourlyForecastUseCase(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.repository.WeatherRepository weatherRepository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>>> $completion) {
        return null;
    }
}