package com.aihub.app.util

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/** API keys are stored encrypted (AES-256) using the Android Keystore. */
object SecureKeyStore {
    private fun prefs(context: Context) = EncryptedSharedPreferences.create(
        context.applicationContext,
        "aihub_secure_keys",
        MasterKey.Builder(context.applicationContext)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun get(context: Context, key: String): String = prefs(context).getString(key, "") ?: ""

    fun put(context: Context, key: String, value: String) {
        prefs(context).edit().apply {
            if (value.isBlank()) remove(key) else putString(key, value.trim())
        }.apply()
    }
}
