package com.aihub.app.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.AIHubApplication
import com.aihub.app.navigation.Screen
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val db = remember { (context.applicationContext as AIHubApplication).database }
    var confirm by remember { mutableStateOf<String?>(null) }
    var showAbout by remember { mutableStateOf(false) }

    ScreenPage({ SectionBackgrounds.DefaultBackground() }) {
        ScreenHeader("Settings", "Preferences & data", TextTertiary) { navController.popBackStack() }

        SettingsHeader("General")
        LinkCard("Language", "Opens system language settings", Icons.Filled.Language, PurpleNeonLight, ChevronIcon) {
            try { context.startActivity(Intent(Settings.ACTION_LOCALE_SETTINGS)) }
            catch (e: Exception) { toast(context, "Open Android Settings > System > Languages") }
        }

        Spacer(modifier = Modifier.height(12.dp))
        SettingsHeader("Privacy & Security")
        LinkCard("API Keys", "Manage AI service keys", Icons.Filled.Key, PurpleNeonLight, ChevronIcon) {
            navController.navigate(Screen.ApiKeys.route)
        }
        LinkCard("Clear Browsing History", "Remove all browsing history", Icons.Filled.History, PurpleNeonLight, ChevronIcon) {
            confirm = "history"
        }
        LinkCard("Clear Cache", "Free up storage space", Icons.Filled.Storage, PurpleNeonLight, ChevronIcon) {
            confirm = "cache"
        }

        Spacer(modifier = Modifier.height(12.dp))
        SettingsHeader("About")
        LinkCard("About AI HUB", "Version 1.0.0", Icons.Filled.Info, PurpleNeonLight, ChevronIcon) { showAbout = true }
    }

    confirm?.let { what ->
        AlertDialog(
            onDismissRequest = { confirm = null },
            containerColor = SurfaceDark,
            title = { Text(if (what == "history") "Clear Browsing History" else "Clear Cache", color = TextPrimary, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    if (what == "history") "Delete all browsing history? This cannot be undone." else "Delete cached files?",
                    color = TextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (what == "history") {
                            scope.launch(Dispatchers.IO) { db.historyDao().clearHistory() }
                        } else {
                            context.cacheDir.listFiles()?.forEach { it.deleteRecursively() }
                        }
                        toast(context, "Done")
                        confirm = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RedAccent)
                ) { Text("Clear") }
            },
            dismissButton = { TextButton(onClick = { confirm = null }) { Text("Cancel", color = TextSecondary) } }
        )
    }
    if (showAbout) AboutDialog { showAbout = false }
}

@Composable
private fun SettingsHeader(title: String) {
    Text(title.uppercase(), color = PurpleNeonLight, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
    Spacer(modifier = Modifier.height(8.dp))
}
