package echo.music.iad1tya.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val Ps2CosmicVoid = Color(0xFF05070C)
val Ps2AbyssSurface = Color(0xFF0B1120)
val Ps2SapphireGlass = Color(0x331E3A8A)
val Ps2OrbBlue = Color(0xFF2563EB)
val Ps2CrystalCyan = Color(0xFF38BDF8)
val Ps2TextWhite = Color(0xFFF8FAFC)
val Ps2TextIce = Color(0xFF93C5FD)
val Ps2GlassBorder = Color(0x6660A5FA)

@Immutable
data class Ps2Tokens(
  val canvas: Color = Ps2CosmicVoid,
  val surface1: Color = Ps2AbyssSurface,
  val surface2: Color = Ps2SapphireGlass,
  val border: Color = Ps2GlassBorder,
  val accentCyan: Color = Ps2CrystalCyan,
  val accentBlue: Color = Ps2OrbBlue,
  val textPrimary: Color = Ps2TextWhite,
  val textSecondary: Color = Ps2TextIce,
)

val LocalIsPs2Theme = staticCompositionLocalOf { false }
val LocalPs2Tokens = staticCompositionLocalOf { Ps2Tokens() }

val MaterialTheme.isPs2Theme: Boolean
  @Composable @ReadOnlyComposable get() = LocalIsPs2Theme.current

val MaterialTheme.ps2: Ps2Tokens
  @Composable @ReadOnlyComposable get() = LocalPs2Tokens.current

fun ps2ColorScheme(): ColorScheme =
  darkColorScheme(
    primary = Ps2CrystalCyan,
    onPrimary = Ps2CosmicVoid,
    primaryContainer = Ps2OrbBlue.copy(alpha = 0.28f),
    onPrimaryContainer = Ps2TextWhite,
    secondary = Ps2OrbBlue,
    onSecondary = Color.White,
    secondaryContainer = Ps2SapphireGlass,
    onSecondaryContainer = Ps2TextIce,
    background = Ps2CosmicVoid,
    onBackground = Ps2TextWhite,
    surface = Ps2CosmicVoid,
    onSurface = Ps2TextWhite,
    surfaceVariant = Ps2SapphireGlass,
    onSurfaceVariant = Ps2TextIce,
    surfaceTint = Color.Transparent,
    outline = Ps2GlassBorder,
    outlineVariant = Ps2GlassBorder,
    surfaceContainerLowest = Ps2CosmicVoid,
    surfaceContainerLow = Ps2AbyssSurface,
    surfaceContainer = Ps2AbyssSurface,
    surfaceContainerHigh = Ps2SapphireGlass,
    surfaceContainerHighest = Ps2SapphireGlass,
  )

fun ps2Shapes(): Shapes =
  Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(16.dp),
  )
