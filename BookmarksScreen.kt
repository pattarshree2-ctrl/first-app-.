package com.aihub.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aihub.app.AIHubApplication
import com.aihub.app.data.database.entity.Bookmark
import com.aihub.app.navigation.openInBrowser
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun BookmarksScreen(navController: NavHostController) {
    val context = LocalContext.current
    val dao = remember { (context.applicationContext as AIHubApplication).database.bookmarkDao() }
    val scope = rememberCoroutineScope()
    val bookmarks by dao.getAllBookmarks().collectAsState(initial = emptyList())
    var search by remember { mutableStateOf("") }
    var showAdd by remember { mutableStateOf(false) }

    val filtered = bookmarks.filter {
        it.title.contains(search, ignoreCase = true) || it.url.contains(search, ignoreCase = true)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        SectionBackgrounds.DefaultBackground()
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Filled.ArrowBack, "Back", tint = TextPrimary) }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Bookmarks", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("${bookmarks.size} saved", color = TextTertiary, fontSize = 12.sp)
                }
                IconButton(onClick = { showAdd = true }) { Icon(Icons.Filled.Add, "Add", tint = PurpleNeon) }
            }
            Spacer(modifier = Modifier.height(12.dp))
            StyledTextField(search, { search = it }, "Search bookmarks...", singleLine = true)
            Spacer(modifier = Modifier.height(12.dp))

            if (filtered.isEmpty()) {
                Text("No bookmarks yet. Add one with + or from the browser menu.", color = TextTertiary, fontSize = 13.sp)
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtered, key = { it.id }) { b ->
                    GlassCard(modifier = Modifier.fillMaxWidth(), onClick = { navController.openInBrowser(b.url) }) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Bookmark, b.title, tint = GoldAccent, modifier = Modifier.size(22.dp))
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(b.title, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                Text(b.url, color = TextTertiary, fontSize = 11.sp, maxLines = 1)
                                Text(b.category, color = PurpleNeonLight, fontSize = 10.sp)
                            }
                            IconButton(onClick = { scope.launch(Dispatchers.IO) { dao.deleteBookmarkById(b.id) } }) {
                                Icon(Icons.Filled.Delete, "Delete", tint = RedAccent, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAdd) {
        AddBookmarkDialog(
            onDismiss = { showAdd = false },
            onAdd = { title, url, category ->
                scope.launch(Dispatchers.IO) { dao.insertBookmark(Bookmark(title = title, url = url, category = category)) }
                showAdd = false
            }
        )
    }
}

@Composable
private fun AddBookmarkDialog(onDismiss: () -> Unit, onAdd: (String, String, String) -> Unit) {
    var title by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("General") }

    val colors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = TextPrimary,
        unfocusedTextColor = TextPrimary,
        focusedBorderColor = PurpleNeon,
        unfocusedBorderColor = Color.Gray,
        focusedLabelColor = PurpleNeon,
        unfocusedLabelColor = TextSecondary,
        cursorColor = PurpleNeon
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SurfaceDark,
        title = { Text("Add Bookmark", color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(title, { title = it }, label = { Text("Title") }, colors = colors, singleLine = true)
                OutlinedTextField(url, { url = it }, label = { Text("URL") }, colors = colors, singleLine = true)
                OutlinedTextField(category, { category = it }, label = { Text("Category") }, colors = colors, singleLine = true)
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank() && url.isNotBlank()) onAdd(title.trim(), resolveInput(url), category.ifBlank { "General" })
                },
                colors = ButtonDefaults.buttonColors(containerColor = PurpleNeon)
            ) { Text("Add") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel", color = TextSecondary) } }
    )
}
