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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.R
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.SeasonalBackground
import com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel

@Composable
fun CitySearchScreen(
    viewModel: CitySearchViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {},
    onCityAdded: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val okLabel = stringResource(R.string.ok)
    val retryLabel = stringResource(R.string.retry)

    LaunchedEffect(state.successMessage, state.errorMessage) {
        state.successMessage?.let { message ->
            val result = snackbarHostState.showSnackbar(
                message = message,
                actionLabel = okLabel,
                duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed || result == SnackbarResult.Dismissed) {
                viewModel.clearMessages()
                onCityAdded()
            }
        }

        state.errorMessage?.let { message ->
            val result = snackbarHostState.showSnackbar(
                message = message,
                actionLabel = retryLabel,
                duration = SnackbarDuration.Long
            )
            if (result == SnackbarResult.ActionPerformed) {
                viewModel.retry()
            } else {
                viewModel.clearMessages()
            }
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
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
                        text = stringResource(R.string.search_city_title),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        CitySearchPageContent(
            modifier = Modifier.padding(paddingValues),
            query = state.searchQuery,
            isSearching = state.isSearching,
            uiState = uiState,
            addedCities = state.addedCities,
            onQueryChange = viewModel::onSearchQueryChanged,
            onAddCity = viewModel::addCity,
            onRetry = viewModel::retry
        )
    }
}

@Composable
private fun CitySearchPageContent(
    query: String,
    isSearching: Boolean,
    uiState: UiState<List<City>>,
    addedCities: Set<String>,
    onQueryChange: (String) -> Unit,
    onAddCity: (City) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    SeasonalBackground(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text(stringResource(R.string.search_city_placeholder)) },
                leadingIcon = {
                    Icon(Icons.Filled.Search, contentDescription = stringResource(R.string.search))
                },
                trailingIcon = {
                    if (isSearching) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    }
                },
                singleLine = true
            )

            when (val currentState = uiState) {
                is UiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is UiState.Success -> {
                    if (currentState.data.isEmpty() && query.isNotBlank()) {
                        EmptySearchResults(query, Modifier.fillMaxSize())
                    } else {
                        SearchResultsList(
                            cities = currentState.data,
                            addedCities = addedCities,
                            onAddCity = onAddCity,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                is UiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = currentState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(16.dp)
                            )
                            TextButton(onClick = currentState.retryAction ?: onRetry) {
                                Text(stringResource(R.string.retry))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SearchResultsList(
    cities: List<City>,
    addedCities: Set<String>,
    onAddCity: (City) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(cities, key = { it.id }) { city ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                ListItem(
                    headlineContent = { Text(city.name) },
                    supportingContent = {
                        Text("${city.country} | ${city.adminArea.orEmpty()}")
                    },
                    trailingContent = {
                        if (addedCities.contains(city.id)) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = stringResource(R.string.added),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        } else {
                            TextButton(onClick = { onAddCity(city) }) {
                                Text(stringResource(R.string.add))
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun EmptySearchResults(
    query: String,
    modifier: Modifier = Modifier
) {
    val materialTokens = LocalThemeMaterialTokens.current
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp),
                color = materialTokens.stateContainerColor,
                tonalElevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = stringResource(R.string.search_no_results_title),
                        modifier = Modifier.size(64.dp),
                        tint = materialTokens.stateAccentColor.copy(alpha = 0.86f)
                    )
                    Text(
                        text = stringResource(R.string.search_no_results_title),
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(top = 16.dp),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.search_no_results_description, query),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 8.dp),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun EmptySearchResultsPreview() {
    WeatherAppTheme {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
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
                        IconButton(onClick = {}, modifier = Modifier.align(Alignment.CenterStart)) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                        }
                        Text(
                            text = stringResource(R.string.search_city_title),
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }
        ) { paddingValues ->
            CitySearchPageContent(
                modifier = Modifier.padding(paddingValues),
                query = "Bei",
                isSearching = false,
                uiState = UiState.Success(
                    listOf(
                        City("101", "Beijing", "China", "Beijing", 39.9, 116.4),
                        City("102", "Beihai", "China", "Guangxi", 21.4, 109.1)
                    )
                ),
                addedCities = setOf("101"),
                onQueryChange = {},
                onAddCity = {},
                onRetry = {}
            )
        }
    }
}
