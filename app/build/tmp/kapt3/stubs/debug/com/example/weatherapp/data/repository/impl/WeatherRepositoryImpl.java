package com.example.weatherapp.data.repository.impl;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ&\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J*\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J*\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00150\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J*\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00150\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00150\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/example/weatherapp/data/repository/impl/WeatherRepositoryImpl;", "Lcom/example/weatherapp/domain/repository/WeatherRepository;", "weatherApi", "Lcom/example/weatherapp/data/remote/api/WeatherApi;", "weatherDao", "Lcom/example/weatherapp/data/local/dao/WeatherDao;", "(Lcom/example/weatherapp/data/remote/api/WeatherApi;Lcom/example/weatherapp/data/local/dao/WeatherDao;)V", "cleanExpiredCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAirQuality", "Lcom/example/weatherapp/data/Result;", "Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "cityId", "", "forceRefresh", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentWeather", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "getDailyForecast", "", "Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "getHourlyForecast", "Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "getLifeIndices", "Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "observeCurrentWeather", "Lkotlinx/coroutines/flow/Flow;", "observeDailyForecast", "observeHourlyForecast", "updateWeatherData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class WeatherRepositoryImpl implements com.example.weatherapp.domain.repository.WeatherRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.data.remote.api.WeatherApi weatherApi = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.data.local.dao.WeatherDao weatherDao = null;
    @java.lang.Deprecated()
    public static final long CACHE_DURATION = 10800000L;
    @org.jetbrains.annotations.NotNull()
    private static final com.example.weatherapp.data.repository.impl.WeatherRepositoryImpl.Companion Companion = null;
    
    @javax.inject.Inject()
    public WeatherRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.WeatherApi weatherApi, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.local.dao.WeatherDao weatherDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCurrentWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<com.example.weatherapp.domain.model.Weather.CurrentWeather>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getDailyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getHourlyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getAirQuality(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<com.example.weatherapp.domain.model.Weather.AirQuality>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getLifeIndices(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<? extends java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object updateWeatherData(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<kotlin.Unit>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object cleanExpiredCache(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.example.weatherapp.domain.model.Weather.CurrentWeather> observeCurrentWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> observeDailyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> observeHourlyForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/example/weatherapp/data/repository/impl/WeatherRepositoryImpl$Companion;", "", "()V", "CACHE_DURATION", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}