package com.example.weatherapp.presentation.navigation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001d"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/WeatherAppState;", "", "navController", "Landroidx/navigation/NavHostController;", "(Landroidx/navigation/NavHostController;)V", "_currentDestination", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/weatherapp/presentation/navigation/Destination;", "<set-?>", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "currentBottomNavItem", "getCurrentBottomNavItem", "()Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "setCurrentBottomNavItem", "(Lcom/example/weatherapp/presentation/navigation/BottomNavItem;)V", "currentBottomNavItem$delegate", "Landroidx/compose/runtime/MutableState;", "currentDestination", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentDestination", "()Lkotlinx/coroutines/flow/StateFlow;", "getNavController", "()Landroidx/navigation/NavHostController;", "navigateBack", "", "navigateTo", "destination", "onBottomNavItemSelected", "item", "app_debug"})
@androidx.compose.runtime.Stable()
public final class WeatherAppState {
    @org.jetbrains.annotations.NotNull()
    private final androidx.navigation.NavHostController navController = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState currentBottomNavItem$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.weatherapp.presentation.navigation.Destination> _currentDestination = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.navigation.Destination> currentDestination = null;
    
    public WeatherAppState(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavHostController navController) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.navigation.NavHostController getNavController() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.navigation.BottomNavItem getCurrentBottomNavItem() {
        return null;
    }
    
    private final void setCurrentBottomNavItem(com.example.weatherapp.presentation.navigation.BottomNavItem p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.weatherapp.presentation.navigation.Destination> getCurrentDestination() {
        return null;
    }
    
    public final void navigateTo(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.navigation.Destination destination) {
    }
    
    public final void onBottomNavItemSelected(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.navigation.BottomNavItem item) {
    }
    
    public final void navigateBack() {
    }
}