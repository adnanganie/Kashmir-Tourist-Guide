package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val KashmirLightColorScheme = lightColorScheme(
    primary = DalPineDeep,
    onPrimary = Color.White,
    primaryContainer = DalPineContainer,
    onPrimaryContainer = OnDalPineContainer,
    secondary = ChinarCrimson,
    onSecondary = Color.White,
    secondaryContainer = ChinarContainer,
    onSecondaryContainer = OnChinarContainer,
    tertiary = SaffronGold,
    onTertiary = Color.White,
    tertiaryContainer = SaffronContainer,
    onTertiaryContainer = OnSaffronContainer,
    background = ParchmentBackground,
    onBackground = WalnutInk,
    surface = ParchmentSurface,
    onSurface = WalnutInk,
    surfaceVariant = ParchmentContainer,
    onSurfaceVariant = WalnutMuted,
    surfaceContainerLowest = ParchmentContainerLowest,
    surfaceContainerLow = ParchmentContainerLow,
    surfaceContainer = ParchmentContainer,
    surfaceContainerHigh = ParchmentContainerHigh,
    surfaceContainerHighest = ParchmentContainerHighest,
    outline = StoneOutline,
    outlineVariant = StoneOutlineVariant
)

private val KashmirDarkColorScheme = darkColorScheme(
    primary = DalPineLight,
    onPrimary = OnDalPineContainer,
    primaryContainer = DalPineDarkContainer,
    onPrimaryContainer = OnDalPineDarkContainer,
    secondary = ChinarSoft,
    onSecondary = OnChinarContainer,
    secondaryContainer = ChinarDarkContainer,
    onSecondaryContainer = OnChinarDarkContainer,
    tertiary = SaffronBright,
    onTertiary = OnSaffronContainer,
    tertiaryContainer = SaffronDarkContainer,
    onTertiaryContainer = OnSaffronDarkContainer,
    background = AlpineNightBackground,
    onBackground = WarmIvoryInk,
    surface = AlpineNightSurface,
    onSurface = WarmIvoryInk,
    surfaceVariant = AlpineNightContainer,
    onSurfaceVariant = WarmIvoryMuted,
    surfaceContainerLowest = AlpineNightContainerLowest,
    surfaceContainerLow = AlpineNightContainerLow,
    surfaceContainer = AlpineNightContainer,
    surfaceContainerHigh = AlpineNightContainerHigh,
    surfaceContainerHighest = AlpineNightContainerHighest,
    outline = AlpineOutline,
    outlineVariant = AlpineOutlineVariant
)

val KashmirShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KashmirGuideTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) KashmirDarkColorScheme else KashmirLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KashmirTypography,
        shapes = KashmirShapes,
        content = content
    )
}
