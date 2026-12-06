package com.aihub.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.navigation.Screen
import com.aihub.app.navigation.openInBrowser
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

data class SectionItem(
    val title: String,
    val icon: ImageVector,
    val gradientColors: List<Color>,
    val route: String
)

val mainSections = listOf(
    SectionItem("Social Media", Icons.Filled.Share, listOf(PinkAccent, PurpleNeon), Screen.SocialMedia.route),
    SectionItem("AI Chat", Icons.Filled.Chat, listOf(PurpleNeon, PurpleNeonDark), Screen.AIChat.route),
    SectionItem("AI Image Gen", Icons.Filled.Image, listOf(BlueAccent, PurpleNeon), Screen.AIImageGen.route),
    SectionItem("AI Video Gen", Icons.Filled.VideoLibrary, listOf(Color(0xFF1E40AF), BlueAccent), Screen.AIVideoGen.route),
    SectionItem("Gmail", Icons.Filled.Email, listOf(RedAccent, Color(0xFFDC2626)), Screen.Gmail.route),
    SectionItem("AI Music", Icons.Filled.MusicNote, listOf(PurpleNeon, CyanAccent), Screen.AIMusicGen.route),
    SectionItem("Voice Creator", Icons.Filled.Mic, listOf(CyanAccent, BlueAccent), Screen.AIVoiceCreator.route),
    SectionItem("QR Scanner", Icons.Filled.QrCodeScanner, listOf(GreenAccent, Color(0xFF065F46)), Screen.QRScanner.route),
    SectionItem("QR Generator", Icons.Filled.QrCode, listOf(GreenAccent, CyanAccent), Screen.QRGenerator.route),
    SectionItem("File Manager", Icons.Filled.Folder, listOf(BlueAccent, Color(0xFF1E3A8A)), Screen.FileManager.route),
    SectionItem("Web Search", Icons.Filled.Language, listOf(Color(0xFF0C1445), BlueAccent), Screen.WebsiteSearch.route),
    SectionItem("Bookmarks", Icons.Filled.Bookmark, listOf(GoldAccent, OrangeAccent), Screen.Bookmarks.route),
    SectionItem("Arena AI", Icons.Filled.AutoAwesome, listOf(PurpleNeon, Color(0xFF5B21B6)), Screen.ArenaAI.route),
    SectionItem("Shopping", Icons.Filled.ShoppingBag, listOf(GoldAccent, PurpleNeon), Screen.Shopping.route),
    SectionItem("Productivity", Icons.Filled.Work, listOf(PurpleNeon, CyanAccent), Screen.Productivity.route),
    SectionItem("Translator", Icons.Filled.Translate, listOf(BlueAccent, CyanAccent), Screen.Translator.route),
    SectionItem("PDF Reader", Icons.Filled.PictureAsPdf, listOf(Color(0xFF78350F), GoldAccent), Screen.PDFReader.route),
    SectionItem("News Hub", Icons.Filled.Newspaper, listOf(BlueAccent, Color(0xFF1E40AF)), Screen.NewsHub.route),
    SectionItem("Media Gallery", Icons.Filled.PhotoLibrary, listOf(GreenAccent, CyanAccent), Screen.MediaGallery.route),
    SectionItem("Settings", Icons.Filled.Settings, listOf(SurfaceLight, PurpleNeon), Screen.Settings.route)
)

@Composable
fun HomeScreen(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        SectionBackgrounds.HomeBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(PurpleNeon, CyanAccent))),
                    contentAlignment = Alignment.Center
                ) { Text("AI", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("AI HUB", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Smart Super App", color = TextTertiary, fontSize = 10.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(PurpleNeon, PinkAccent))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Person, "Profile", tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AISearchBar(
                onSearch = { q -> navController.openInBrowser(resolveInput(q)) },
                onQRScan = { navController.navigate(Screen.QRScanner.route) }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                QuickActionButton("AI Chat", Icons.Filled.Chat, listOf(PurpleNeon, PurpleNeonDark)) {
                    navController.navigate(Screen.AIChat.route)
                }
                QuickActionButton("Translate", Icons.Filled.Translate, listOf(BlueAccent, CyanAccent)) {
                    navController.navigate(Screen.Translator.route)
                }
                QuickActionButton("Scan", Icons.Filled.QrCodeScanner, listOf(GreenAccent, Color(0xFF065F46))) {
                    navController.navigate(Screen.QRScanner.route)
                }
                QuickActionButton("Browse", Icons.Filled.Language, listOf(Color(0xFF0C1445), BlueAccent)) {
                    navController.navigate(Screen.Browser.route)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("All Sections", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            SimpleGrid(items = mainSections, columns = 4) { section, mod ->
                SectionCard(
                    title = section.title,
                    icon = section.icon,
                    gradientColors = section.gradientColors,
                    onClick = { navController.navigate(section.route) },
                    modifier = mod
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Trending AI Tools", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TrendingCard("ChatGPT", "AI Conversations", Color(0xFF10A37F), Modifier.weight(1f)) {
                    navController.navigate(Screen.AIChat.route)
                }
                TrendingCard("Gemini", "Google AI", BlueAccent, Modifier.weight(1f)) {
                    navController.navigate(Screen.AIChat.route)
                }
                TrendingCard("Claude", "Anthropic AI", OrangeAccent, Modifier.weight(1f)) {
                    navController.navigate(Screen.AIChat.route)
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun QuickActionButton(label: String, icon: ImageVector, colors: List<Color>, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick).padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.linearGradient(colors)),
            contentAlignment = Alignment.Center
        ) { Icon(icon, label, tint = Color.White, modifier = Modifier.size(26.dp)) }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, color = TextSecondary, fontSize = 11.sp)
    }
}

@Composable
fun TrendingCard(name: String, description: String, color: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    GlassCard(modifier = modifier, cornerRadius = 16, onClick = onClick) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.size(36.dp).clip(CircleShape).background(color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Filled.AutoAwesome, name, tint = color, modifier = Modifier.size(18.dp)) }
            Spacer(modifier = Modifier.height(8.dp))
            Text(name, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(description, color = TextTertiary, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}
