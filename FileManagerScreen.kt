package com.aihub.app.ui.screens

import android.app.DownloadManager
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

private data class FileAction(val title: String, val desc: String, val icon: ImageVector, val run: () -> Unit)

@Composable
fun FileManagerScreen(navController: NavHostController) {
    val context = LocalContext.current
    var selected by remember { mutableStateOf<List<Uri>>(emptyList()) }

    val filePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { selected = it }
    val contentPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetMultipleContents()) { selected = it }

    val actions = listOf(
        FileAction("Pick Files", "Select any file type", Icons.Filled.Folder) { filePicker.launch(arrayOf("*/*")) },
        FileAction("Select Images", "Choose photos from gallery", Icons.Filled.Image) { contentPicker.launch("image/*") },
        FileAction("Select Videos", "Choose videos from gallery", Icons.Filled.VideoLibrary) { contentPicker.launch("video/*") },
        FileAction("Downloads", "View downloaded files", Icons.Filled.Download) {
            context.startActivity(Intent(DownloadManager.ACTION_VIEW_DOWNLOADS))
        },
        FileAction("Share Selected", "Send selected files via any app", Icons.Filled.Share) {
            if (selected.isEmpty()) {
                toast(context, "Select files first")
            } else {
                val send = Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                    type = "*/*"
                    putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(selected))
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                context.startActivity(Intent.createChooser(send, "Share files"))
            }
        }
    )

    ScreenPage({ SectionBackgrounds.FileManagerBackground() }) {
        ScreenHeader("File Manager", "Send & receive files", BlueLight) { navController.popBackStack() }

        actions.forEach { LinkCard(it.title, it.desc, it.icon, BlueAccent, ChevronIcon, it.run) }

        if (selected.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("${selected.size} file(s) selected", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    selected.take(5).forEach { Text(it.lastPathSegment ?: it.toString(), color = TextTertiary, fontSize = 11.sp, maxLines = 1) }
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
