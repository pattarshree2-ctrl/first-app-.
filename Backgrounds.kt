package com.aihub.app.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.sin

/** Every section gets its own animated background. */
object SectionBackgrounds {
    @Composable fun AIChatBackground() = AnimatedGradientBackground(listOf(AIChatBgStart, Color(0xFF4C1D95), AIChatBgEnd), true, false, PurpleNeonLight)
    @Composable fun ImageGenBackground() = AnimatedGradientBackground(listOf(ImageGenBgStart, Color(0xFF4C1D95), ImageGenBgEnd), true, false, CyanLight)
    @Composable fun VideoGenBackground() = AnimatedGradientBackground(listOf(VideoGenBgStart, Color(0xFF1E3A8A), VideoGenBgEnd), true, false, BlueLight)
    @Composable fun ShoppingBackground() = AnimatedGradientBackground(listOf(ShoppingBgStart, Color(0xFF6D28D9), ShoppingBgEnd), true, false, GoldLight)
    @Composable fun SocialMediaBackground() = AnimatedGradientBackground(listOf(SocialBgStart, Color(0xFF9333EA), SocialBgEnd), true, false, PinkLight)
    @Composable fun BrowserBackground() = AnimatedGradientBackground(listOf(BrowserBgStart, Color(0xFF1E3A8A), BrowserBgEnd), true, false, BlueLight)
    @Composable fun MusicBackground() = AnimatedGradientBackground(listOf(MusicBgStart, Color(0xFF5B21B6), MusicBgEnd), false, true, PurpleNeonLight)
    @Composable fun VoiceBackground() = AnimatedGradientBackground(listOf(VoiceBgStart, Color(0xFF164E63), VoiceBgEnd), false, true, CyanLight)
    @Composable fun QRScannerBackground() = AnimatedGradientBackground(listOf(QRScanBgStart, Color(0xFF065F46), QRScanBgEnd), true, false, GreenLight)
    @Composable fun ArenaBackground() = AnimatedGradientBackground(listOf(ArenaBgStart, Color(0xFF5B21B6), ArenaBgEnd), true, false, PurpleNeonLight)
    @Composable fun GmailBackground() = AnimatedGradientBackground(listOf(GmailBgStart, Color(0xFF7F1D1D), GmailBgEnd), true, false, RedLight)
    @Composable fun FileManagerBackground() = AnimatedGradientBackground(listOf(FileManagerBgStart, Color(0xFF1E3A8A), FileManagerBgEnd), true, false, BlueLight)
    @Composable fun PDFReaderBackground() = AnimatedGradientBackground(listOf(PDFBgStart, Color(0xFF92400E), PDFBgEnd), true, false, GoldLight)
    @Composable fun TranslatorBackground() = AnimatedGradientBackground(listOf(TranslatorBgStart, Color(0xFF0E7490), TranslatorBgEnd), true, false, CyanLight)
    @Composable fun NewsBackground() = AnimatedGradientBackground(listOf(NewsBgStart, Color(0xFF1E3A8A), NewsBgEnd), true, false, BlueLight)
    @Composable fun GalleryBackground() = AnimatedGradientBackground(listOf(GalleryBgStart, Color(0xFF065F46), GalleryBgEnd), true, false, GreenLight)
    @Composable fun ProductivityBackground() = AnimatedGradientBackground(listOf(ProductivityBgStart, Color(0xFF0E7490), ProductivityBgEnd), true, false, CyanLight)
    @Composable fun HomeBackground() = AnimatedGradientBackground(listOf(DarkNavy, DarkNavyLight, Color(0xFF1A1E45), DarkNavy), true, false, PurpleNeonLight)
    @Composable fun DefaultBackground() = AnimatedGradientBackground(listOf(DarkNavy, DarkNavyLight, DarkNavy))
}

@Composable
fun AnimatedGradientBackground(
    colors: List<Color>,
    showParticles: Boolean = false,
    showWaveLines: Boolean = false,
    particleColor: Color = PurpleNeonLight
) {
    var time by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        val start = withFrameNanos { it }
        while (true) {
            withFrameNanos { time = (it - start) / 1_000_000_000f }
        }
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        drawRect(brush = Brush.verticalGradient(colors = colors, startY = 0f, endY = size.height))
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(particleColor.copy(alpha = 0.08f), Color.Transparent),
                center = center,
                radius = size.width * 0.8f
            ),
            radius = size.width * 0.8f,
            center = center
        )
        if (showParticles) drawParticles(time, particleColor)
        if (showWaveLines) drawWaveLines(time, particleColor)
    }
}

private fun DrawScope.drawParticles(time: Float, color: Color) {
    repeat(25) { i ->
        val seed = i * 137.5f
        val x = (sin(time * 0.3f + seed) * 0.5f + 0.5f) * size.width
        val y = (cos(time * 0.2f + seed * 0.7f) * 0.5f + 0.5f) * size.height
        val alpha = (sin(time * 0.5f + i) * 0.3f + 0.3f).coerceIn(0f, 0.6f)
        val radius = (sin(time * 0.4f + i * 0.5f) * 2f + 3f).coerceAtLeast(1f)
        drawCircle(color = color.copy(alpha = alpha), radius = radius, center = Offset(x, y))
    }
}

private fun DrawScope.drawWaveLines(time: Float, color: Color) {
    repeat(5) { i ->
        val path = Path()
        val amplitude = 30f + i * 15f
        val frequency = 0.01f + i * 0.002f
        val yOffset = size.height * (0.2f + i * 0.15f)
        val phase = time * 1.5f + i * 1.2f
        path.moveTo(0f, yOffset)
        for (x in 0..size.width.toInt() step 4) {
            path.lineTo(x.toFloat(), yOffset + sin(x * frequency + phase) * amplitude)
        }
        drawPath(
            path = path,
            color = color.copy(alpha = 0.06f + i * 0.02f),
            style = Stroke(width = 2f, cap = StrokeCap.Round)
        )
    }
}
