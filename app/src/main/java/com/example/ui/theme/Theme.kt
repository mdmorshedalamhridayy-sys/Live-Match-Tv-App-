package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = LimeNeon,
    onPrimary = Color.Black,
    secondary = LightLime,
    onSecondary = Color.Black,
    tertiary = LiveRed,
    background = MidnightBlack,
    onBackground = Color(0xFFF1F5F9),
    surface = DarkSurface,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = DarkSurfaceElevated,
    onSurfaceVariant = Color.White
  )

private val LightColorScheme = DarkColorScheme // Always use immersive dark mode layout for premium TV UI

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true, // Force Dark Immersive TV theme by default
  dynamicColor: Boolean = false, // Disable dynamic colors to protect the carefully designed Brand Palette
  content: @Composable () -> Unit,
) {
  val colorScheme = DarkColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
