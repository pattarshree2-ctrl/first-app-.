package com.aihub.app.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.navigation.Screen
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

@Composable
fun AIScreen(navController: NavHostController) {
    ScreenPage({ SectionBackgrounds.ArenaBackground() }) {
        Text("AI Tools", color = TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Powered by Artificial Intelligence", color = TextSecondary, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(24.dp))

        Text("AI Chat", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(12.dp))

        listOf(
            Triple("ChatGPT", "OpenAI", Color(0xFF10A37F)),
            Triple("Gemini", "Google AI", BlueAccent),
            Triple("Claude", "Anthropic", OrangeAccent),
            Triple("Arena AI", "Compare AI models", PurpleNeon),
            Triple("Flow AI", "Creative AI", PinkAccent)
        ).forEach { (name, desc, color) ->
            LinkCard(name, desc, Icons.Filled.AutoAwesome, color, ChevronIcon) {
                navController.navigate(if (name == "Arena AI") Screen.ArenaAI.route else Screen.AIChat.route)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("AI Generators", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(12.dp))

        val generators = listOf(
            SectionItem("Image Generator", Icons.Filled.Image, listOf(BlueAccent, PurpleNeon), Screen.AIImageGen.route),
            SectionItem("Video Generator", Icons.Filled.VideoLibrary, listOf(Color(0xFF1E40AF), BlueAccent), Screen.AIVideoGen.route),
            SectionItem("Music Generator", Icons.Filled.MusicNote, listOf(PurpleNeon, CyanAccent), Screen.AIMusicGen.route),
            SectionItem("Voice Creator", Icons.Filled.Mic, listOf(CyanAccent, BlueAccent), Screen.AIVoiceCreator.route),
            SectionItem("Translator", Icons.Filled.Translate, listOf(BlueAccent, CyanAccent), Screen.Translator.route),
            SectionItem("Arena AI", Icons.Filled.AutoAwesome, listOf(PurpleNeon, PurpleNeonDark), Screen.ArenaAI.route)
        )
        SimpleGrid(items = generators, columns = 3) { gen, mod ->
            SectionCard(gen.title, gen.icon, gen.gradientColors, { navController.navigate(gen.route) }, mod)
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
