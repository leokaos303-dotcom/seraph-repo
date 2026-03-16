package com.kaoscorp.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.kaoscorp.navigation.ui.KaosNavigationApp
import com.kaoscorp.navigation.ui.theme.KaosNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KaosNavigationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    KaosNavigationApp(context = LocalContext.current)
                }
            }
        }
    }
}
