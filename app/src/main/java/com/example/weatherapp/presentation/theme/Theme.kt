package com.example.weatherapp.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

data class NavBarColors(
    val containerColor: Color,
    val contentColor: Color,
    val selectedIconColor: Color,
    val selectedTextColor: Color,
    val unselectedIconColor: Color,
    val unselectedTextColor: Color,
    val indicatorColor: Color
)

data class ThemeMaterialTokens(
    val navOutlineColor: Color,
    val cardGradientStart: Color,
    val cardGradientMiddle: Color,
    val cardGradientEnd: Color,
    val cardBorderColor: Color,
    val chipColor: Color,
    val chipEmphasisColor: Color,
    val metricSurfaceColor: Color,
    val cityCardContainerColor: Color,
    val cityCardBorderColor: Color,
    val stateContainerColor: Color,
    val stateAccentColor: Color,
    val loadingTrackColor: Color
)

val LocalNavBarColors = androidx.compose.runtime.staticCompositionLocalOf<NavBarColors> {
    error("No NavBarColors provided")
}

val LocalResolvedThemeStyle = androidx.compose.runtime.staticCompositionLocalOf<ThemeStyle> {
    ThemeStyle.Default
}

val LocalDynamicThemeDecorationsEnabled = androidx.compose.runtime.staticCompositionLocalOf {
    true
}

val LocalThemeMaterialTokens = androidx.compose.runtime.staticCompositionLocalOf<ThemeMaterialTokens> {
    error("No ThemeMaterialTokens provided")
}

private val DefaultLightColors = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = LightOnSecondary,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = LightTertiary,
    onTertiary = LightOnTertiary,
    tertiaryContainer = LightTertiaryContainer,
    onTertiaryContainer = LightOnTertiaryContainer,
    error = LightError,
    errorContainer = LightErrorContainer,
    onError = LightOnError,
    onErrorContainer = LightOnErrorContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    inversePrimary = Color.White,
)

private val DefaultDarkColors = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    error = DarkError,
    errorContainer = DarkErrorContainer,
    onError = DarkOnError,
    onErrorContainer = DarkOnErrorContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.White,
    inverseOnSurface = Color.Black,
    inversePrimary = Color.Black,
)

private val SpringLightColors = lightColorScheme(
    primary = SpringLightPrimary,
    onPrimary = SpringLightOnPrimary,
    primaryContainer = SpringLightPrimaryContainer,
    onPrimaryContainer = SpringLightOnPrimaryContainer,
    secondary = SpringLightSecondary,
    onSecondary = SpringLightOnSecondary,
    secondaryContainer = SpringLightSecondaryContainer,
    onSecondaryContainer = SpringLightOnSecondaryContainer,
    tertiary = SpringLightTertiary,
    onTertiary = SpringLightOnTertiary,
    tertiaryContainer = SpringLightTertiaryContainer,
    onTertiaryContainer = SpringLightOnTertiaryContainer,
    error = LightError,
    errorContainer = LightErrorContainer,
    onError = LightOnError,
    onErrorContainer = LightOnErrorContainer,
    background = SpringLightBackground,
    onBackground = SpringLightOnBackground,
    surface = SpringLightSurface,
    onSurface = SpringLightOnSurface,
    surfaceVariant = SpringLightSurfaceVariant,
    onSurfaceVariant = SpringLightOnSurfaceVariant,
    outline = SpringLightOutline,
    outlineVariant = SpringLightOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    inversePrimary = Color.White,
)

