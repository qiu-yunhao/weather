package com.example.weatherapp.domain.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ,\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ,\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ,\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00172\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00172\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100\u00172\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\b\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c"}, d2 = {"Lcom/example/weatherapp/domain/repository/WeatherRepository;", "", "cleanExpiredCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAirQuality", "Lcom/example/weatherapp/data/Result;", "Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "cityId", "", "forceRefresh", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentWeather", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "getDailyForecast", "", "Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "getHourlyForecast", "Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "getLifeIndices", "Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "observeCurrentWeather", "Lkotlinx/coroutines/flow/Flow;", "observeDailyForecast", "observeHourlyForecast", "updateWeatherData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface WeatherRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<com.example.weatherapp.domain.model.Weather.CurrentWeather>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getHourlyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAirQuality(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<com.example.weatherapp.domain.model.Weather.AirQuality>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLifeIndices(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateWeatherData(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<kotlin.Unit>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cleanExpiredCache(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.example.weatherapp.domain.model.Weather.CurrentWeather> observeCurrentWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> observeDailyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> observeHourlyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}