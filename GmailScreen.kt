package com.aihub.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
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
fun GmailScreen(navController: NavHostController) {
    val context = LocalContext.current
    ScreenPage({ SectionBackgrounds.GmailBackground() }) {
        ScreenHeader("Gmail", "Your email hub", RedLight) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Filled.Email, "Gmail", tint = RedAccent, modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("Open Gmail", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Opens the official Gmail app, or Gmail on the web if the app isn't installed.", color = TextSecondary, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = {
                        val intent = context.packageManager.getLaunchIntentForPackage("com.google.android.gm")
                        if (intent != null) context.startActivity(intent) else openUrl(context, "https://mail.google.com")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RedAccent),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Email, "Open")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Open Gmail App", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { openUrl(context, "https://mail.google.com") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Language, "Web")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Open on Web")
                }
            }
        }
    }
}
