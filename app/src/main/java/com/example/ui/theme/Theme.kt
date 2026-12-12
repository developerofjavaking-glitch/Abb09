package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val PrankBoxDarkColorScheme = darkColorScheme(
    primary = ChampagneGold,
    onPrimary = ObsidianOnGold,
    primaryContainer = ChampagneGoldSoft,
    onPrimaryContainer = ChampagneGold,
    secondary = EmeraldAccent,
    onSecondary = ObsidianOnGold,
    secondaryContainer = EmeraldSoft,
    onSecondaryContainer = EmeraldAccent,
    tertiary = SkyTerminal,
    onTertiary = ObsidianOnGold,
    background = ObsidianBackground,
    onBackground = IvoryText,
    surface = SlateSurface,
    onSurface = IvoryText,
    surfaceVariant = SlateSurfaceElevated,
    onSurfaceVariant = SilverText,
    outline = SlateOutline,
    error = RubyAlert,
    onError = IvoryText,
    errorContainer = RubySoft,
    onErrorContainer = RubyAlert
)

val PrankBoxShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PrankBoxTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PrankBoxDarkColorScheme,
        typography = PrankBoxTypography,
        shapes = PrankBoxShapes,
        content = content
    )
}
