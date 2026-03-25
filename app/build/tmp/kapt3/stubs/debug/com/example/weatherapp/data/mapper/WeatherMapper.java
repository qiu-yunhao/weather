package com.example.weatherapp.data.mapper;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u001eJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020!\u00a8\u0006\""}, d2 = {"Lcom/example/weatherapp/data/mapper/WeatherMapper;", "", "()V", "formatDate", "", "timestamp", "", "parseDate", "dateString", "(Ljava/lang/String;)Ljava/lang/Long;", "toAirQuality", "Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "cityId", "response", "Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse;", "toCity", "Lcom/example/weatherapp/domain/model/City;", "location", "Lcom/example/weatherapp/data/remote/api/response/SearchCityResponse$CityLocation;", "toCurrentWeather", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "entity", "Lcom/example/weatherapp/data/local/entity/CurrentWeatherEntity;", "toCurrentWeatherEntity", "Lcom/example/weatherapp/data/remote/api/response/CurrentWeatherResponse;", "toDailyForecast", "Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "Lcom/example/weatherapp/data/local/entity/ForecastEntity;", "toForecastEntities", "", "Lcom/example/weatherapp/data/remote/api/response/ForecastResponse;", "toLifeIndices", "Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "Lcom/example/weatherapp/data/remote/api/response/IndicesResponse;", "app_debug"})
public final class WeatherMapper {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.weatherapp.data.mapper.WeatherMapper INSTANCE = null;
    
    private WeatherMapper() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.data.local.entity.CurrentWeatherEntity toCurrentWeatherEntity(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.response.CurrentWeatherResponse response) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.data.local.entity.ForecastEntity> toForecastEntities(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.response.ForecastResponse response) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.domain.model.Weather.CurrentWeather toCurrentWeather(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.local.entity.CurrentWeatherEntity entity) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.domain.model.Weather.DailyForecast toDailyForecast(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.local.entity.ForecastEntity entity) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.domain.model.City toCity(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation location) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.AirQuality toAirQuality(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.response.AirQualityResponse response) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex> toLifeIndices(@org.jetbrains.annotations.NotNull()
    java.lang.String cityId, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.response.IndicesResponse response) {
        return null;
    }
    
    private final java.lang.Long parseDate(java.lang.String dateString) {
        return null;
    }
    
    private final java.lang.String formatDate(long timestamp) {
        return null;
    }
}