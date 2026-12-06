package com.aihub.app.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.navigation.Screen
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

data class AIChatService(val name: String, val description: String, val url: String, val color: Color)

val aiChatServices = listOf(
    AIChatService("ChatGPT", "OpenAI's conversational AI", "https://chatgpt.com", Color(0xFF10A37F)),
    AIChatService("Gemini", "Google's multimodal AI", "https://gemini.google.com", BlueAccent),
    AIChatService("Claude", "Anthropic's AI assistant", "https://claude.ai", OrangeAccent),
    AIChatService("Flow AI", "Google Flow creative studio", "https://labs.google/fx/tools/flow", PinkAccent),
    AIChatService("Arena AI", "Compare multiple AI models", "https://lmarena.ai", PurpleNeon)
)

@Composable
fun AIChatScreen(navController: NavHostController) {
    val context = LocalContext.current
    var chatInput by remember { mutableStateOf("") }

    fun send() {
        if (chatInput.isNotBlank()) openUrl(context, "https://chatgpt.com/?q=" + Uri.encode(chatInput.trim()))
    }

    ScreenPage({ SectionBackgrounds.AIChatBackground() }) {
        ScreenHeader("AI Chat", "Chat with AI assistants", PurpleNeonLight) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Ask AI anything...", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Opens your question in ChatGPT", color = TextTertiary, fontSize = 11.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StyledTextField(
                        value = chatInput,
                        onValueChange = { chatInput = it },
                        placeholder = "Type your question...",
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    IconButton(onClick = { send() }) {
                        Icon(Icons.Filled.Send, "Send", tint = PurpleNeon, modifier = Modifier.size(22.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("AI Chat Services", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        aiChatServices.forEach { s ->
            LinkCard(s.name, s.description, Icons.Filled.AutoAwesome, s.color) { openUrl(context, s.url) }
        }

        Spacer(modifier = Modifier.height(20.dp))
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Key, "API Key", tint = GoldAccent, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("API keys", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text("Store your keys securely on this device", color = TextTertiary, fontSize = 11.sp)
                }
                TextButton(onClick = { navController.navigate(Screen.ApiKeys.route) }) {
                    Text("Manage", color = PurpleNeonLight)
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
