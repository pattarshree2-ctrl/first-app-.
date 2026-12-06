package com.aihub.app.ui.screens

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Environment
import android.view.ViewGroup
import android.webkit.*
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import com.aihub.app.AIHubApplication
import com.aihub.app.data.database.entity.Bookmark
import com.aihub.app.data.database.entity.HistoryItem
import com.aihub.app.navigation.BrowserRequest
import com.aihub.app.navigation.Screen
import com.aihub.app.ui.components.GlassCard
import com.aihub.app.ui.components.toast
import com.aihub.app.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

private const val GOOGLE = "https://www.google.com"
private const val DESKTOP_UA =
    "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Safari/537.36"

data class BrowserTab(val id: Int, val title: String, val url: String)

/** Turns whatever the user typed into a URL or a Google search. */
fun resolveInput(raw: String): String {
    val t = raw.trim()
    return when {
        t.startsWith("http://") || t.startsWith("https://") -> t
        t.contains(".") && !t.contains(" ") -> "https://$t"
        else -> "https://www.google.com/search?q=" + Uri.encode(t)
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun BrowserScreen(navController: NavHostController) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()
    val db = remember { (context.applicationContext as AIHubApplication).database }

    // A URL handed over by another screen (Home search, Shopping, ...)
    val initialUrl = remember { BrowserRequest.pending.also { BrowserRequest.pending = null } }

    var url by remember { mutableStateOf(initialUrl ?: GOOGLE) }
    var displayedUrl by remember { mutableStateOf(initialUrl ?: "") }
    var pageTitle by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }
    var isDesktopMode by remember { mutableStateOf(false) }
    var isIncognito by remember { mutableStateOf(false) }
    var showBrowserHome by remember { mutableStateOf(initialUrl == null) }
    var webView by remember { mutableStateOf<WebView?>(null) }
    var tabs by remember { mutableStateOf(listOf(BrowserTab(1, initialUrl ?: "New Tab", initialUrl ?: GOOGLE))) }
    var activeTabId by remember { mutableStateOf(1) }

    fun navigateTo(target: String) {
        url = target
        displayedUrl = target
        if (showBrowserHome) showBrowserHome = false else webView?.loadUrl(target)
    }

    fun closeTab(id: Int) {
        val rest = tabs.filter { it.id != id }
        if (rest.isEmpty()) {
            tabs = listOf(BrowserTab(1, "New Tab", GOOGLE))
            activeTabId = 1
            displayedUrl = ""
            showBrowserHome = true
        } else {
            tabs = rest
            if (id == activeTabId) {
                activeTabId = rest.first().id
                navigateTo(rest.first().url)
            }
        }
    }

    fun newTab() {
        val newId = (tabs.maxOfOrNull { it.id } ?: 0) + 1
        tabs = tabs + BrowserTab(newId, "New Tab", GOOGLE)
        activeTabId = newId
        displayedUrl = ""
        showBrowserHome = true
    }

    BackHandler(enabled = !showBrowserHome && canGoBack) { webView?.goBack() }

    Box(modifier = Modifier.fillMaxSize()) {
        SectionBackgrounds.BrowserBackground()

        Column(modifier = Modifier.fillMaxSize()) {
            Surface(color = DarkNavyDark.copy(alpha = 0.95f), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(8.dp)) {
                    // Tabs
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        LazyRow(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(tabs, key = { it.id }) { tab ->
                                val isActive = tab.id == activeTabId
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isActive) PurpleNeon.copy(alpha = 0.3f) else SurfaceDark,
                                    modifier = Modifier
                                        .widthIn(min = 110.dp, max = 170.dp)
                                        .clickable {
                                            activeTabId = tab.id
                                            navigateTo(tab.url)
                                        }
                                ) {
                                    Row(modifier = Modifier.padding(start = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            tab.title,
                                            color = if (isActive) TextPrimary else TextSecondary,
                                            fontSize = 12.sp,
                                            maxLines = 1,
                                            modifier = Modifier.weight(1f)
                                        )
                                        IconButton(onClick = { closeTab(tab.id) }, modifier = Modifier.size(28.dp)) {
                                            Icon(Icons.Filled.Close, "Close tab", tint = TextTertiary, modifier = Modifier.size(12.dp))
                                        }
                                    }
                                }
                            }
                        }
                        IconButton(onClick = { newTab() }, modifier = Modifier.size(32.dp)) {
                            Icon(Icons.Filled.Add, "New tab", tint = TextPrimary, modifier = Modifier.size(18.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // URL bar
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { webView?.goBack() }, enabled = canGoBack && !showBrowserHome, modifier = Modifier.size(32.dp)) {
                            Icon(Icons.Filled.ArrowBack, "Back", tint = if (canGoBack) TextPrimary else TextTertiary, modifier = Modifier.size(18.dp))
                        }
                        IconButton(onClick = { webView?.goForward() }, enabled = canGoForward && !showBrowserHome, modifier = Modifier.size(32.dp)) {
                            Icon(Icons.Filled.ArrowForward, "Forward", tint = if (canGoForward) TextPrimary else TextTertiary, modifier = Modifier.size(18.dp))
                        }

                        Surface(shape = RoundedCornerShape(12.dp), color = SurfaceDark, modifier = Modifier.weight(1f)) {
                            Row(modifier = Modifier.padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                                val secure = displayedUrl.startsWith("https")
                                Icon(
                                    if (secure) Icons.Filled.Lock else Icons.Filled.Info, "Security",
                                    tint = if (secure) GreenAccent else GoldAccent,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                TextField(
                                    value = displayedUrl,
                                    onValueChange = { displayedUrl = it },
                                    placeholder = { Text("Search or enter URL", color = TextTertiary, fontSize = 12.sp) },
                                    colors = TextFieldDefaults.colors(
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        focusedContainerColor = Color.Transparent,
                                        unfocusedContainerColor = Color.Transparent,
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent,
                                        cursorColor = PurpleNeon
                                    ),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Go),
                                    keyboardActions = KeyboardActions(onGo = {
                                        if (displayedUrl.isNotBlank()) navigateTo(resolveInput(displayedUrl))
                                        focusManager.clearFocus()
                                    }),
                                    textStyle = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        IconButton(onClick = { webView?.reload() }, modifier = Modifier.size(32.dp)) {
                            if (isLoading) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), color = PurpleNeon, strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Filled.Refresh, "Refresh", tint = TextPrimary, modifier = Modifier.size(18.dp))
                            }
                        }
                        IconButton(onClick = { showBrowserHome = true; displayedUrl = "" }, modifier = Modifier.size(32.dp)) {
                            Icon(Icons.Filled.Home, "Home", tint = TextPrimary, modifier = Modifier.size(18.dp))
                        }
                        IconButton(onClick = { showMenu = !showMenu }, modifier = Modifier.size(32.dp)) {
                            Icon(Icons.Filled.MoreVert, "Menu", tint = TextPrimary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = showMenu,
                enter = fadeIn() + slideInVertically(),
                exit = fadeOut() + slideOutVertically()
            ) {
                Surface(
                    color = SurfaceDark.copy(alpha = 0.98f),
                    shape = RoundedCornerShape(12.dp),
                    shadowElevation = 16.dp,
                    modifier = Modifier.padding(12.dp)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        MenuItem(Icons.Filled.Add, "New Tab") { newTab(); showMenu = false }
                        MenuItem(Icons.Filled.VisibilityOff, if (isIncognito) "Incognito: ON" else "Incognito: OFF") {
                            isIncognito = !isIncognito
                            webView?.settings?.cacheMode = if (isIncognito) WebSettings.LOAD_NO_CACHE else WebSettings.LOAD_DEFAULT
                            if (isIncognito) CookieManager.getInstance().removeAllCookies(null)
                            showMenu = false
                        }
                        MenuItem(Icons.Filled.Bookmark, "Add Bookmark") {
                            if (!showBrowserHome && displayedUrl.startsWith("http")) {
                                val title = pageTitle.ifBlank { displayedUrl }
                                val link = displayedUrl
                                scope.launch(Dispatchers.IO) { db.bookmarkDao().insertBookmark(Bookmark(title = title, url = link)) }
                                toast(context, "Bookmark added")
                            }
                            showMenu = false
                        }
                        MenuItem(Icons.Filled.Bookmarks, "Open Bookmarks") {
                            navController.navigate(Screen.Bookmarks.route)
                            showMenu = false
                        }
                        MenuItem(Icons.Filled.Share, "Share") {
                            if (displayedUrl.startsWith("http")) {
                                val send = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, displayedUrl)
                                }
                                context.startActivity(Intent.createChooser(send, "Share link"))
                            }
                            showMenu = false
                        }
                        MenuItem(Icons.Filled.DesktopWindows, if (isDesktopMode) "Desktop Site: ON" else "Desktop Site: OFF") {
                            isDesktopMode = !isDesktopMode
                            webView?.settings?.userAgentString = if (isDesktopMode) DESKTOP_UA else null
                            webView?.reload()
                            showMenu = false
                        }
                        MenuItem(Icons.Filled.Download, "Downloads") {
                            context.startActivity(Intent(DownloadManager.ACTION_VIEW_DOWNLOADS))
                            showMenu = false
                        }
                        MenuItem(Icons.Filled.Settings, "Settings") {
                            navController.navigate(Screen.Settings.route)
                            showMenu = false
                        }
                    }
                }
            }

            Box(modifier = Modifier.weight(1f)) {
                if (showBrowserHome) {
                    BrowserHomeScreen(onOpenUrl = { navigateTo(it) })
                } else {
                    AndroidView(
                        factory = { ctx ->
                            WebView(ctx).apply {
                                layoutParams = ViewGroup.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT
                                )
                                settings.apply {
                                    javaScriptEnabled = true
                                    domStorageEnabled = true
                                    loadWithOverviewMode = true
                                    useWideViewPort = true
                                    setSupportZoom(true)
                                    builtInZoomControls = true
                                    displayZoomControls = false
                                    mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                                    allowFileAccess = false
                                    allowContentAccess = false
                                    cacheMode = if (isIncognito) WebSettings.LOAD_NO_CACHE else WebSettings.LOAD_DEFAULT
                                    if (isDesktopMode) userAgentString = DESKTOP_UA
                                }

                                setDownloadListener { dUrl, userAgent, disposition, mime, _ ->
                                    try {
                                        val req = DownloadManager.Request(Uri.parse(dUrl))
                                            .setMimeType(mime)
                                            .addRequestHeader("User-Agent", userAgent)
                                            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                                            .setDestinationInExternalPublicDir(
                                                Environment.DIRECTORY_DOWNLOADS,
                                                URLUtil.guessFileName(dUrl, disposition, mime)
                                            )
                                        (ctx.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager).enqueue(req)
                                        toast(ctx, "Download started")
                                    } catch (e: Exception) {
                                        toast(ctx, "Download failed")
                                    }
                                }

                                webViewClient = object : WebViewClient() {
                                    override fun onPageStarted(view: WebView?, u: String?, favicon: Bitmap?) {
                                        isLoading = true
                                        if (u != null) {
                                            displayedUrl = u
                                            url = u
                                        }
                                    }

                                    override fun onPageFinished(view: WebView?, u: String?) {
                                        isLoading = false
                                        pageTitle = view?.title ?: ""
                                        canGoBack = view?.canGoBack() ?: false
                                        canGoForward = view?.canGoForward() ?: false
                                        if (u != null && u.startsWith("http")) {
                                            displayedUrl = u
                                            val t = pageTitle.ifBlank { u }
                                            tabs = tabs.map { if (it.id == activeTabId) it.copy(title = t, url = u) else it }
                                            if (!isIncognito) {
                                                scope.launch(Dispatchers.IO) {
                                                    db.historyDao().insertHistoryItem(HistoryItem(title = t, url = u))
                                                }
                                            }
                                        }
                                    }

                                    override fun onReceivedError(
                                        view: WebView?,
                                        request: WebResourceRequest?,
                                        error: WebResourceError?
                                    ) {
                                        if (request?.isForMainFrame == true) {
                                            isLoading = false
                                            val html = "<html><body style='background:#0A0E27;color:#F1F5F9;font-family:sans-serif;" +
                                                "text-align:center;padding-top:30vh'><h2>Can't load this page</h2>" +
                                                "<p>Check your internet connection and try again.</p></body></html>"
                                            view?.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
                                        }
                                    }
                                }

                                webChromeClient = object : WebChromeClient() {
                                    override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                        isLoading = newProgress < 100
                                    }
                                }

                                webView = this
                                loadUrl(url)
                            }
                        },
                        onRelease = { it.destroy(); webView = null },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun MenuItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, label, tint = TextSecondary, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(label, color = TextPrimary, fontSize = 14.sp)
    }
}

@Composable
private fun BrowserHomeScreen(onOpenUrl: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("AI HUB Browser", color = PurpleNeonLight, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                var searchQuery by remember { mutableStateOf("") }
                Surface(shape = RoundedCornerShape(24.dp), color = SurfaceDark, modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Search, "Search", tint = TextTertiary, modifier = Modifier.size(20.dp))
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search Google...", color = TextTertiary) },
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = PurpleNeon
                            ),
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = {
                                if (searchQuery.isNotBlank()) onOpenUrl(resolveInput(searchQuery))
                            })
                        )
                        IconButton(onClick = { if (searchQuery.isNotBlank()) onOpenUrl(resolveInput(searchQuery)) }) {
                            Icon(Icons.Filled.ArrowForward, "Go", tint = PurpleNeon)
                        }
                    }
                }
            }
        }

        Text("Quick Access", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        val shortcuts = listOf(
            Triple("Google", "https://www.google.com", Color(0xFF4285F4)),
            Triple("YouTube", "https://www.youtube.com", Color(0xFFFF0000)),
            Triple("Wikipedia", "https://www.wikipedia.org", Color(0xFF3366CC)),
            Triple("Amazon", "https://www.amazon.in", Color(0xFFFF9900)),
            Triple("Flipkart", "https://www.flipkart.com", Color(0xFF2874F0)),
            Triple("Gmail", "https://mail.google.com", Color(0xFFEA4335)),
            Triple("ChatGPT", "https://chatgpt.com", Color(0xFF10A37F)),
            Triple("Gemini", "https://gemini.google.com", Color(0xFF4285F4))
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(shortcuts) { (name, link, color) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clip(RoundedCornerShape(12.dp)).clickable { onOpenUrl(link) }.padding(8.dp)
                ) {
                    Box(
                        modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(color.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) { Icon(Icons.Filled.Language, name, tint = color, modifier = Modifier.size(24.dp)) }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(name, color = TextSecondary, fontSize = 10.sp)
                }
            }
        }
    }
}
