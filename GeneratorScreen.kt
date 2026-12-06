package com.aihub.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.navigation.Screen
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

data class ExternalService(val name: String, val desc: String, val url: String)

/**
 * Shared layout for the Image / Video / Music generator screens.
 * Generation itself needs a provider API, which is not bundled — the screen says so honestly.
 */
@Composable
fun GeneratorScreen(
    navController: NavHostController,
    background: @Composable () -> Unit,
    title: String,
    subtitle: String,
    subtitleColor: Color,
    promptLabel: String,
    placeholder: String,
    optionsLabel: String,
    options: List<String>,
    buttonLabel: String,
    buttonIcon: ImageVector,
    accent: Color,
    externalTitle: String,
    services: List<ExternalService>,
    serviceIcon: ImageVector
) {
    val context = LocalContext.current
    var prompt by remember { mutableStateOf("") }
    var option by remember { mutableStateOf<String?>(null) }
    var showNotice by remember { mutableStateOf(false) }

    ScreenPage(background) {
        ScreenHeader(title, subtitle, subtitleColor) { navController.popBackStack() }

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(promptLabel, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(12.dp))
                StyledTextField(prompt, { prompt = it }, placeholder, Modifier.height(120.dp), accent)
                Spacer(modifier = Modifier.height(16.dp))
                Text(optionsLabel, color = TextSecondary, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(8.dp))
                ChipRow(options, option) { option = it }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { showNotice = true },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    enabled = prompt.isNotBlank()
                ) {
                    Icon(buttonIcon, buttonLabel)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(buttonLabel, fontWeight = FontWeight.Bold)
                }
            }
        }

        if (showNotice) {
            Spacer(modifier = Modifier.height(16.dp))
            ApiNotice(
                "Generation needs an AI provider integration that isn't built into this version yet. " +
                    "Use one of the services below in the meantime."
            ) { navController.navigate(Screen.ApiKeys.route) }
        }

        Spacer(modifier = Modifier.height(20.dp))
        SectionTitle(externalTitle)
        services.forEach { LinkCard(it.name, it.desc, serviceIcon, accent) { openUrl(context, it.url) } }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
