package com.example.weatherapp.presentation.ui.settings.screen

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.R
import com.example.weatherapp.presentation.localization.AppLanguage
import com.example.weatherapp.presentation.theme.ThemeStyle
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.SeasonalBackground
import com.example.weatherapp.presentation.ui.settings.viewmodel.SettingsUiState
import com.example.weatherapp.presentation.ui.settings.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { SettingsHeader(onNavigateBack = onNavigateBack) },
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->
        SettingsContent(
            modifier = Modifier.padding(paddingValues),
            uiState = uiState,
            onDarkModeChange = viewModel::setDarkModeEnabled,
            onThemeStyleSelected = viewModel::setThemeStyle,
            onDynamicThemeDecorationsChange = viewModel::setDynamicThemeDecorationsEnabled,
            onTemperatureUnitChange = viewModel::setTemperatureUnit,
            onNotificationsChange = viewModel::setNotificationsEnabled,
            onAutoRefreshChange = viewModel::setAutoRefreshEnabled,
            onLanguageSelected = { language ->
                viewModel.setLanguage(language)
                AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(language.languageTag)
                )
            }
        )
    }
}

@Composable
private fun SettingsHeader(onNavigateBack: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.48f),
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
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.back)
                )
            }
            Text(
                text = stringResource(R.string.settings_title),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@Composable
private fun SettingsContent(
    uiState: SettingsUiState,
    onDarkModeChange: (Boolean) -> Unit,
    onThemeStyleSelected: (ThemeStyle) -> Unit,
    onDynamicThemeDecorationsChange: (Boolean) -> Unit,
    onTemperatureUnitChange: (Boolean) -> Unit,
    onNotificationsChange: (Boolean) -> Unit,
    onAutoRefreshChange: (Boolean) -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    SeasonalBackground(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.62f),
                tonalElevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = stringResource(R.string.settings_hero_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.settings_hero_description),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        AmbientBadge(
                            label = if (uiState.celsiusEnabled) {
                                stringResource(R.string.language_badge_celsius)
                            } else {
                                stringResource(R.string.language_badge_fahrenheit)
                            }
                        )
                        AmbientBadge(
                            label = if (uiState.language == AppLanguage.Chinese) {
                                stringResource(R.string.language_option_zh)
                            } else {
                                stringResource(R.string.language_option_en)
                            }
                        )
                    }
                }
            }

            LanguageSettingCard(
                selectedLanguage = uiState.language,
                onLanguageSelected = onLanguageSelected
            )

            ThemeSettingCard(
                selectedThemeStyle = uiState.themeStyle,
                onThemeStyleSelected = onThemeStyleSelected
            )

            RelaxedSettingCard(
                title = stringResource(R.string.settings_dynamic_theme_title),
                description = stringResource(R.string.settings_dynamic_theme_description),
                icon = Icons.Filled.WbSunny,
                accent = MaterialTheme.colorScheme.tertiary,
                checked = uiState.dynamicThemeDecorationsEnabled,
                onCheckedChange = onDynamicThemeDecorationsChange
            )

            RelaxedSettingCard(
                title = stringResource(R.string.settings_dark_mode_title),
                description = stringResource(R.string.settings_dark_mode_description),
                icon = Icons.Filled.DarkMode,
                accent = MaterialTheme.colorScheme.primary,
                checked = uiState.darkModeEnabled,
                onCheckedChange = onDarkModeChange
            )
            RelaxedSettingCard(
                title = stringResource(R.string.settings_temperature_unit_title),
                description = if (uiState.celsiusEnabled) {
                    stringResource(R.string.settings_temperature_unit_celsius)
                } else {
                    stringResource(R.string.settings_temperature_unit_fahrenheit)
                },
                icon = Icons.Filled.Thermostat,
                accent = MaterialTheme.colorScheme.tertiary,
                checked = uiState.celsiusEnabled,
                onCheckedChange = onTemperatureUnitChange
            )
            RelaxedSettingCard(
                title = stringResource(R.string.settings_notifications_title),
                description = stringResource(R.string.settings_notifications_description),
                icon = Icons.Filled.Notifications,
                accent = MaterialTheme.colorScheme.secondary,
                checked = uiState.notificationsEnabled,
                onCheckedChange = onNotificationsChange
            )
            RelaxedSettingCard(
                title = stringResource(R.string.settings_auto_refresh_title),
                description = stringResource(R.string.settings_auto_refresh_description),
                icon = Icons.Filled.Refresh,
                accent = MaterialTheme.colorScheme.primary,
                checked = uiState.autoRefreshEnabled,
                onCheckedChange = onAutoRefreshChange
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.58f),
                tonalElevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.about_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.about_version),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.about_data_source),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(R.string.about_storage),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThemeSettingCard(
    selectedThemeStyle: ThemeStyle,
    onThemeStyleSelected: (ThemeStyle) -> Unit
) {
    val themeOptions = listOf(
        ThemeStyle.Default to stringResource(R.string.settings_theme_style_default),
        ThemeStyle.SeasonalAuto to stringResource(R.string.settings_theme_style_auto),
        ThemeStyle.Spring to stringResource(R.string.settings_theme_style_spring),
        ThemeStyle.Summer to stringResource(R.string.settings_theme_style_summer),
        ThemeStyle.Autumn to stringResource(R.string.settings_theme_style_autumn),
        ThemeStyle.Winter to stringResource(R.string.settings_theme_style_winter)
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.60f),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.WbSunny,
                        contentDescription = stringResource(R.string.settings_theme_title),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.settings_theme_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.settings_theme_description),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            ThemePreviewPanel(
                selectedThemeStyle = selectedThemeStyle
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                themeOptions.forEach { (style, label) ->
                    ThemeOptionChip(
                        label = label,
                        selected = selectedThemeStyle == style,
                        onClick = { onThemeStyleSelected(style) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ThemePreviewPanel(
    selectedThemeStyle: ThemeStyle
) {
    val previewBrush = when (selectedThemeStyle) {
        ThemeStyle.Spring -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.surface,
                MaterialTheme.colorScheme.tertiaryContainer
            )
        )

        ThemeStyle.Summer -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.secondaryContainer,
                MaterialTheme.colorScheme.surface
            )
        )

        ThemeStyle.Autumn -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.tertiaryContainer,
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.surface
            )
        )

        ThemeStyle.Winter -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.surface,
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.secondaryContainer
            )
        )

        ThemeStyle.SeasonalAuto -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.secondaryContainer,
                MaterialTheme.colorScheme.tertiaryContainer
            )
        )

        ThemeStyle.Default -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.surface,
                MaterialTheme.colorScheme.secondaryContainer
            )
        )
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.52f),
        tonalElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(118.dp)
                .background(previewBrush)
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Text(
                    text = themeStyleLabel(selectedThemeStyle),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (selectedThemeStyle == ThemeStyle.SeasonalAuto) {
                        stringResource(R.string.settings_theme_style_auto)
                    } else {
                        stringResource(R.string.settings_theme_title)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.align(Alignment.BottomEnd),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PreviewDot(MaterialTheme.colorScheme.primary)
                PreviewDot(MaterialTheme.colorScheme.secondary)
                PreviewDot(MaterialTheme.colorScheme.tertiary)
            }
        }
    }
}

