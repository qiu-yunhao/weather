package com.example.weatherapp.data.location;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/example/weatherapp/data/location/GeoService;", "", "weatherApi", "Lcom/example/weatherapp/data/remote/api/WeatherApi;", "(Lcom/example/weatherapp/data/remote/api/WeatherApi;)V", "reverseGeocode", "Lcom/example/weatherapp/data/Result;", "Lcom/example/weatherapp/domain/model/City;", "latitude", "", "longitude", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GeoService {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.data.remote.api.WeatherApi weatherApi = null;
    
    @javax.inject.Inject()
    public GeoService(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.remote.api.WeatherApi weatherApi) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object reverseGeocode(double latitude, double longitude, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.weatherapp.data.Result<com.example.weatherapp.domain.model.City>> $completion) {
        return null;
    }
}