package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.unit.dp
import com.example.weatherapp.presentation.theme.LocalDynamicThemeDecorationsEnabled
import com.example.weatherapp.presentation.theme.LocalResolvedThemeStyle
import com.example.weatherapp.presentation.theme.ThemeStyle
import kotlin.math.PI
import kotlin.math.sin

@Immutable
private data class SeasonalMotionState(
    val drift: Float,
    val pulse: Float,
    val wave: Float,
    val snowfall: Float,
    val sway: Float
)

@Composable
fun SeasonalBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val resolvedThemeStyle = LocalResolvedThemeStyle.current
    val dynamicDecorationsEnabled = LocalDynamicThemeDecorationsEnabled.current
    val colorScheme = MaterialTheme.colorScheme
    val backgroundBrush = backgroundBrushFor(resolvedThemeStyle, colorScheme)

    val infiniteTransition = rememberInfiniteTransition(label = "seasonal_background")
    val drift = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 11000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "drift"
    )
    val pulse = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val wave = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wave"
    )
    val snowfall = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "snowfall"
    )
    val sway = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sway"
    )

    val motionState = if (dynamicDecorationsEnabled) {
        SeasonalMotionState(
            drift = drift.value,
            pulse = pulse.value,
            wave = wave.value,
            snowfall = snowfall.value,
            sway = sway.value
        )
    } else {
        SeasonalMotionState(
            drift = 0f,
            pulse = 0.5f,
            wave = 0.5f,
            snowfall = 0f,
            sway = 0.5f
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundBrush)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (resolvedThemeStyle) {
                ThemeStyle.Spring -> drawSpringScene(colorScheme, motionState)
                ThemeStyle.Summer -> drawSummerScene(colorScheme, motionState)
                ThemeStyle.Autumn -> drawAutumnScene(colorScheme, motionState)
                ThemeStyle.Winter -> drawWinterScene(colorScheme, motionState)
                else -> drawDefaultScene(colorScheme, motionState)
            }
        }
        content()
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (resolvedThemeStyle) {
                ThemeStyle.Spring -> drawSpringForeground(colorScheme, motionState)
                ThemeStyle.Summer -> drawSummerForeground(colorScheme, motionState)
                ThemeStyle.Autumn -> drawAutumnForeground(colorScheme, motionState)
                ThemeStyle.Winter -> drawWinterForeground(colorScheme, motionState)
                else -> Unit
            }
        }
    }
}

private fun backgroundBrushFor(
    resolvedThemeStyle: ThemeStyle,
    colorScheme: ColorScheme
): Brush {
    return when (resolvedThemeStyle) {
        ThemeStyle.Spring -> Brush.verticalGradient(
            colors = listOf(
                colorScheme.primaryContainer.copy(alpha = 0.82f),
                colorScheme.background,
                colorScheme.tertiaryContainer.copy(alpha = 0.30f)
            )
        )

        ThemeStyle.Summer -> Brush.verticalGradient(
            colors = listOf(
                colorScheme.primaryContainer.copy(alpha = 0.86f),
                colorScheme.background,
                colorScheme.secondaryContainer.copy(alpha = 0.32f)
            )
        )

        ThemeStyle.Autumn -> Brush.verticalGradient(
            colors = listOf(
                colorScheme.primaryContainer.copy(alpha = 0.84f),
                colorScheme.background,
                colorScheme.tertiaryContainer.copy(alpha = 0.34f)
            )
        )

        ThemeStyle.Winter -> Brush.verticalGradient(
            colors = listOf(
                colorScheme.primaryContainer.copy(alpha = 0.76f),
                colorScheme.background,
                colorScheme.secondaryContainer.copy(alpha = 0.22f)
            )
        )

        else -> Brush.verticalGradient(
            colors = listOf(
                colorScheme.primaryContainer.copy(alpha = 0.70f),
                colorScheme.background,
                colorScheme.tertiaryContainer.copy(alpha = 0.24f)
            )
        )
    }
}

