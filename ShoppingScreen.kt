package com.aihub.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.net.Uri
import androidx.navigation.NavHostController
import com.aihub.app.navigation.openInBrowser
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

data class ShoppingSite(val name: String, val url: String, val color: Color, val icon: ImageVector)

val shoppingSites = listOf(
    ShoppingSite("Amazon", "https://www.amazon.in", Color(0xFFFF9900), Icons.Filled.ShoppingCart),
    ShoppingSite("Flipkart", "https://www.flipkart.com", Color(0xFF2874F0), Icons.Filled.ShoppingBag),
    ShoppingSite("Meesho", "https://www.meesho.com", Color(0xFFF43397), Icons.Filled.LocalOffer),
    ShoppingSite("Myntra", "https://www.myntra.com", Color(0xFFFF3F6C), Icons.Filled.Checkroom),
    ShoppingSite("Ajio", "https://www.ajio.com", Color(0xFFFF0066), Icons.Filled.Storefront),
    ShoppingSite("Snapdeal", "https://www.snapdeal.com", Color(0xFFE42529), Icons.Filled.Store),
    ShoppingSite("Tata CLiQ", "https://www.tatacliq.com", Color(0xFFE42529), Icons.Filled.ShoppingBasket),
    ShoppingSite("Nykaa", "https://www.nykaa.com", Color(0xFFFC2779), Icons.Filled.Face)
)

@Composable
fun ShoppingScreen(navController: NavHostController) {
    var query by remember { mutableStateOf("") }

    ScreenPage({ SectionBackgrounds.ShoppingBackground() }) {
        Text("Shopping Mall", color = TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("All your favorite stores in one place", color = GoldLight, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(20.dp))

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Search, "Search", tint = TextTertiary)
                TextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search products on Amazon.in...", color = TextTertiary, fontSize = 14.sp) },
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = GoldAccent
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = {
                        if (query.isNotBlank()) navController.openInBrowser("https://www.amazon.in/s?k=" + Uri.encode(query.trim()))
                    }),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("Popular Stores", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(shoppingSites) { site ->
                GlassCard(modifier = Modifier.width(110.dp), onClick = { navController.openInBrowser(site.url) }) {
                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(site.color.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) { Icon(site.icon, site.name, tint = site.color, modifier = Modifier.size(24.dp)) }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            site.name, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center, maxLines = 1, overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Categories", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        val categories = listOf(
            "Electronics" to Icons.Filled.Devices,
            "Fashion" to Icons.Filled.Checkroom,
            "Home & Kitchen" to Icons.Filled.Home,
            "Beauty" to Icons.Filled.Face,
            "Sports" to Icons.Filled.Sports,
            "Books" to Icons.Filled.MenuBook
        )
        SimpleGrid(items = categories, columns = 3) { (name, icon), mod ->
            GlassCard(
                modifier = mod,
                onClick = { navController.openInBrowser("https://www.amazon.in/s?k=" + Uri.encode(name)) }
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(icon, name, tint = GoldAccent, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(name, color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center, maxLines = 1)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(GoldAccent.copy(alpha = 0.3f), PurpleNeon.copy(alpha = 0.3f))))
                    .padding(20.dp)
            ) {
                Text("Today's Deals", color = GoldLight, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Browse the latest offers on Amazon.in", color = TextSecondary, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { navController.openInBrowser("https://www.amazon.in/deals") },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                    shape = RoundedCornerShape(8.dp)
                ) { Text("Browse Deals", fontWeight = FontWeight.Bold) }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
