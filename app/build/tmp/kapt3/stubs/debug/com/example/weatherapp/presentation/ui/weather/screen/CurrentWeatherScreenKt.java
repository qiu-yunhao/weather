package com.example.weatherapp.presentation.ui.weather.screen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\b\u0010\u0006\u001a\u00020\u0001H\u0007\u001a2\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\b\u0010\u000f\u001a\u00020\u0001H\u0007\u00a8\u0006\u0010"}, d2 = {"CurrentWeatherScreen", "", "viewModel", "Lcom/example/weatherapp/presentation/ui/weather/viewmodel/CurrentWeatherViewModel;", "onNavigateToCitySearch", "Lkotlin/Function0;", "CurrentWeatherScreenPreview", "WeatherContent", "cityName", "", "weather", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "modifier", "Landroidx/compose/ui/Modifier;", "onRefresh", "WeatherContentPreview", "app_debug"})
public final class CurrentWeatherScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void CurrentWeatherScreen(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToCitySearch) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WeatherContent(@org.jetbrains.annotations.NotNull()
    java.lang.String cityName, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.model.Weather.CurrentWeather weather, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRefresh) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CurrentWeatherScreenPreview() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WeatherContentPreview() {
    }
}