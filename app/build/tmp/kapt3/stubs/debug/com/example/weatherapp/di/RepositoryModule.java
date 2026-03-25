package com.example.weatherapp.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH\'\u00a8\u0006\t"}, d2 = {"Lcom/example/weatherapp/di/RepositoryModule;", "", "bindCityRepository", "Lcom/example/weatherapp/domain/repository/CityRepository;", "impl", "Lcom/example/weatherapp/data/repository/impl/CityRepositoryImpl;", "bindWeatherRepository", "Lcom/example/weatherapp/domain/repository/WeatherRepository;", "Lcom/example/weatherapp/data/repository/impl/WeatherRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract interface RepositoryModule {
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.weatherapp.domain.repository.WeatherRepository bindWeatherRepository(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.repository.impl.WeatherRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.weatherapp.domain.repository.CityRepository bindCityRepository(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.repository.impl.CityRepositoryImpl impl);
}