package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.unit.dp
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens
import com.example.weatherapp.presentation.theme.WeatherAppTheme

@Composable
fun LoadingIndicator(
    modifier: Modifier = Modifier
) {
    val materialTokens = LocalThemeMaterialTokens.current
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = CircleShape,
            color = materialTokens.stateContainerColor,
            tonalElevation = 0.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    modifier = Modifier,
                    color = materialTokens.stateAccentColor,
                    trackColor = materialTokens.loadingTrackColor
                )
            }
        }
    }
}

// @Preview
@Composable
fun LoadingIndicatorPreview() {
    WeatherAppTheme {
        LoadingIndicator()
    }
}
