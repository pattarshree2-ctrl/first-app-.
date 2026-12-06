package com.aihub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.aihub.app.navigation.AppNavigation
import com.aihub.app.ui.theme.AIHubTheme
import com.aihub.app.ui.theme.DarkNavy

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIHubTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = DarkNavy) {
                    AppNavigation()
                }
            }
        }
    }
}
