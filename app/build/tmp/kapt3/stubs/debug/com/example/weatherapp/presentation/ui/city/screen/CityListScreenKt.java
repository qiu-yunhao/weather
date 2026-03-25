package com.example.weatherapp.presentation.ui.city.screen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aH\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a2\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007\u001a\b\u0010\u0010\u001a\u00020\u0001H\u0007\u001a \u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a\b\u0010\u0013\u001a\u00020\u0001H\u0007\u00a8\u0006\u0014"}, d2 = {"CityListContent", "", "cities", "", "Lcom/example/weatherapp/domain/model/City;", "onCityClick", "Lkotlin/Function1;", "onDeleteClick", "modifier", "Landroidx/compose/ui/Modifier;", "CityListScreen", "viewModel", "Lcom/example/weatherapp/presentation/ui/city/viewmodel/CityListViewModel;", "onNavigateToCitySearch", "Lkotlin/Function0;", "onNavigateBack", "CityListScreenPreview", "EmptyCityList", "onAddCityClick", "EmptyCityListPreview", "app_debug"})
public final class CityListScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void CityListScreen(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToCitySearch, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CityListContent(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.City> cities, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.weatherapp.domain.model.City, kotlin.Unit> onCityClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.weatherapp.domain.model.City, kotlin.Unit> onDeleteClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyCityList(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAddCityClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CityListScreenPreview() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyCityListPreview() {
    }
}