@Composable
private fun PreviewDot(color: Color) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.82f))
            .padding(10.dp)
    )
}

@Composable
private fun themeStyleLabel(themeStyle: ThemeStyle): String {
    return when (themeStyle) {
        ThemeStyle.Default -> stringResource(R.string.settings_theme_style_default)
        ThemeStyle.SeasonalAuto -> stringResource(R.string.settings_theme_style_auto)
        ThemeStyle.Spring -> stringResource(R.string.settings_theme_style_spring)
        ThemeStyle.Summer -> stringResource(R.string.settings_theme_style_summer)
        ThemeStyle.Autumn -> stringResource(R.string.settings_theme_style_autumn)
        ThemeStyle.Winter -> stringResource(R.string.settings_theme_style_winter)
    }
}

@Composable
private fun LanguageSettingCard(
    selectedLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.60f),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Language,
                        contentDescription = stringResource(R.string.settings_language_title),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.settings_language_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.settings_language_description),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LanguageOptionChip(
                    label = stringResource(R.string.language_option_zh),
                    selected = selectedLanguage == AppLanguage.Chinese,
                    onClick = { onLanguageSelected(AppLanguage.Chinese) }
                )
                LanguageOptionChip(
                    label = stringResource(R.string.language_option_en),
                    selected = selectedLanguage == AppLanguage.English,
                    onClick = { onLanguageSelected(AppLanguage.English) }
                )
            }
        }
    }
}

@Composable
private fun ThemeOptionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = if (selected) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
        } else {
            MaterialTheme.colorScheme.surface.copy(alpha = 0.54f)
        },
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun LanguageOptionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = if (selected) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
        } else {
            MaterialTheme.colorScheme.surface.copy(alpha = 0.54f)
        },
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun RelaxedSettingCard(
    title: String,
    description: String,
    icon: ImageVector,
    accent: Color,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.60f),
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.12f))
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = title, tint = accent)
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                modifier = Modifier.width(52.dp)
            )
        }
    }
}

@Composable
private fun AmbientBadge(label: String) {
    Text(
        text = label,
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.54f))
            .padding(horizontal = 12.dp, vertical = 7.dp),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@Preview
@Composable
private fun SettingsScreenPreview() {
    WeatherAppTheme {
        Scaffold(
            topBar = { SettingsHeader(onNavigateBack = {}) },
            containerColor = Color.Transparent
        ) { paddingValues ->
            SettingsContent(
                modifier = Modifier.padding(paddingValues),
                uiState = SettingsUiState(),
                onDarkModeChange = {},
                onThemeStyleSelected = {},
                onDynamicThemeDecorationsChange = {},
                onTemperatureUnitChange = {},
                onNotificationsChange = {},
                onAutoRefreshChange = {},
                onLanguageSelected = {}
            )
        }
    }
}
