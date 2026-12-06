package com.aihub.app.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.aihub.app.ui.theme.*

@Composable
fun AIVideoGenScreen(navController: NavHostController) = GeneratorScreen(
    navController = navController,
    background = { SectionBackgrounds.VideoGenBackground() },
    title = "AI Video Generator",
    subtitle = "Create videos with AI",
    subtitleColor = BlueLight,
    promptLabel = "Describe your video",
    placeholder = "A time-lapse of a sunrise over mountains...",
    optionsLabel = "Duration",
    options = listOf("5s", "10s", "15s", "30s"),
    buttonLabel = "Generate Video",
    buttonIcon = Icons.Filled.Movie,
    accent = BlueAccent,
    externalTitle = "External Video AI Services",
    services = listOf(
        ExternalService("Runway", "AI video generation", "https://runwayml.com"),
        ExternalService("Pika", "Text-to-video AI", "https://pika.art"),
        ExternalService("Synthesia", "AI video creation", "https://www.synthesia.io")
    ),
    serviceIcon = Icons.Filled.Movie
)
