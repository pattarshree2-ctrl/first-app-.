package com.aihub.app.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "aihub_settings")

/** Non-sensitive preferences only. API keys live in [com.aihub.app.util.SecureKeyStore]. */
class SettingsDataStore(private val context: Context) {
    private val languageKey = stringPreferencesKey("language")
    private val themeKey = booleanPreferencesKey("dark_theme")

    val language: Flow<String> = context.dataStore.data.map { it[languageKey] ?: "en" }
    val isDarkTheme: Flow<Boolean> = context.dataStore.data.map { it[themeKey] ?: true }

    suspend fun setLanguage(lang: String) = context.dataStore.edit { it[languageKey] = lang }
    suspend fun setDarkTheme(isDark: Boolean) = context.dataStore.edit { it[themeKey] = isDark }
}
