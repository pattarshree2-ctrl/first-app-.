package com.aihub.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.navigation.Screen
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

@Composable
fun ProfileScreen(navController: NavHostController) {
    var showAbout by remember { mutableStateOf(false) }

    ScreenPage({ SectionBackgrounds.DefaultBackground() }) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.size(80.dp).clip(CircleShape).background(Brush.linearGradient(listOf(PurpleNeon, CyanAccent))),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Filled.Person, "Profile", tint = Color.White, modifier = Modifier.size(40.dp)) }
            Spacer(modifier = Modifier.height(12.dp))
            Text("AI HUB", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Version 1.0.0", color = PurpleNeonLight, fontSize = 13.sp)
        }
        Spacer(modifier = Modifier.height(32.dp))

        LinkCard("Settings", "App preferences & data", Icons.Filled.Settings, PurpleNeonLight, ChevronIcon) {
            navController.navigate(Screen.Settings.route)
        }
        LinkCard("API Keys", "Manage your AI service keys", Icons.Filled.Key, PurpleNeonLight, ChevronIcon) {
            navController.navigate(Screen.ApiKeys.route)
        }
        LinkCard("Bookmarks", "Your saved websites", Icons.Filled.Bookmark, PurpleNeonLight, ChevronIcon) {
            navController.navigate(Screen.Bookmarks.route)
        }
        LinkCard("About AI HUB", "What this app does", Icons.Filled.Info, PurpleNeonLight, ChevronIcon) { showAbout = true }
    }

    if (showAbout) AboutDialog { showAbout = false }
}

@Composable
fun AboutDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SurfaceDark,
        title = { Text("AI HUB 1.0.0", color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Text(
                "A hub that brings a browser, AI services, shopping, social apps and everyday tools into one place. " +
                    "Many sections open the official app or website of the service. Your API keys are stored encrypted on this device only.",
                color = TextSecondary
            )
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("OK", color = PurpleNeonLight) } }
    )
}
