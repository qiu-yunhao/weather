package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens
import com.example.weatherapp.R
import com.example.weatherapp.presentation.theme.WeatherAppTheme

@Composable
fun ErrorScreen(
    message: String,
    retryAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val materialTokens = LocalThemeMaterialTokens.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = materialTokens.stateContainerColor,
            tonalElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.WarningAmber,
                    contentDescription = stringResource(R.string.error),
                    modifier = Modifier.height(64.dp),
                    tint = materialTokens.stateAccentColor
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = message.ifBlank { stringResource(R.string.error_generic) },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                if (retryAction != null) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = retryAction) {
                        Text(text = stringResource(R.string.retry))
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun ErrorScreenPreview() {
    WeatherAppTheme {
        ErrorScreen(
            message = "Network request failed. Please try again.",
            retryAction = {}
        )
    }
}
