package com.aihub.app.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.aihub.app.ui.theme.*

@Composable
fun AIMusicGenScreen(navController: NavHostController) = GeneratorScreen(
    navController = navController,
    background = { SectionBackgrounds.MusicBackground() },
    title = "AI Music Generator",
    subtitle = "Create music with AI",
    subtitleColor = PurpleNeonLight,
    promptLabel = "Describe your music",
    placeholder = "Upbeat electronic dance music with synth pads...",
    optionsLabel = "Genre",
    options = listOf("Pop", "Rock", "Electronic", "Classical", "Hip-Hop"),
    buttonLabel = "Generate Music",
    buttonIcon = Icons.Filled.MusicNote,
    accent = PurpleNeon,
    externalTitle = "External AI Music Services",
    services = listOf(
        ExternalService("Suno", "AI music generation", "https://suno.com"),
        ExternalService("AIVA", "AI music composer", "https://www.aiva.ai"),
        ExternalService("Mubert", "AI-generated music", "https://mubert.com")
    ),
    serviceIcon = Icons.Filled.MusicNote
)
