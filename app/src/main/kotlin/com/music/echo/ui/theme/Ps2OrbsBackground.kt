package echo.music.iad1tya.ui.theme

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun Ps2OrbsBackground(modifier: Modifier = Modifier) {
    val ps2 = MaterialTheme.ps2
    val infiniteTransition = rememberInfiniteTransition(label = "ps2_bios_orbs")

    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 15000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ps2_orbit_angle"
    )

    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ps2_glow_pulse"
    )

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        ps2.canvas,
                        ps2.surface1,
                        ps2.canvas
                    )
                )
            )
    ) {
        val centerX = size.width / 2f
        val centerY = size.height * 0.40f
        val orbitRadiusX = size.width * 0.28f
        val orbitRadiusY = size.height * 0.13f
        val orbCount = 7

        // Central BIOS sapphire nebula glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    ps2.accentBlue.copy(alpha = 0.28f),
                    Color.Transparent
                ),
                center = Offset(centerX, centerY),
                radius = size.width * 0.65f * pulse
            ),
            radius = size.width * 0.65f * pulse,
            center = Offset(centerX, centerY)
        )

        // 7 Floating PS2 Light Orbs with trailing light tails
        for (i in 0 until orbCount) {
            val phase = angle + (i * (2 * Math.PI / orbCount)).toFloat()
            val x = centerX + cos(phase) * orbitRadiusX
            val y = centerY + sin(phase) * orbitRadiusY + (sin(phase * 2f) * 32f)

            for (t in 1..3) {
                val trailPhase = phase - (t * 0.14f)
                val tx = centerX + cos(trailPhase) * orbitRadiusX
                val ty = centerY + sin(trailPhase) * orbitRadiusY + (sin(trailPhase * 2f) * 32f)
                drawCircle(
                    color = ps2.accentCyan.copy(alpha = 0.25f / t),
                    radius = (16f - t * 3f),
                    center = Offset(tx, ty)
                )
            }

            // Outer sapphire aura
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ps2.accentBlue.copy(alpha = 0.72f),
                        Color.Transparent
                    ),
                    center = Offset(x, y),
                    radius = 40f * pulse
                ),
                radius = 40f * pulse,
                center = Offset(x, y)
            )

            // Bright crystal cyan core
            drawCircle(
                color = ps2.accentCyan,
                radius = 10f,
                center = Offset(x, y)
            )
        }
    }
}

fun Modifier.ps2SapphireGlass(
    ps2: Ps2Tokens,
    cornerRadius: Dp = 20.dp
): Modifier = this
    .clip(RoundedCornerShape(cornerRadius))
    .background(
        Brush.verticalGradient(
            colors = listOf(
                ps2.surface2.copy(alpha = 0.58f),
                ps2.surface1.copy(alpha = 0.36f)
            )
        )
    )
    .border(
        width = 1.dp,
        brush = Brush.verticalGradient(
            colors = listOf(
                ps2.accentCyan.copy(alpha = 0.45f),
                ps2.border
            )
        ),
        shape = RoundedCornerShape(cornerRadius)
    )
