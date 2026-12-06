package com.aihub.app.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Image
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.aihub.app.ui.theme.*

@Composable
fun AIImageGenScreen(navController: NavHostController) = GeneratorScreen(
    navController = navController,
    background = { SectionBackgrounds.ImageGenBackground() },
    title = "AI Image Generator",
    subtitle = "Create stunning images with AI",
    subtitleColor = CyanLight,
    promptLabel = "Describe your image",
    placeholder = "A futuristic city with neon lights at sunset, cinematic style...",
    optionsLabel = "Style",
    options = listOf("Realistic", "Anime", "3D", "Artistic", "Cinematic"),
    buttonLabel = "Generate Image",
    buttonIcon = Icons.Filled.AutoAwesome,
    accent = CyanAccent,
    externalTitle = "Try External Services",
    services = listOf(
        ExternalService("DALL-E", "OpenAI's image generator", "https://openai.com/dall-e-3"),
        ExternalService("Midjourney", "AI art generation", "https://www.midjourney.com"),
        ExternalService("Stability AI", "Stable Diffusion", "https://stability.ai"),
        ExternalService("Leonardo AI", "AI image generation", "https://leonardo.ai")
    ),
    serviceIcon = Icons.Filled.Image
)
