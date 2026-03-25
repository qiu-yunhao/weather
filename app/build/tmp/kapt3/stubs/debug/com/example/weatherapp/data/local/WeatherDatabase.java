package com.example.weatherapp.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2 = {"Lcom/example/weatherapp/data/local/WeatherDatabase;", "Landroidx/room/RoomDatabase;", "()V", "cityDao", "Lcom/example/weatherapp/data/local/dao/CityDao;", "weatherDao", "Lcom/example/weatherapp/data/local/dao/WeatherDao;", "app_debug"})
@androidx.room.Database(entities = {com.example.weatherapp.data.local.entity.CityEntity.class, com.example.weatherapp.data.local.entity.CurrentWeatherEntity.class, com.example.weatherapp.data.local.entity.ForecastEntity.class}, version = 1, exportSchema = false)
@androidx.room.TypeConverters(value = {com.example.weatherapp.data.local.Converters.class})
public abstract class WeatherDatabase extends androidx.room.RoomDatabase {
    
    public WeatherDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.weatherapp.data.local.dao.CityDao cityDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.weatherapp.data.local.dao.WeatherDao weatherDao();
}