package com.aihub.app.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

private val languages = listOf(
    "English" to "en", "ಕನ್ನಡ (Kannada)" to "kn", "हिन्दी (Hindi)" to "hi", "తెలుగు (Telugu)" to "te",
    "தமிழ் (Tamil)" to "ta", "മലയാളം (Malayalam)" to "ml", "मराठी (Marathi)" to "mr",
    "Español" to "es", "Français" to "fr", "Deutsch" to "de"
)

@Composable
fun TranslatorScreen(navController: NavHostController) {
    val context = LocalContext.current
    var text by remember { mutableStateOf("") }
    var source by remember { mutableStateOf(languages[0]) }
    var target by remember { mutableStateOf(languages[1]) }

    fun translateUrl(s: String, t: String, q: String = "") =
        "https://translate.google.com/?sl=$s&tl=$t" + if (q.isNotBlank()) "&text=" + Uri.encode(q) + "&op=translate" else ""

    @Composable
    fun LangPicker(current: Pair<String, String>, onPick: (Pair<String, String>) -> Unit, modifier: Modifier) {
        var open by remember { mutableStateOf(false) }
        Box(modifier = modifier) {
            OutlinedButton(onClick = { open = true }, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Text(current.first, color = TextPrimary, fontSize = 13.sp, maxLines = 1)
            }
            DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                languages.forEach { l -> DropdownMenuItem(text = { Text(l.first) }, onClick = { onPick(l); open = false }) }
            }
        }
    }

    ScreenPage({ SectionBackgrounds.TranslatorBackground() }) {
        ScreenHeader("Translator", "Translate with Google Translate", CyanLight) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                LangPicker(source, { source = it }, Modifier.weight(1f))
                IconButton(onClick = { val tmp = source; source = target; target = tmp }) {
                    Icon(Icons.Filled.SwapHoriz, "Swap", tint = CyanAccent)
                }
                LangPicker(target, { target = it }, Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Source Text", color = TextSecondary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(8.dp))
                StyledTextField(text, { text = it }, "Enter text to translate...", Modifier.height(130.dp), CyanAccent)
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { openUrl(context, translateUrl(source.second, target.second, text)) },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyanAccent),
                    enabled = text.isNotBlank()
                ) {
                    Icon(Icons.Filled.Translate, "Translate")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Translate", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        SectionTitle("Quick Translations")
        listOf("en" to "kn", "kn" to "en", "en" to "hi", "en" to "te").forEach { (s, t) ->
            val sn = languages.first { it.second == s }.first.substringBefore(" (")
            val tn = languages.first { it.second == t }.first.substringBefore(" (")
            LinkCard("$sn → $tn", "Open in Google Translate", Icons.Filled.Translate, CyanAccent) {
                openUrl(context, translateUrl(s, t))
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
