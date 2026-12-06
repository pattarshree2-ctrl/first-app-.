package com.aihub.app.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/** Renders PDF pages with the platform PdfRenderer (one page open at a time). */
private class PdfState(context: Context, uri: Uri) {
    private val pfd: ParcelFileDescriptor? = try {
        context.contentResolver.openFileDescriptor(uri, "r")
    } catch (e: Exception) { null }
    private val renderer: PdfRenderer? = try { pfd?.let { PdfRenderer(it) } } catch (e: Exception) { null }
    private val mutex = Mutex()
    @Volatile private var closed = false

    val pageCount: Int = renderer?.pageCount ?: 0

    suspend fun render(index: Int, width: Int): Bitmap? = mutex.withLock {
        withContext(Dispatchers.IO) {
            if (closed || renderer == null) return@withContext null
            try {
                val page = renderer.openPage(index)
                try {
                    val height = (width.toFloat() / page.width * page.height).toInt().coerceAtLeast(1)
                    val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                    bmp.eraseColor(AndroidColor.WHITE)
                    page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    bmp
                } finally {
                    page.close()
                }
            } catch (e: Exception) { null }
        }
    }

    fun close() {
        closed = true
        try { renderer?.close() } catch (_: Exception) {}
        try { pfd?.close() } catch (_: Exception) {}
    }
}

@Composable
fun PDFReaderScreen(navController: NavHostController) {
    var uri by remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { if (it != null) uri = it }

    Box(modifier = Modifier.fillMaxSize()) {
        SectionBackgrounds.PDFReaderBackground()
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            ScreenHeader("PDF Reader", "Read PDF documents", GoldLight) {
                if (uri != null) uri = null else navController.popBackStack()
            }

            val current = uri
            if (current == null) {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.PictureAsPdf, "PDF", tint = GoldAccent, modifier = Modifier.size(64.dp))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Open a PDF", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Select a PDF file to read it here", color = TextSecondary, fontSize = 13.sp, textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = { picker.launch(arrayOf("application/pdf")) },
                            colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.FolderOpen, "Browse")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Browse PDF Files", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            } else {
                PdfViewer(current)
            }
        }
    }
}

@Composable
private fun PdfViewer(uri: Uri) {
    val context = LocalContext.current
    val state = remember(uri) { PdfState(context, uri) }
    DisposableEffect(state) { onDispose { state.close() } }
    val widthPx = context.resources.displayMetrics.widthPixels

    if (state.pageCount == 0) {
        Text("Couldn't open this PDF (it may be protected or damaged).", color = RedLight, fontSize = 14.sp)
        return
    }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxSize()) {
        items((0 until state.pageCount).toList()) { index ->
            val bitmap by produceState<Bitmap?>(null, state, index) { value = state.render(index, widthPx) }
            val bmp = bitmap
            if (bmp != null) {
                Image(
                    bitmap = bmp.asImageBitmap(),
                    contentDescription = "Page ${index + 1}",
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                Box(modifier = Modifier.fillMaxWidth().height(400.dp).background(Color.White.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = GoldAccent)
                }
            }
        }
    }
}