private fun DrawScope.drawDefaultScene(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                colorScheme.primary.copy(alpha = 0.12f + motionState.pulse * 0.04f),
                Color.Transparent
            )
        ),
        radius = size.minDimension * (0.44f + motionState.pulse * 0.04f),
        center = Offset(size.width * (0.18f + motionState.drift * 0.03f), size.height * 0.10f)
    )

    val lowerWave = Path().apply {
        val waveLift = motionState.wave * size.height * 0.03f
        moveTo(0f, size.height * 0.80f - waveLift)
        cubicTo(
            size.width * 0.20f, size.height * 0.72f - waveLift,
            size.width * 0.62f, size.height * 0.90f - waveLift,
            size.width, size.height * 0.76f - waveLift
        )
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(
        path = lowerWave,
        color = colorScheme.primaryContainer.copy(alpha = 0.14f),
        style = Fill
    )

    repeat(3) { index ->
        drawCircle(
            color = colorScheme.tertiary.copy(alpha = 0.05f + motionState.pulse * 0.03f),
            radius = (24 - index * 5).dp.toPx(),
            center = Offset(
                size.width * (0.72f + index * 0.08f),
                size.height * (0.12f + motionState.drift * 0.04f * (index + 1))
            )
        )
    }
}

private fun DrawScope.drawSpringScene(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                colorScheme.primary.copy(alpha = 0.16f + motionState.pulse * 0.05f),
                Color.Transparent
            )
        ),
        radius = size.minDimension * (0.40f + motionState.pulse * 0.03f),
        center = Offset(
            size.width * (0.15f + motionState.drift * 0.02f),
            size.height * 0.14f
        )
    )

    val willowShift = motionState.wave * 0.03f
    val willowSwing = sin(motionState.sway * PI.toFloat() * 2f) * 0.05f
    val willowPath = Path().apply {
        moveTo(size.width * 0.06f, size.height * 0.02f)
        cubicTo(
            size.width * (0.16f + willowShift + willowSwing), size.height * 0.18f,
            size.width * (0.18f + willowShift + willowSwing), size.height * 0.38f,
            size.width * (0.10f + willowShift - willowSwing), size.height * 0.56f
        )
        cubicTo(
            size.width * (0.06f + willowShift - willowSwing), size.height * 0.66f,
            size.width * (0.10f + willowShift + willowSwing), size.height * 0.76f,
            size.width * (0.16f + willowShift + willowSwing), size.height * 0.88f
        )
    }
    drawPath(
        path = willowPath,
        color = colorScheme.primary.copy(alpha = 0.22f),
        style = Stroke(width = 5.dp.toPx())
    )

    val petals = listOf(
        Offset(size.width * 0.74f, size.height * 0.20f),
        Offset(size.width * 0.84f, size.height * 0.30f),
        Offset(size.width * 0.70f, size.height * 0.36f),
        Offset(size.width * 0.86f, size.height * 0.48f),
        Offset(size.width * 0.78f, size.height * 0.58f),
        Offset(size.width * 0.60f, size.height * 0.24f),
        Offset(size.width * 0.64f, size.height * 0.46f),
        Offset(size.width * 0.68f, size.height * 0.70f)
    )
    petals.forEachIndexed { index, center ->
        val angle = motionState.drift * PI.toFloat() * (index + 1)
        val petalCenter = center + Offset(
            x = sin(angle) * (20f + index * 3.2f),
            y = motionState.wave * (16f + index * 3.4f)
        )
        val petalColor = if (index % 2 == 0) {
            colorScheme.tertiary.copy(alpha = 0.24f)
        } else {
            colorScheme.secondary.copy(alpha = 0.22f)
        }
        drawCircle(color = petalColor, radius = 11.dp.toPx(), center = petalCenter)
        drawCircle(
            color = Color.White.copy(alpha = 0.42f),
            radius = 4.4.dp.toPx(),
            center = petalCenter + Offset(3.dp.toPx(), -2.dp.toPx())
        )
    }
}