private val SpringDarkColors = darkColorScheme(
    primary = SpringDarkPrimary,
    onPrimary = SpringDarkOnPrimary,
    primaryContainer = SpringDarkPrimaryContainer,
    onPrimaryContainer = SpringDarkOnPrimaryContainer,
    secondary = SpringDarkSecondary,
    onSecondary = SpringDarkOnSecondary,
    secondaryContainer = SpringDarkSecondaryContainer,
    onSecondaryContainer = SpringDarkOnSecondaryContainer,
    tertiary = SpringDarkTertiary,
    onTertiary = SpringDarkOnTertiary,
    tertiaryContainer = SpringDarkTertiaryContainer,
    onTertiaryContainer = SpringDarkOnTertiaryContainer,
    error = DarkError,
    errorContainer = DarkErrorContainer,
    onError = DarkOnError,
    onErrorContainer = DarkOnErrorContainer,
    background = SpringDarkBackground,
    onBackground = SpringDarkOnBackground,
    surface = SpringDarkSurface,
    onSurface = SpringDarkOnSurface,
    surfaceVariant = SpringDarkSurfaceVariant,
    onSurfaceVariant = SpringDarkOnSurfaceVariant,
    outline = SpringDarkOutline,
    outlineVariant = SpringDarkOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.White,
    inverseOnSurface = Color.Black,
    inversePrimary = Color.Black,
)

private val SummerLightColors = lightColorScheme(
    primary = SummerLightPrimary,
    onPrimary = SummerLightOnPrimary,
    primaryContainer = SummerLightPrimaryContainer,
    onPrimaryContainer = SummerLightOnPrimaryContainer,
    secondary = SummerLightSecondary,
    onSecondary = SummerLightOnSecondary,
    secondaryContainer = SummerLightSecondaryContainer,
    onSecondaryContainer = SummerLightOnSecondaryContainer,
    tertiary = SummerLightTertiary,
    onTertiary = SummerLightOnTertiary,
    tertiaryContainer = SummerLightTertiaryContainer,
    onTertiaryContainer = SummerLightOnTertiaryContainer,
    error = LightError,
    errorContainer = LightErrorContainer,
    onError = LightOnError,
    onErrorContainer = LightOnErrorContainer,
    background = SummerLightBackground,
    onBackground = SummerLightOnBackground,
    surface = SummerLightSurface,
    onSurface = SummerLightOnSurface,
    surfaceVariant = SummerLightSurfaceVariant,
    onSurfaceVariant = SummerLightOnSurfaceVariant,
    outline = SummerLightOutline,
    outlineVariant = SummerLightOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    inversePrimary = Color.White,
)

private val SummerDarkColors = darkColorScheme(
    primary = SummerDarkPrimary,
    onPrimary = SummerDarkOnPrimary,
    primaryContainer = SummerDarkPrimaryContainer,
    onPrimaryContainer = SummerDarkOnPrimaryContainer,
    secondary = SummerDarkSecondary,
    onSecondary = SummerDarkOnSecondary,
    secondaryContainer = SummerDarkSecondaryContainer,
    onSecondaryContainer = SummerDarkOnSecondaryContainer,
    tertiary = SummerDarkTertiary,
    onTertiary = SummerDarkOnTertiary,
    tertiaryContainer = SummerDarkTertiaryContainer,
    onTertiaryContainer = SummerDarkOnTertiaryContainer,
    error = DarkError,
    errorContainer = DarkErrorContainer,
    onError = DarkOnError,
    onErrorContainer = DarkOnErrorContainer,
    background = SummerDarkBackground,
    onBackground = SummerDarkOnBackground,
    surface = SummerDarkSurface,
    onSurface = SummerDarkOnSurface,
    surfaceVariant = SummerDarkSurfaceVariant,
    onSurfaceVariant = SummerDarkOnSurfaceVariant,
    outline = SummerDarkOutline,
    outlineVariant = SummerDarkOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.White,
    inverseOnSurface = Color.Black,
    inversePrimary = Color.Black,
)

