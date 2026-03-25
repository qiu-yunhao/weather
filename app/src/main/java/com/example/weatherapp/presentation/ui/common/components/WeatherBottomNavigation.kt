package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.weatherapp.presentation.navigation.BottomNavItem
import com.example.weatherapp.presentation.theme.LocalNavBarColors

@Composable
fun WeatherBottomNavigation(
    items: List<BottomNavItem>,
    currentDestination: NavDestination?,
    onItemClick: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val navBarColors = LocalNavBarColors.current
    
    NavigationBar(
        modifier = modifier.height(64.dp),
        containerColor = navBarColors.containerColor,
        contentColor = navBarColors.contentColor
    ) {
        items.filterNotNull().forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.destination.route } == true
            
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (selected && item.selectedIcon != null) item.selectedIcon else item.icon,
                        contentDescription = item.label
                    )
                },
                label = { Text(item.label) },
                selected = selected,
                onClick = { onItemClick(item) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = navBarColors.selectedIconColor,
                    selectedTextColor = navBarColors.selectedTextColor,
                    unselectedIconColor = navBarColors.unselectedIconColor,
                    unselectedTextColor = navBarColors.unselectedTextColor,
                    indicatorColor = navBarColors.indicatorColor
                ),
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}