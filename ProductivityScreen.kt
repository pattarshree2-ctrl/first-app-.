package com.aihub.app.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.provider.AlarmClock
import android.provider.CalendarContract
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.height
import androidx.navigation.NavHostController
import com.aihub.app.ui.components.*
import com.aihub.app.ui.theme.*

@Composable
fun ProductivityScreen(navController: NavHostController) {
    val context = LocalContext.current

    fun launch(intent: Intent) {
        try { context.startActivity(intent) } catch (e: ActivityNotFoundException) { toast(context, "No app found on this device") }
    }

    ScreenPage({ SectionBackgrounds.ProductivityBackground() }) {
        ScreenHeader("Productivity Tools", "Opens your device apps", CyanLight) { navController.popBackStack() }

        LinkCard("Calculator", "Open the calculator app", Icons.Filled.Calculate, CyanAccent, ChevronIcon) {
            launch(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_CALCULATOR))
        }
        LinkCard("Calendar", "Open your calendar", Icons.Filled.CalendarMonth, CyanAccent, ChevronIcon) {
            launch(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_CALENDAR))
        }
        LinkCard("New Event", "Create a calendar event", Icons.Filled.Event, CyanAccent, ChevronIcon) {
            launch(Intent(Intent.ACTION_INSERT).setData(CalendarContract.Events.CONTENT_URI))
        }
        LinkCard("Timers", "Open timers", Icons.Filled.Timer, CyanAccent, ChevronIcon) {
            launch(Intent(AlarmClock.ACTION_SHOW_TIMERS))
        }
        LinkCard("Alarms", "Open alarms", Icons.Filled.Alarm, CyanAccent, ChevronIcon) {
            launch(Intent(AlarmClock.ACTION_SHOW_ALARMS))
        }

        androidx.compose.foundation.layout.Spacer(modifier = androidx.compose.ui.Modifier.height(16.dp))
        SectionTitle("Online productivity tools")
        listOf(
            Triple("Google Docs", "Document editing", "https://docs.google.com"),
            Triple("Google Sheets", "Spreadsheets", "https://sheets.google.com"),
            Triple("Notion", "All-in-one workspace", "https://www.notion.so"),
            Triple("Trello", "Project management", "https://trello.com")
        ).forEach { (name, desc, url) ->
            LinkCard(name, desc, Icons.Filled.Work, PurpleNeonLight) { openUrl(context, url) }
        }
    }
}

