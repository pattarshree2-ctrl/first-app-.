package com.aihub.app.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aihub.app.ui.components.BottomNavBar
import com.aihub.app.ui.screens.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = bottomNavItems.any { it.screen.route == currentRoute }

    Scaffold(
        bottomBar = { if (showBottomBar) BottomNavBar(currentRoute, navController) },
        containerColor = Color.Transparent
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding).statusBarsPadding(),
            enterTransition = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
            exitTransition = { slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(300)) },
            popEnterTransition = { slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)) },
            popExitTransition = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(300)) }
        ) {
            composable(Screen.Home.route) { HomeScreen(navController) }
            composable(Screen.Browser.route) { BrowserScreen(navController) }
            composable(Screen.AI.route) { AIScreen(navController) }
            composable(Screen.Shopping.route) { ShoppingScreen(navController) }
            composable(Screen.Profile.route) { ProfileScreen(navController) }
            composable(Screen.SocialMedia.route) { SocialMediaScreen(navController) }
            composable(Screen.AIChat.route) { AIChatScreen(navController) }
            composable(Screen.AIImageGen.route) { AIImageGenScreen(navController) }
            composable(Screen.AIVideoGen.route) { AIVideoGenScreen(navController) }
            composable(Screen.Gmail.route) { GmailScreen(navController) }
            composable(Screen.AIMusicGen.route) { AIMusicGenScreen(navController) }
            composable(Screen.AIVoiceCreator.route) { AIVoiceCreatorScreen(navController) }
            composable(Screen.QRScanner.route) { QRScannerScreen(navController) }
            composable(Screen.QRGenerator.route) { QRGeneratorScreen(navController) }
            composable(Screen.FileManager.route) { FileManagerScreen(navController) }
            composable(Screen.WebsiteSearch.route) { BrowserScreen(navController) }
            composable(Screen.Bookmarks.route) { BookmarksScreen(navController) }
            composable(Screen.ArenaAI.route) { ArenaAIScreen(navController) }
            composable(Screen.Productivity.route) { ProductivityScreen(navController) }
            composable(Screen.Translator.route) { TranslatorScreen(navController) }
            composable(Screen.PDFReader.route) { PDFReaderScreen(navController) }
            composable(Screen.NewsHub.route) { NewsHubScreen(navController) }
            composable(Screen.MediaGallery.route) { MediaGalleryScreen(navController) }
            composable(Screen.Settings.route) { SettingsScreen(navController) }
            composable(Screen.ApiKeys.route) { ApiKeysScreen(navController) }
        }
    }
}
