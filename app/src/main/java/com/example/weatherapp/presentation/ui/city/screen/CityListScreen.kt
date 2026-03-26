package com.example.weatherapp.presentation.ui.city.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.R
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel
import com.example.weatherapp.presentation.ui.common.components.CityCard
import com.example.weatherapp.presentation.ui.common.components.ErrorScreen
import com.example.weatherapp.presentation.ui.common.components.LoadingIndicator
import com.example.weatherapp.presentation.ui.common.components.SeasonalBackground
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens

@Composable
fun CityListScreen(
    viewModel: CityListViewModel = hiltViewModel(),
    onNavigateToCitySearch: () -> Unit = {},
    onNavigateBack: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }
    var cityToDelete by remember { mutableStateOf<City?>(null) }

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CompactPageHeader(
                title = stringResource(R.string.cities_title),
                onNavigateBack = onNavigateBack,
                onActionClick = onNavigateToCitySearch,
                actionIcon = Icons.Filled.Add,
                actionDescription = stringResource(R.string.add_city)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToCitySearch,
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.add_city))
            }
        }
    ) { paddingValues ->
        CityListPageContent(
            modifier = Modifier.padding(paddingValues),
            uiState = uiState,
            showDeleteDialog = showDeleteDialog,
            cityToDelete = cityToDelete,
            onDismissDelete = {
                showDeleteDialog = false
                cityToDelete = null
            },
            onConfirmDelete = {
                cityToDelete?.let { viewModel.deleteCity(it.id) }
                showDeleteDialog = false
                cityToDelete = null
            },
            onSelectCity = { viewModel.setCurrentCity(it) },
            onRequestDelete = {
                cityToDelete = it
                showDeleteDialog = true
            }
        )
    }
}

@Composable
private fun CityListPageContent(
    uiState: UiState<List<City>>,
    showDeleteDialog: Boolean,
    cityToDelete: City?,
    onDismissDelete: () -> Unit,
    onConfirmDelete: () -> Unit,
    onSelectCity: (String) -> Unit,
    onRequestDelete: (City) -> Unit,
    modifier: Modifier = Modifier
) {
    SeasonalBackground(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            when (val currentState = uiState) {
                is UiState.Loading -> LoadingIndicator()
                is UiState.Success -> {
                    if (currentState.data.isEmpty()) {
                        EmptyCityList(Modifier.fillMaxSize())
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(currentState.data, key = { it.id }) { city ->
                                CityCard(
                                    cityName = city.headlineName,
                                    temperature = null,
                                    weatherCondition = null,
                                    iconCode = null,
                                    isCurrentLocation = city.isCurrent,
                                    onDeleteClick = { onRequestDelete(city) },
                                    onClick = { onSelectCity(city.id) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }

                is UiState.Error -> {
                    ErrorScreen(
                        message = currentState.message,
                        retryAction = currentState.retryAction,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            if (showDeleteDialog && cityToDelete != null) {
                AlertDialog(
                    onDismissRequest = onDismissDelete,
                    title = { Text(stringResource(R.string.delete_city_title)) },
                    text = { Text(stringResource(R.string.delete_city_message, cityToDelete.headlineName)) },
                    confirmButton = {
                        TextButton(onClick = onConfirmDelete) {
                            Text(stringResource(R.string.delete))
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = onDismissDelete) {
                            Text(stringResource(R.string.cancel))
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun CompactPageHeader(
    title: String,
    onNavigateBack: () -> Unit,
    onActionClick: () -> Unit,
    actionIcon: androidx.compose.ui.graphics.vector.ImageVector,
    actionDescription: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.52f),
        tonalElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 2.dp)
        ) {
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.align(Alignment.Center)
            )
            IconButton(
                onClick = onActionClick,
                modifier = Modifier.align(Alignment.CenterEnd)
            ) {
                Icon(actionIcon, contentDescription = actionDescription)
            }
        }
    }
}

@Composable
fun EmptyCityList(modifier: Modifier = Modifier) {
    val materialTokens = LocalThemeMaterialTokens.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = materialTokens.stateContainerColor,
            tonalElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = stringResource(R.string.no_city),
                    modifier = Modifier.size(64.dp),
                    tint = materialTokens.stateAccentColor.copy(alpha = 0.86f)
                )
                Text(
                    text = stringResource(R.string.empty_cities_title),
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(top = 16.dp),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.empty_cities_description),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f)
                )
            }
        }
    }
}

@Preview
@Composable
private fun EmptyCityListPreview() {
    WeatherAppTheme {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                CompactPageHeader(
                    title = stringResource(R.string.cities_title),
                    onNavigateBack = {},
                    onActionClick = {},
                    actionIcon = Icons.Filled.Add,
                    actionDescription = stringResource(R.string.add_city)
                )
            }
        ) { paddingValues ->
            CityListPageContent(
                modifier = Modifier.padding(paddingValues),
                uiState = UiState.Success(
                    listOf(
                        City("101", "Shanghai", "China", "Shanghai", 31.2, 121.4, true),
                        City("102", "Tokyo", "Japan", "Tokyo", 35.6, 139.7, false)
                    )
                ),
                showDeleteDialog = false,
                cityToDelete = null,
                onDismissDelete = {},
                onConfirmDelete = {},
                onSelectCity = {},
                onRequestDelete = {}
            )
        }
    }
}
