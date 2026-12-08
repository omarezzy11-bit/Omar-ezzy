package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val MarsaLightColorScheme = lightColorScheme(
  primary = MarsaNavy,
  onPrimary = MarsaWhite,
  primaryContainer = MarsaPetroleum,
  onPrimaryContainer = MarsaWhite,
  secondary = MarsaTurquoise,
  onSecondary = MarsaNavy,
  secondaryContainer = MarsaAqua,
  onSecondaryContainer = MarsaNavy,
  tertiary = MarsaAqua,
  background = MarsaLightGray,
  onBackground = TextPrimary,
  surface = MarsaWhite,
  onSurface = TextPrimary,
  surfaceVariant = SurfaceVariant,
  onSurfaceVariant = TextSecondary,
  outline = BorderColor,
  error = StateError,
  onError = MarsaWhite
)

private val MarsaDarkColorScheme = darkColorScheme(
  primary = MarsaAqua,
  onPrimary = MarsaNavy,
  primaryContainer = MarsaPetroleum,
  onPrimaryContainer = MarsaWhite,
  secondary = MarsaTurquoise,
  onSecondary = MarsaNavy,
  background = MarsaNavy,
  onBackground = MarsaWhite,
  surface = Color(0xFF132247),
  onSurface = MarsaWhite,
  surfaceVariant = Color(0xFF1B2E5C),
  onSurfaceVariant = MarsaLightGray,
  outline = Color(0xFF2C4073),
  error = StateError,
  onError = MarsaWhite
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false,
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) MarsaDarkColorScheme else MarsaLightColorScheme

  // Arabic First - Native RTL layout direction
  CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = Typography,
      content = content
    )
  }
}

@Composable
fun MarsaTheme(
  darkTheme: Boolean = false,
  content: @Composable () -> Unit
) {
  MyApplicationTheme(darkTheme = darkTheme, content = content)
}


