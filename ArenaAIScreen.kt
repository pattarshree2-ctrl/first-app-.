package com.aihub.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

@Composable
fun ArenaAIScreen(navController: NavHostController) {
    val context = LocalContext.current
    ScreenPage({ SectionBackgrounds.ArenaBackground() }) {
        ScreenHeader("Arena AI", "Compare AI models side by side", PurpleNeonLight) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Filled.AutoAwesome, "Arena", tint = PurpleNeon, modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("AI Arena", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Compare answers from different AI models on LMArena.", color = TextSecondary, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = { openUrl(context, "https://lmarena.ai") },
                    colors = ButtonDefaults.buttonColors(containerColor = PurpleNeon),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Icon(Icons.Filled.OpenInNew, "Open")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Open AI Arena", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