private val AutumnLightColors = lightColorScheme(
    primary = AutumnLightPrimary,
    onPrimary = AutumnLightOnPrimary,
    primaryContainer = AutumnLightPrimaryContainer,
    onPrimaryContainer = AutumnLightOnPrimaryContainer,
    secondary = AutumnLightSecondary,
    onSecondary = AutumnLightOnSecondary,
    secondaryContainer = AutumnLightSecondaryContainer,
    onSecondaryContainer = AutumnLightOnSecondaryContainer,
    tertiary = AutumnLightTertiary,
    onTertiary = AutumnLightOnTertiary,
    tertiaryContainer = AutumnLightTertiaryContainer,
    onTertiaryContainer = AutumnLightOnTertiaryContainer,
    error = LightError,
    errorContainer = LightErrorContainer,
    onError = LightOnError,
    onErrorContainer = LightOnErrorContainer,
    background = AutumnLightBackground,
    onBackground = AutumnLightOnBackground,
    surface = AutumnLightSurface,
    onSurface = AutumnLightOnSurface,
    surfaceVariant = AutumnLightSurfaceVariant,
    onSurfaceVariant = AutumnLightOnSurfaceVariant,
    outline = AutumnLightOutline,
    outlineVariant = AutumnLightOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    inversePrimary = Color.White,
)

private val AutumnDarkColors = darkColorScheme(
    primary = AutumnDarkPrimary,
    onPrimary = AutumnDarkOnPrimary,
    primaryContainer = AutumnDarkPrimaryContainer,
    onPrimaryContainer = AutumnDarkOnPrimaryContainer,
    secondary = AutumnDarkSecondary,
    onSecondary = AutumnDarkOnSecondary,
    secondaryContainer = AutumnDarkSecondaryContainer,
    onSecondaryContainer = AutumnDarkOnSecondaryContainer,
    tertiary = AutumnDarkTertiary,
    onTertiary = AutumnDarkOnTertiary,
    tertiaryContainer = AutumnDarkTertiaryContainer,
    onTertiaryContainer = AutumnDarkOnTertiaryContainer,
    error = DarkError,
    errorContainer = DarkErrorContainer,
    onError = DarkOnError,
    onErrorContainer = DarkOnErrorContainer,
    background = AutumnDarkBackground,
    onBackground = AutumnDarkOnBackground,
    surface = AutumnDarkSurface,
    onSurface = AutumnDarkOnSurface,
    surfaceVariant = AutumnDarkSurfaceVariant,
    onSurfaceVariant = AutumnDarkOnSurfaceVariant,
    outline = AutumnDarkOutline,
    outlineVariant = AutumnDarkOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.White,
    inverseOnSurface = Color.Black,
    inversePrimary = Color.Black,
)

private val WinterLightColors = lightColorScheme(
    primary = WinterLightPrimary,
    onPrimary = WinterLightOnPrimary,
    primaryContainer = WinterLightPrimaryContainer,
    onPrimaryContainer = WinterLightOnPrimaryContainer,
    secondary = WinterLightSecondary,
    onSecondary = WinterLightOnSecondary,
    secondaryContainer = WinterLightSecondaryContainer,
    onSecondaryContainer = WinterLightOnSecondaryContainer,
    tertiary = WinterLightTertiary,
    onTertiary = WinterLightOnTertiary,
    tertiaryContainer = WinterLightTertiaryContainer,
    onTertiaryContainer = WinterLightOnTertiaryContainer,
    error = LightError,
    errorContainer = LightErrorContainer,
    onError = LightOnError,
    onErrorContainer = LightOnErrorContainer,
    background = WinterLightBackground,
    onBackground = WinterLightOnBackground,
    surface = WinterLightSurface,
    onSurface = WinterLightOnSurface,
    surfaceVariant = WinterLightSurfaceVariant,
    onSurfaceVariant = WinterLightOnSurfaceVariant,
    outline = WinterLightOutline,
    outlineVariant = WinterLightOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    inversePrimary = Color.White,
)