private fun DrawScope.drawSummerScene(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                colorScheme.tertiary.copy(alpha = 0.20f + motionState.pulse * 0.08f),
                Color.Transparent
            )
        ),
        radius = size.minDimension * (0.32f + motionState.pulse * 0.05f),
        center = Offset(size.width * 0.82f, size.height * 0.12f)
    )

    val waveShift = motionState.wave * size.height * 0.075f
    val waveOne = Path().apply {
        moveTo(0f, size.height * 0.70f - waveShift)
        cubicTo(
            size.width * 0.18f, size.height * 0.63f + waveShift,
            size.width * 0.42f, size.height * 0.77f - waveShift,
            size.width * 0.62f, size.height * 0.71f + waveShift
        )
        cubicTo(
            size.width * 0.80f, size.height * 0.66f - waveShift,
            size.width * 0.90f, size.height * 0.76f + waveShift,
            size.width, size.height * 0.70f - waveShift
        )
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(
        path = waveOne,
        brush = Brush.verticalGradient(
            colors = listOf(
                colorScheme.primary.copy(alpha = 0.16f),
                colorScheme.secondary.copy(alpha = 0.22f)
            ),
            startY = size.height * 0.62f,
            endY = size.height
        ),
        style = Fill
    )

    val waveTwo = Path().apply {
        moveTo(0f, size.height * 0.80f - waveShift * 0.6f)
        cubicTo(
            size.width * 0.14f, size.height * 0.75f + waveShift,
            size.width * 0.36f, size.height * 0.88f - waveShift,
            size.width * 0.56f, size.height * 0.81f + waveShift
        )
        cubicTo(
            size.width * 0.78f, size.height * 0.73f - waveShift,
            size.width * 0.88f, size.height * 0.85f + waveShift,
            size.width, size.height * 0.79f - waveShift * 0.6f
        )
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(
        path = waveTwo,
        color = colorScheme.primaryContainer.copy(alpha = 0.18f),
        style = Fill
    )

    repeat(4) { index ->
        drawCircle(
            color = Color.White.copy(alpha = 0.14f + motionState.pulse * 0.07f),
            radius = (16 - index * 2).dp.toPx(),
            center = Offset(
                size.width * (0.22f + index * 0.18f),
                size.height * (0.18f + motionState.drift * 0.05f * (index + 1))
            )
        )
    }
}

private fun DrawScope.drawAutumnScene(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    val cornerGlow = Path().apply {
        moveTo(size.width * 0.62f, 0f)
        cubicTo(
            size.width * 0.88f, size.height * 0.06f,
            size.width * 0.98f, size.height * 0.24f,
            size.width, size.height * 0.40f
        )
        lineTo(size.width, 0f)
        close()
    }
    drawPath(
        path = cornerGlow,
        brush = Brush.linearGradient(
            colors = listOf(
                colorScheme.tertiary.copy(alpha = 0.12f + motionState.pulse * 0.04f),
                colorScheme.primary.copy(alpha = 0.18f),
                Color.Transparent
            )
        ),
        style = Fill
    )

    val leafCenters = listOf(
        Offset(size.width * 0.16f, size.height * 0.16f),
        Offset(size.width * 0.82f, size.height * 0.28f),
        Offset(size.width * 0.24f, size.height * 0.60f),
        Offset(size.width * 0.72f, size.height * 0.76f),
        Offset(size.width * 0.90f, size.height * 0.54f),
        Offset(size.width * 0.58f, size.height * 0.18f),
        Offset(size.width * 0.62f, size.height * 0.44f)
    )
    leafCenters.forEachIndexed { index, center ->
        val offsetCenter = center + Offset(
            x = motionState.drift * (index + 1) * 18f,
            y = motionState.wave * (index + 1) * 11f
        )
        val leafColor = if (index % 2 == 0) {
            colorScheme.primary.copy(alpha = 0.24f)
        } else {
            colorScheme.tertiary.copy(alpha = 0.26f)
        }
        drawRoundRect(
            color = leafColor,
            topLeft = offsetCenter - Offset(16.dp.toPx(), 10.dp.toPx()),
            size = Size(32.dp.toPx(), 20.dp.toPx()),
            cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx())
        )
    }
}

private fun DrawScope.drawWinterScene(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    clipRect {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.08f + motionState.pulse * 0.04f),
                    Color.Transparent
                )
            ),
            blendMode = BlendMode.SrcOver
        )
    }

    repeat(28) { index ->
        val baseX = size.width * ((index * 13 % 97) / 100f)
        val baseY = size.height * ((index * 29 % 89) / 100f)
        val y = (baseY + motionState.snowfall * size.height * (0.50f + index * 0.016f)) % size.height
        val x = baseX + motionState.wave * (index % 3 - 1) * 20f
        val radius = if (index % 3 == 0) 4.8.dp.toPx() else 3.0.dp.toPx()
        drawCircle(
            color = Color.White.copy(alpha = if (index % 4 == 0) 0.64f else 0.38f),
            radius = radius,
            center = Offset(x, y)
        )
    }

    val branchPath = Path().apply {
        moveTo(size.width * 0.88f, size.height * 0.04f)
        cubicTo(
            size.width * 0.84f, size.height * 0.14f,
            size.width * 0.80f, size.height * 0.24f,
            size.width * 0.76f, size.height * 0.36f
        )
        moveTo(size.width * 0.81f, size.height * 0.18f)
        lineTo(size.width * 0.74f, size.height * 0.13f)
        moveTo(size.width * 0.78f, size.height * 0.28f)
        lineTo(size.width * 0.70f, size.height * 0.24f)
    }
    drawPath(
        path = branchPath,
        color = colorScheme.onBackground.copy(alpha = 0.16f),
        style = Stroke(width = 3.dp.toPx())
    )

    listOf(
        Offset(size.width * 0.72f, size.height * 0.13f),
        Offset(size.width * 0.69f, size.height * 0.25f),
        Offset(size.width * 0.80f, size.height * 0.32f)
    ).forEach { center ->
        drawCircle(
            color = colorScheme.tertiary.copy(alpha = 0.22f + motionState.pulse * 0.04f),
            radius = 6.dp.toPx(),
            center = center
        )
    }
}

