package io.github.thorvald_fr.basicflipscore.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import io.github.thorvald_fr.basicflipscore.ui.theme.RoundColors
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private class Particle(
    val x: Float,
    val y0: Float,
    val size: Float,
    val colorIndex: Int,
    val fallSpeed: Float,
    val twinklePhase: Float,
)

/** Drifting, twinkling sparkles celebrating a win. Pure Canvas, no external assets. */
@Composable
fun SparkleOverlay(modifier: Modifier = Modifier) {
    val particles = remember {
        val random = Random(seed = 42)
        List(42) {
            Particle(
                x = random.nextFloat(),
                y0 = random.nextFloat(),
                size = 4f + random.nextFloat() * 7f,
                colorIndex = random.nextInt(RoundColors.size),
                fallSpeed = 0.25f + random.nextFloat() * 0.5f,
                twinklePhase = random.nextFloat(),
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "sparkle-time")
    val time by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "time",
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        for (p in particles) {
            val fallen = (p.y0 + time * p.fallSpeed) % 1f
            val cx = p.x * w
            val cy = fallen * h
            val twinkle = 0.25f + 0.75f * abs(sin((time + p.twinklePhase) * 2f * PI.toFloat()))
            drawSparkle(
                center = Offset(cx, cy),
                outerRadius = p.size,
                color = RoundColors[p.colorIndex],
                alpha = twinkle,
            )
        }
    }
}

private fun DrawScope.drawSparkle(
    center: Offset,
    outerRadius: Float,
    color: Color,
    alpha: Float,
) {
    val innerRadius = outerRadius * 0.35f
    val path = Path()
    val points = 4
    val step = PI.toFloat() / points
    for (i in 0 until points * 2) {
        val radius = if (i % 2 == 0) outerRadius else innerRadius
        val angle = i * step
        val x = center.x + radius * cos(angle)
        val y = center.y + radius * sin(angle)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color, alpha = alpha)
}