private val WinterDarkColors = darkColorScheme(
    primary = WinterDarkPrimary,
    onPrimary = WinterDarkOnPrimary,
    primaryContainer = WinterDarkPrimaryContainer,
    onPrimaryContainer = WinterDarkOnPrimaryContainer,
    secondary = WinterDarkSecondary,
    onSecondary = WinterDarkOnSecondary,
    secondaryContainer = WinterDarkSecondaryContainer,
    onSecondaryContainer = WinterDarkOnSecondaryContainer,
    tertiary = WinterDarkTertiary,
    onTertiary = WinterDarkOnTertiary,
    tertiaryContainer = WinterDarkTertiaryContainer,
    onTertiaryContainer = WinterDarkOnTertiaryContainer,
    error = DarkError,
    errorContainer = DarkErrorContainer,
    onError = DarkOnError,
    onErrorContainer = DarkOnErrorContainer,
    background = WinterDarkBackground,
    onBackground = WinterDarkOnBackground,
    surface = WinterDarkSurface,
    onSurface = WinterDarkOnSurface,
    surfaceVariant = WinterDarkSurfaceVariant,
    onSurfaceVariant = WinterDarkOnSurfaceVariant,
    outline = WinterDarkOutline,
    outlineVariant = WinterDarkOutlineVariant,
    scrim = Color.Black,
    inverseSurface = Color.White,
    inverseOnSurface = Color.Black,
    inversePrimary = Color.Black,
)

@Composable
fun WeatherAppTheme(
    themeMode: ThemeMode = ThemeMode.System,
    themeStyle: ThemeStyle = ThemeStyle.Default,
    dynamicDecorationsEnabled: Boolean = true,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
        ThemeMode.System -> isSystemInDarkTheme()
    }
    val resolvedThemeStyle = themeStyle.resolveSeasonalStyle()
    val colors = colorSchemeFor(resolvedThemeStyle, useDarkTheme)
    val navBarColors = navBarColorsFor(colors, useDarkTheme)
    val materialTokens = materialTokensFor(resolvedThemeStyle, colors, useDarkTheme)

    CompositionLocalProvider(
        LocalNavBarColors provides navBarColors,
        LocalResolvedThemeStyle provides resolvedThemeStyle,
        LocalDynamicThemeDecorationsEnabled provides dynamicDecorationsEnabled,
        LocalThemeMaterialTokens provides materialTokens
    ) {
        MaterialTheme(
            colorScheme = colors,
            typography = Typography,
            content = content
        )
    }
}

private fun colorSchemeFor(themeStyle: ThemeStyle, useDarkTheme: Boolean): ColorScheme {
    return when (themeStyle) {
        ThemeStyle.Default ->
            if (useDarkTheme) DefaultDarkColors else DefaultLightColors

        ThemeStyle.Spring ->
            if (useDarkTheme) SpringDarkColors else SpringLightColors

        ThemeStyle.Summer ->
            if (useDarkTheme) SummerDarkColors else SummerLightColors

        ThemeStyle.Autumn ->
            if (useDarkTheme) AutumnDarkColors else AutumnLightColors

        ThemeStyle.Winter ->
            if (useDarkTheme) WinterDarkColors else WinterLightColors

        ThemeStyle.SeasonalAuto ->
            if (useDarkTheme) DefaultDarkColors else DefaultLightColors
    }
}

private fun navBarColorsFor(colors: ColorScheme, useDarkTheme: Boolean): NavBarColors {
    val containerAlpha = if (useDarkTheme) 0.88f else 0.82f
    val indicatorAlpha = if (useDarkTheme) 0.24f else 0.14f
    return NavBarColors(
        containerColor = colors.surface.copy(alpha = containerAlpha),
        contentColor = colors.onSurface,
        selectedIconColor = colors.primary,
        selectedTextColor = colors.primary,
        unselectedIconColor = colors.onSurfaceVariant,
        unselectedTextColor = colors.onSurfaceVariant,
        indicatorColor = colors.primary.copy(alpha = indicatorAlpha)
    )
}

