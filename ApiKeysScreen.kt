package com.aihub.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*
import com.aihub.app.util.SecureKeyStore

private data class KeyField(val storeKey: String, val title: String, val desc: String)

private val keyFields = listOf(
    KeyField("gemini_key", "Gemini API Key", "Google AI - Gemini"),
    KeyField("openai_key", "OpenAI API Key", "ChatGPT / GPT / DALL-E"),
    KeyField("claude_key", "Claude API Key", "Anthropic Claude"),
    KeyField("image_key", "Image API Key", "Image generation service"),
    KeyField("video_key", "Video API Key", "Video generation service"),
    KeyField("music_key", "Music API Key", "Music generation service"),
    KeyField("voice_key", "Voice API Key", "Voice / TTS service")
)

@Composable
fun ApiKeysScreen(navController: NavHostController) {
    val context = LocalContext.current
    val values = remember {
        mutableStateMapOf<String, String>().apply {
            keyFields.forEach { put(it.storeKey, SecureKeyStore.get(context, it.storeKey)) }
        }
    }

    ScreenPage({ SectionBackgrounds.DefaultBackground() }) {
        ScreenHeader("API Keys", "Manage your AI service keys", TextTertiary) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Security, "Security", tint = GreenAccent, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    "Keys are encrypted with the Android Keystore and stay on this device. They are not used for generation in this version yet.",
                    color = TextSecondary, fontSize = 11.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        keyFields.forEach { f ->
            ApiKeyField(f.title, f.desc, values[f.storeKey] ?: "") { values[f.storeKey] = it }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                keyFields.forEach { SecureKeyStore.put(context, it.storeKey, values[it.storeKey] ?: "") }
                toast(context, "Keys saved securely")
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurpleNeon)
        ) {
            Icon(Icons.Filled.Save, "Save")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Save All Keys", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("How to get API keys", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                listOf(
                    "Gemini: ai.google.dev",
                    "OpenAI: platform.openai.com",
                    "Claude: console.anthropic.com"
                ).forEach { Text("•  $it", color = TextSecondary, fontSize = 12.sp, modifier = Modifier.padding(vertical = 2.dp)) }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun ApiKeyField(title: String, description: String, value: String, onChange: (String) -> Unit) {
    var visible by remember { mutableStateOf(false) }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Key, title, tint = GoldAccent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(title, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text(description, color = TextTertiary, fontSize = 11.sp)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Surface(shape = RoundedCornerShape(10.dp), color = SurfaceDark) {
                Row(modifier = Modifier.padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    TextField(
                        value = value,
                        onValueChange = onChange,
                        placeholder = { Text("Paste your API key here...", color = TextTertiary, fontSize = 13.sp) },
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = PurpleNeon
                        ),
                        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { visible = !visible }) {
                        Icon(if (visible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility, "Toggle", tint = TextTertiary, modifier = Modifier.size(18.dp))
                    }
                    if (value.isNotEmpty()) {
                        IconButton(onClick = { onChange("") }) {
                            Icon(Icons.Filled.Clear, "Clear", tint = RedAccent, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}
