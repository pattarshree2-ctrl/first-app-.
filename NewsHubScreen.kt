package com.aihub.app.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.aihub.app.navigation.openInBrowser
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

@Composable
fun NewsHubScreen(navController: NavHostController) {
    ScreenPage({ SectionBackgrounds.NewsBackground() }) {
        ScreenHeader("News Hub", "Stay informed", BlueLight) { navController.popBackStack() }
        listOf(
            Triple("Google News", "All news in one place", "https://news.google.com"),
            Triple("BBC News", "Global news", "https://www.bbc.com/news"),
            Triple("CNN", "Breaking news", "https://www.cnn.com"),
            Triple("Reuters", "World news", "https://www.reuters.com"),
            Triple("The Hindu", "Indian news", "https://www.thehindu.com"),
            Triple("Times of India", "Indian news", "https://timesofindia.indiatimes.com"),
            Triple("NDTV", "Indian news", "https://www.ndtv.com"),
            Triple("TechCrunch", "Tech news", "https://techcrunch.com")
        ).forEach { (name, desc, url) ->
            LinkCard(name, desc, Icons.Filled.Newspaper, BlueAccent) { navController.openInBrowser(url) }
        }
    }
}
