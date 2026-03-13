package com.sandeep.geminiapitesting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import com.sandeep.geminiapitesting.ui.chat.MainScreen
import com.sandeep.geminiapitesting.ui.theme.GeminiAPITestingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge()
        setContent {
            GeminiAPITestingTheme {
                MainScreen()
            }
        }
    }
}
