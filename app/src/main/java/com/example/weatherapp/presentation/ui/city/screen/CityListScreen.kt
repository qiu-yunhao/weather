package com.example.weatherapp.presentation.ui.city.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.CityCard
import com.example.weatherapp.presentation.ui.common.components.CityCardPlaceholder
import com.example.weatherapp.presentation.ui.common.components.ErrorScreen
import com.example.weatherapp.presentation.ui.common.components.LoadingIndicator
import com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityListScreen(
    viewModel: CityListViewModel = hiltViewModel(),
    onNavigateToCitySearch: () -> Unit = {},
    onNavigateBack: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val state by viewModel.state.collectAsState()
    
    var showDeleteDialog by remember { mutableStateOf(false) }
    var cityToDelete by remember { mutableStateOf<com.example.weatherapp.domain.model.City?>(null) }
    
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("城市管理") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "返回"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToCitySearch) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "添加城市"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToCitySearch,
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "添加城市"
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (uiState) {
                is UiState.Loading -> {
                    LoadingIndicator()
                }
                
                is UiState.Success -> {
                    val cities = (uiState as UiState.Success).data
                    if (cities.isEmpty()) {
                        EmptyCityList(
                            onAddCityClick = onNavigateToCitySearch,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        CityListContent(
                            cities = cities,
                            onCityClick = { city ->
                                viewModel.selectCity(city)
                                // 这里可以导航到该城市的天气详情
                                // 暂时只设置当前城市
                                viewModel.setCurrentCity(city.id)
                            },
                            onDeleteClick = { city ->
                                cityToDelete = city
                                showDeleteDialog = true
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
                
                is UiState.Error -> {
                    val errorState = uiState as UiState.Error
                    ErrorScreen(
                        message = errorState.message,
                        retryAction = errorState.retryAction,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
            
            // 删除确认对话框
            if (showDeleteDialog && cityToDelete != null) {
                AlertDialog(
                    onDismissRequest = {
                        showDeleteDialog = false
                        cityToDelete = null
                    },
                    title = { Text("删除城市") },
                    text = { Text("确定要删除城市 ${cityToDelete?.name} 吗？") },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                cityToDelete?.let { city ->
                                    viewModel.deleteCity(city.id)
                                }
                                showDeleteDialog = false
                                cityToDelete = null
                            }
                        ) {
                            Text("删除")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteDialog = false
                                cityToDelete = null
                            }
                        ) {
                            Text("取消")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun CityListContent(
    cities: List<com.example.weatherapp.domain.model.City>,
    onCityClick: (com.example.weatherapp.domain.model.City) -> Unit,
    onDeleteClick: (com.example.weatherapp.domain.model.City) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(cities, key = { it.id }) { city ->
            CityCard(
                cityName = city.name,
                temperature = null, // 暂时不显示温度，需要获取天气数据
                weatherCondition = null,
                iconCode = null,
                isCurrentLocation = city.isCurrent,
                onDeleteClick = { onDeleteClick(city) },
                onClick = { onCityClick(city) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun EmptyCityList(
    onAddCityClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Filled.LocationOn,
            contentDescription = "无城市",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        )
        
        Text(
            text = "暂无城市",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(top = 16.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
        )
        
        Text(
            text = "点击下方按钮添加您的第一个城市",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 8.dp),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        )
    }
}

// @Preview
@Composable
fun CityListScreenPreview() {
    WeatherAppTheme {
        CityListScreen()
    }
}

// @Preview
@Composable
fun EmptyCityListPreview() {
    WeatherAppTheme {
        EmptyCityList(onAddCityClick = {})
    }
}