private fun materialTokensFor(
    themeStyle: ThemeStyle,
    colors: ColorScheme,
    useDarkTheme: Boolean
): ThemeMaterialTokens {
    val defaultTokens = ThemeMaterialTokens(
        navOutlineColor = colors.outlineVariant.copy(alpha = 0.45f),
        cardGradientStart = colors.primaryContainer.copy(alpha = 0.95f),
        cardGradientMiddle = colors.surface.copy(alpha = if (useDarkTheme) 0.88f else 0.90f),
        cardGradientEnd = colors.tertiaryContainer.copy(alpha = 0.72f),
        cardBorderColor = colors.onSurface.copy(alpha = 0.08f),
        chipColor = colors.surface.copy(alpha = 0.34f),
        chipEmphasisColor = colors.primary.copy(alpha = 0.12f),
        metricSurfaceColor = colors.surface.copy(alpha = 0.46f),
        cityCardContainerColor = colors.surface.copy(alpha = if (useDarkTheme) 0.82f else 0.74f),
        cityCardBorderColor = colors.outlineVariant.copy(alpha = 0.36f),
        stateContainerColor = colors.surface.copy(alpha = 0.58f),
        stateAccentColor = colors.primary,
        loadingTrackColor = colors.primary.copy(alpha = 0.18f)
    )

    return when (themeStyle) {
        ThemeStyle.Spring -> defaultTokens.copy(
            cardGradientStart = colors.primaryContainer.copy(alpha = 0.96f),
            cardGradientMiddle = colors.surface.copy(alpha = 0.92f),
            cardGradientEnd = colors.tertiaryContainer.copy(alpha = 0.78f),
            chipEmphasisColor = colors.primary.copy(alpha = 0.16f),
            metricSurfaceColor = colors.secondaryContainer.copy(alpha = 0.42f),
            cityCardContainerColor = colors.surface.copy(alpha = if (useDarkTheme) 0.84f else 0.76f),
            stateContainerColor = colors.surface.copy(alpha = 0.62f),
            stateAccentColor = colors.tertiary
        )

        ThemeStyle.Summer -> defaultTokens.copy(
            navOutlineColor = colors.primary.copy(alpha = 0.24f),
            cardGradientStart = colors.primaryContainer.copy(alpha = 0.98f),
            cardGradientMiddle = colors.surface.copy(alpha = 0.88f),
            cardGradientEnd = colors.secondaryContainer.copy(alpha = 0.76f),
            chipEmphasisColor = colors.tertiary.copy(alpha = 0.20f),
            metricSurfaceColor = colors.primaryContainer.copy(alpha = 0.34f),
            cityCardContainerColor = colors.surface.copy(alpha = if (useDarkTheme) 0.80f else 0.72f),
            stateAccentColor = colors.tertiary,
            loadingTrackColor = colors.secondary.copy(alpha = 0.22f)
        )

        ThemeStyle.Autumn -> defaultTokens.copy(
            navOutlineColor = colors.tertiary.copy(alpha = 0.24f),
            cardGradientStart = colors.primaryContainer.copy(alpha = 0.96f),
            cardGradientMiddle = colors.surface.copy(alpha = 0.90f),
            cardGradientEnd = colors.tertiaryContainer.copy(alpha = 0.82f),
            chipEmphasisColor = colors.tertiary.copy(alpha = 0.18f),
            metricSurfaceColor = colors.tertiaryContainer.copy(alpha = 0.34f),
            cityCardContainerColor = colors.surface.copy(alpha = if (useDarkTheme) 0.84f else 0.76f),
            stateAccentColor = colors.primary
        )

        ThemeStyle.Winter -> defaultTokens.copy(
            navOutlineColor = colors.secondary.copy(alpha = 0.22f),
            cardGradientStart = colors.primaryContainer.copy(alpha = 0.90f),
            cardGradientMiddle = colors.surface.copy(alpha = 0.94f),
            cardGradientEnd = colors.secondaryContainer.copy(alpha = 0.66f),
            chipColor = colors.surface.copy(alpha = 0.46f),
            chipEmphasisColor = colors.tertiary.copy(alpha = 0.14f),
            metricSurfaceColor = colors.surface.copy(alpha = 0.56f),
            cityCardContainerColor = colors.surface.copy(alpha = if (useDarkTheme) 0.86f else 0.82f),
            stateContainerColor = colors.surface.copy(alpha = 0.70f),
            stateAccentColor = colors.primary,
            loadingTrackColor = colors.primary.copy(alpha = 0.24f)
        )

        else -> defaultTokens
    }
}
