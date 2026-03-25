package com.example.weatherapp.data.remote.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\"\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u000e\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/example/weatherapp/data/remote/api/WeatherApi;", "", "get24HourForecast", "Lcom/example/weatherapp/data/remote/api/response/ForecastResponse;", "location", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get7DayForecast", "getAirQuality", "Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse;", "getCurrentWeather", "Lcom/example/weatherapp/data/remote/api/response/CurrentWeatherResponse;", "getDailyIndices", "Lcom/example/weatherapp/data/remote/api/response/IndicesResponse;", "type", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeatherAlerts", "searchCities", "Lcom/example/weatherapp/data/remote/api/response/SearchCityResponse;", "app_debug"})
public abstract interface WeatherApi {
    
    @retrofit2.http.GET(value = "weather/now")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentWeather(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.remote.api.response.CurrentWeatherResponse> $completion);
    
    @retrofit2.http.GET(value = "weather/7d")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object get7DayForecast(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.remote.api.response.ForecastResponse> $completion);
    
    @retrofit2.http.GET(value = "weather/24h")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object get24HourForecast(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.remote.api.response.ForecastResponse> $completion);
    
    @retrofit2.http.GET(value = "air/now")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAirQuality(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.remote.api.response.AirQualityResponse> $completion);
    
    @retrofit2.http.GET(value = "indices/1d")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyIndices(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @retrofit2.http.Query(value = "type")
    @org.jetbrains.annotations.NotNull()
    java.lang.String type, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.remote.api.response.IndicesResponse> $completion);
    
    @retrofit2.http.GET(value = "warning/now")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getWeatherAlerts(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<java.lang.Object> $completion);
    
    @retrofit2.http.GET(value = "city/lookup")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchCities(@retrofit2.http.Query(value = "location")
    @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.remote.api.response.SearchCityResponse> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}