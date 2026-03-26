package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import com.example.weatherapp.presentation.navigation.BottomNavItem
import com.example.weatherapp.presentation.theme.LocalNavBarColors
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens

@Composable
fun WeatherBottomNavigation(
    items: List<BottomNavItem>,
    currentDestination: NavDestination?,
    onItemClick: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val navBarColors = LocalNavBarColors.current
    val materialTokens = LocalThemeMaterialTokens.current
    val safeItems = items.filterNotNull()

    Surface(
        modifier = modifier
            .height(100.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(
                width = 1.dp,
                color = materialTokens.navOutlineColor,
                shape = RoundedCornerShape(28.dp)
            ),
        shape = RoundedCornerShape(28.dp),
        color = navBarColors.containerColor,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            safeItems.forEach { item ->
                val selected = currentDestination?.hierarchy?.any { it.route == item.destination.route } == true
                val label = stringResource(item.labelRes)

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(22.dp))
                            .clickable { onItemClick(item) }
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = navBarColors.indicatorColor
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = item.selectedIcon ?: item.icon,
                                            contentDescription = label,
                                            tint = navBarColors.selectedIconColor
                                        )
                                    }
                                }
                            } else {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = label,
                                    tint = navBarColors.unselectedIconColor
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = label,
                            textAlign = TextAlign.Center,
                            color = if (selected) navBarColors.selectedTextColor else navBarColors.unselectedTextColor,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}
