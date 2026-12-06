package com.aihub.app.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

data class SocialPlatform(
    val name: String,
    val webUrl: String,
    val appPackage: String,
    val color: Color,
    val icon: ImageVector
)

val socialPlatforms = listOf(
    SocialPlatform("Facebook", "https://m.facebook.com", "com.facebook.katana", Color(0xFF1877F2), Icons.Filled.Group),
    SocialPlatform("Instagram", "https://www.instagram.com", "com.instagram.android", Color(0xFFE4405F), Icons.Filled.CameraAlt),
    SocialPlatform("WhatsApp", "https://web.whatsapp.com", "com.whatsapp", Color(0xFF25D366), Icons.Filled.Chat),
    SocialPlatform("YouTube", "https://www.youtube.com", "com.google.android.youtube", Color(0xFFFF0000), Icons.Filled.PlayCircle),
    SocialPlatform("Telegram", "https://web.telegram.org", "org.telegram.messenger", Color(0xFF0088CC), Icons.Filled.Send),
    SocialPlatform("Snapchat", "https://www.snapchat.com", "com.snapchat.android", Color(0xFFFFFC00), Icons.Filled.Videocam),
    SocialPlatform("Pinterest", "https://www.pinterest.com", "com.pinterest", Color(0xFFBD081C), Icons.Filled.PushPin),
    SocialPlatform("X (Twitter)", "https://twitter.com", "com.twitter.android", Color.White, Icons.Filled.AlternateEmail),
    SocialPlatform("Threads", "https://www.threads.net", "com.instagram.barcelona", Color.White, Icons.Filled.Loop),
    SocialPlatform("Meta AI", "https://meta.ai", "", Color(0xFF0668E1), Icons.Filled.SmartToy)
)

private fun openPlatform(context: Context, p: SocialPlatform) {
    val appIntent = if (p.appPackage.isNotEmpty()) context.packageManager.getLaunchIntentForPackage(p.appPackage) else null
    if (appIntent != null) context.startActivity(appIntent) else openUrl(context, p.webUrl)
}

@Composable
fun SocialMediaScreen(navController: NavHostController) {
    val context = LocalContext.current

    ScreenPage({ SectionBackgrounds.SocialMediaBackground() }) {
        ScreenHeader("Social Media", "Connect with the world", PinkLight) { navController.popBackStack() }

        SimpleGrid(items = socialPlatforms, columns = 3, spacing = 12.dp) { platform, mod ->
            GlassCard(modifier = mod, onClick = { openPlatform(context, platform) }) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Brush.linearGradient(listOf(platform.color.copy(alpha = 0.3f), platform.color.copy(alpha = 0.1f)))),
                        contentAlignment = Alignment.Center
                    ) { Icon(platform.icon, platform.name, tint = platform.color, modifier = Modifier.size(26.dp)) }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        platform.name, color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Info, "Info", tint = CyanAccent, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Opens official apps or websites", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "We open the official app when installed, otherwise the official website. Logins are handled by the official service; this app never sees your passwords.",
                    color = TextSecondary, fontSize = 12.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
