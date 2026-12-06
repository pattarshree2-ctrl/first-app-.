package com.aihub.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.aihub.app.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AILoadingIndicator(modifier: Modifier = Modifier, message: String = "Loading...") {
    val transition = rememberInfiniteTransition(label = "loading")
    val rotation by transition.animateFloat(
        0f, 360f,
        infiniteRepeatable(tween(1500, easing = LinearEasing), RepeatMode.Restart),
        label = "rotation"
    )
    val pulse by transition.animateFloat(
        0.7f, 1f,
        infiniteRepeatable(tween(800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse"
    )

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(modifier = Modifier.size(64.dp)) {
            drawArc(
                brush = Brush.sweepGradient(listOf(PurpleNeon, CyanAccent, PurpleNeon)),
                startAngle = rotation,
                sweepAngle = 270f,
                useCenter = false,
                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
            )
            repeat(3) { i ->
                val angle = (rotation + i * 120f) * Math.PI / 180
                val r = 20.dp.toPx() * pulse
                drawCircle(
                    color = PurpleNeonLight.copy(alpha = 0.6f),
                    radius = 4.dp.toPx(),
                    center = Offset(center.x + cos(angle).toFloat() * r, center.y + sin(angle).toFloat() * r)
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(message, color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
    }
}
