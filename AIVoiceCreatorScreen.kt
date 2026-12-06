package com.aihub.app.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

/** Real text-to-speech using the device's built-in Android TTS engine. */
@Composable
fun AIVoiceCreatorScreen(navController: NavHostController) {
    val context = LocalContext.current
    var text by remember { mutableStateOf("") }
    var voice by remember { mutableStateOf("Normal") }
    var ready by remember { mutableStateOf(false) }
    val holder = remember { arrayOfNulls<TextToSpeech>(1) }

    DisposableEffect(Unit) {
        holder[0] = TextToSpeech(context) { status -> ready = status == TextToSpeech.SUCCESS }
        onDispose {
            holder[0]?.stop()
            holder[0]?.shutdown()
        }
    }

    val pitches = mapOf("Deep" to 0.7f, "Normal" to 1.0f, "High" to 1.4f, "Robot" to 0.4f)

    ScreenPage({ SectionBackgrounds.VoiceBackground() }) {
        ScreenHeader("AI Voice Creator", "Text to speech", CyanLight) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Text to Speech", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text("Uses your device's built-in voice engine", color = TextTertiary, fontSize = 11.sp)
                Spacer(modifier = Modifier.height(12.dp))
                StyledTextField(text, { text = it }, "Enter text to convert to speech...", Modifier.height(120.dp), CyanAccent)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Voice", color = TextSecondary, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(8.dp))
                ChipRow(pitches.keys.toList(), voice) { voice = it }
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = {
                            holder[0]?.apply {
                                setPitch(pitches[voice] ?: 1f)
                                speak(text, TextToSpeech.QUEUE_FLUSH, null, "aihub_tts")
                            }
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CyanAccent),
                        enabled = ready && text.isNotBlank()
                    ) {
                        Icon(Icons.Filled.RecordVoiceOver, "Speak")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Speak", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = { holder[0]?.stop() },
                        modifier = Modifier.height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) { Icon(Icons.Filled.Stop, "Stop") }
                }
                if (!ready) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Starting voice engine…", color = TextTertiary, fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        SectionTitle("Studio-quality AI voices")
        listOf(
            ExternalService("ElevenLabs", "AI voice generation", "https://elevenlabs.io"),
            ExternalService("Murf AI", "AI voiceover", "https://murf.ai"),
            ExternalService("Speechify", "Text to speech", "https://speechify.com")
        ).forEach { LinkCard(it.name, it.desc, Icons.Filled.Mic, CyanLight) { openUrl(context, it.url) } }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
