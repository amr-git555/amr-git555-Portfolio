package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = ElectricMint,
    onPrimary = OnElectricMint,
    primaryContainer = MintGlowContainer,
    onPrimaryContainer = OnMintGlowContainer,
    secondary = LuminousIris,
    onSecondary = OnLuminousIris,
    secondaryContainer = IrisGlowContainer,
    onSecondaryContainer = OnIrisGlowContainer,
    tertiary = SolarAmber,
    onTertiary = OnSolarAmber,
    tertiaryContainer = AmberGlowContainer,
    onTertiaryContainer = OnAmberGlowContainer,
    background = VoidObsidian,
    onBackground = PureWhiteInk,
    surface = CarbonSurface,
    onSurface = PureWhiteInk,
    surfaceVariant = GraphiteCard,
    onSurfaceVariant = ZincMuted,
    surfaceContainerLow = CarbonSurface,
    surfaceContainer = GraphiteCard,
    surfaceContainerHigh = SlateElevated,
    outline = HairlineGlassDark,
    outlineVariant = HairlineGlassDark.copy(alpha = 0.55f),
)

private val LightColorScheme = lightColorScheme(
    primary = EmeraldLight,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainerLight,
    onPrimaryContainer = OnEmeraldContainerLight,
    secondary = IndigoLight,
    onSecondary = Color.White,
    secondaryContainer = IndigoContainerLight,
    onSecondaryContainer = OnIndigoContainerLight,
    tertiary = AmberLight,
    onTertiary = Color.White,
    tertiaryContainer = AmberContainerLight,
    onTertiaryContainer = OnAmberContainerLight,
    background = SpatialAlabaster,
    onBackground = ObsidianInk,
    surface = FrostWhite,
    onSurface = ObsidianInk,
    surfaceVariant = MistSurface,
    onSurfaceVariant = SlateMuted,
    surfaceContainerLow = FrostWhite,
    surfaceContainer = MistSurface,
    surfaceContainerHigh = CloudElevated,
    outline = HairlineGlassLight,
    outlineVariant = HairlineGlassLight.copy(alpha = 0.65f),
)

val PortfolioShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = PortfolioShapes,
        content = content,
    )
}