private fun DrawScope.drawSpringForeground(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    val petals = listOf(
        Offset(size.width * 0.16f, size.height * 0.76f),
        Offset(size.width * 0.24f, size.height * 0.84f),
        Offset(size.width * 0.82f, size.height * 0.18f)
    )
    petals.forEachIndexed { index, center ->
        val petalCenter = center + Offset(
            x = sin((motionState.drift + index * 0.17f) * PI.toFloat() * 2f) * 30f,
            y = motionState.wave * (16f + index * 6f)
        )
        drawCircle(
            color = colorScheme.tertiary.copy(alpha = 0.18f),
            radius = 14.dp.toPx(),
            center = petalCenter
        )
    }
}

private fun DrawScope.drawSummerForeground(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    val crestHeight = size.height * (0.84f - motionState.wave * 0.08f)
    val crest = Path().apply {
        moveTo(0f, crestHeight)
        cubicTo(
            size.width * 0.18f, crestHeight - size.height * 0.09f,
            size.width * 0.42f, crestHeight + size.height * 0.06f,
            size.width * 0.64f, crestHeight - size.height * 0.05f
        )
        cubicTo(
            size.width * 0.78f, crestHeight - size.height * 0.10f,
            size.width * 0.92f, crestHeight + size.height * 0.06f,
            size.width, crestHeight - size.height * 0.04f
        )
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(
        path = crest,
        brush = Brush.verticalGradient(
            colors = listOf(
                colorScheme.secondary.copy(alpha = 0.10f),
                colorScheme.primary.copy(alpha = 0.18f)
            ),
            startY = crestHeight - size.height * 0.08f,
            endY = size.height
        ),
        style = Fill
    )
}

private fun DrawScope.drawAutumnForeground(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    val floatingLeaves = listOf(
        Offset(size.width * 0.12f, size.height * 0.72f),
        Offset(size.width * 0.88f, size.height * 0.22f),
        Offset(size.width * 0.76f, size.height * 0.68f)
    )
    floatingLeaves.forEachIndexed { index, center ->
        val offsetCenter = center + Offset(
            x = sin((motionState.drift + index * 0.14f) * PI.toFloat() * 2f) * 34f,
            y = motionState.wave * (18f + index * 7f)
        )
        drawRoundRect(
            color = colorScheme.primary.copy(alpha = 0.18f),
            topLeft = offsetCenter - Offset(18.dp.toPx(), 11.dp.toPx()),
            size = Size(36.dp.toPx(), 22.dp.toPx()),
            cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx())
        )
    }
}

private fun DrawScope.drawWinterForeground(
    colorScheme: ColorScheme,
    motionState: SeasonalMotionState
) {
    repeat(10) { index ->
        val baseX = size.width * ((index * 19 % 91) / 100f)
        val baseY = size.height * ((index * 23 % 87) / 100f)
        val y = (baseY + motionState.snowfall * size.height * (0.62f + index * 0.03f)) % size.height
        drawCircle(
            color = Color.White.copy(alpha = 0.30f),
            radius = 3.8.dp.toPx(),
            center = Offset(baseX + motionState.wave * (index % 2 - 0.5f) * 12f, y)
        )
    }
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                colorScheme.secondary.copy(alpha = 0.10f + motionState.pulse * 0.04f),
                Color.Transparent
            )
        ),
        radius = size.minDimension * 0.20f,
        center = Offset(size.width * 0.86f, size.height * 0.18f)
    )
}
