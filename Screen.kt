package com.aihub.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Browser : Screen("browser")
    object AI : Screen("ai")
    object Shopping : Screen("shopping")
    object Profile : Screen("profile")

    object SocialMedia : Screen("social_media")
    object AIChat : Screen("ai_chat")
    object AIImageGen : Screen("ai_image_gen")
    object AIVideoGen : Screen("ai_video_gen")
    object Gmail : Screen("gmail")
    object AIMusicGen : Screen("ai_music_gen")
    object AIVoiceCreator : Screen("ai_voice_creator")
    object QRScanner : Screen("qr_scanner")
    object QRGenerator : Screen("qr_generator")
    object FileManager : Screen("file_manager")
    object WebsiteSearch : Screen("website_search")
    object Bookmarks : Screen("bookmarks")
    object ArenaAI : Screen("arena_ai")
    object Productivity : Screen("productivity")
    object Translator : Screen("translator")
    object PDFReader : Screen("pdf_reader")
    object NewsHub : Screen("news_hub")
    object MediaGallery : Screen("media_gallery")
    object Settings : Screen("settings")
    object ApiKeys : Screen("api_keys")
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Home", Icons.Outlined.Home, Icons.Filled.Home),
    BottomNavItem(Screen.Browser, "Browser", Icons.Outlined.Language, Icons.Filled.Language),
    BottomNavItem(Screen.AI, "AI", Icons.Outlined.AutoAwesome, Icons.Filled.AutoAwesome),
    BottomNavItem(Screen.Shopping, "Shopping", Icons.Outlined.ShoppingBag, Icons.Filled.ShoppingBag),
    BottomNavItem(Screen.Profile, "Profile", Icons.Outlined.Person, Icons.Filled.Person)
)

/** Hand-off from any screen to the in-app browser. */
object BrowserRequest {
    var pending: String? = null
}

fun NavHostController.openInBrowser(url: String) {
    BrowserRequest.pending = url
    navigate(Screen.Browser.route) {
        popUpTo(graph.startDestinationId) { saveState = false }
        launchSingleTop = true
    }
}
