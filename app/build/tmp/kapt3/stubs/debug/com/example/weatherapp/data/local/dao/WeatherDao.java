package com.example.weatherapp.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010 J$\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0097@\u00a2\u0006\u0002\u0010#\u00a8\u0006$"}, d2 = {"Lcom/example/weatherapp/data/local/dao/WeatherDao;", "", "deleteCurrentWeather", "", "cityId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteForecasts", "deleteForecastsOlderThan", "expiredTime", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWeatherOlderThan", "getCurrentWeather", "Lcom/example/weatherapp/data/local/entity/CurrentWeatherEntity;", "getForecasts", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/weatherapp/data/local/entity/ForecastEntity;", "getWeatherTimestamp", "insertCurrentWeather", "weather", "(Lcom/example/weatherapp/data/local/entity/CurrentWeatherEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertForecast", "forecast", "(Lcom/example/weatherapp/data/local/entity/ForecastEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertForecasts", "forecasts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCacheValid", "", "cacheDuration", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWeatherData", "currentWeather", "(Lcom/example/weatherapp/data/local/entity/CurrentWeatherEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface WeatherDao {
    
    @androidx.room.Query(value = "SELECT * FROM current_weather WHERE cityId = :cityId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.local.entity.CurrentWeatherEntity> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertCurrentWeather(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.local.entity.CurrentWeatherEntity weather, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM current_weather WHERE cityId = :cityId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCurrentWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM current_weather WHERE timestamp < :expiredTime")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteWeatherOlderThan(long expiredTime, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM forecast WHERE cityId = :cityId ORDER BY date ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.weatherapp.data.local.entity.ForecastEntity>> getForecasts(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertForecast(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.local.entity.ForecastEntity forecast, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertForecasts(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.data.local.entity.ForecastEntity> forecasts, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM forecast WHERE cityId = :cityId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteForecasts(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM forecast WHERE timestamp < :expiredTime")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteForecastsOlderThan(long expiredTime, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateWeatherData(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.local.entity.CurrentWeatherEntity currentWeather, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.data.local.entity.ForecastEntity> forecasts, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT timestamp FROM current_weather WHERE cityId = :cityId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getWeatherTimestamp(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object isCacheValid(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, long cacheDuration, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object updateWeatherData(@org.jetbrains.annotations.NotNull()
        com.example.weatherapp.data.local.dao.WeatherDao $this, @org.jetbrains.annotations.NotNull()
        com.example.weatherapp.data.local.entity.CurrentWeatherEntity currentWeather, @org.jetbrains.annotations.NotNull()
        java.util.List<com.example.weatherapp.data.local.entity.ForecastEntity> forecasts, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object isCacheValid(@org.jetbrains.annotations.NotNull()
        com.example.weatherapp.data.local.dao.WeatherDao $this, @org.jetbrains.annotations.NotNull()
        java.lang.String cityId, long cacheDuration, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
            return null;
        }
    }
}