package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkColorScheme =
  darkColorScheme(
    primary = ElectricIndigo,
    onPrimary = TextPrimaryDark,
    primaryContainer = ElectricIndigoContainer,
    onPrimaryContainer = TextPrimaryDark,
    secondary = NeonCyan,
    onSecondary = ObsidianBg,
    secondaryContainer = NeonCyanContainer,
    onSecondaryContainer = TextPrimaryDark,
    tertiary = VividCoral,
    onTertiary = TextPrimaryDark,
    tertiaryContainer = VividCoralContainer,
    onTertiaryContainer = TextPrimaryDark,
    background = ObsidianBg,
    onBackground = TextPrimaryDark,
    surface = ObsidianSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = ObsidianSurfaceContainer,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = ObsidianSurfaceContainer,
    surfaceContainerHigh = ObsidianSurfaceHigh,
    outline = ObsidianOutline,
    outlineVariant = ObsidianOutline.copy(alpha = 0.55f),
  )

private val LightColorScheme =
  lightColorScheme(
    primary = IndigoPrimaryLight,
    onPrimary = CloudSurface,
    primaryContainer = IndigoContainerLight,
    onPrimaryContainer = TextPrimaryLight,
    secondary = CyanSecondaryLight,
    onSecondary = CloudSurface,
    secondaryContainer = CyanContainerLight,
    onSecondaryContainer = TextPrimaryLight,
    tertiary = CoralTertiaryLight,
    onTertiary = CloudSurface,
    tertiaryContainer = CoralContainerLight,
    onTertiaryContainer = TextPrimaryLight,
    background = CloudBg,
    onBackground = TextPrimaryLight,
    surface = CloudSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = CloudSurfaceContainer,
    onSurfaceVariant = TextSecondaryLight,
    surfaceContainerLowest = CloudSurface,
    surfaceContainerLow = CloudBg,
    surfaceContainer = CloudSurfaceContainer,
    surfaceContainerHigh = CloudSurfaceHigh,
    outline = CloudOutline,
    outlineVariant = CloudOutline.copy(alpha = 0.65f),
  )

val AppShapes =
  Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun AuraFrameTheme(
  darkTheme: Boolean = true,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    shapes = AppShapes,
    content = content,
  )
}
