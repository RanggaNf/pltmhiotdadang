package com.aplikasidadang


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import com.aplikasidadang.ui.theme.ProteksiIotTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Setting this to false lets us handle insets manually
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            // Move this inside the Composable context
            val isDarkMode = isSystemInDarkTheme()
            var currentTheme by remember { mutableStateOf(isDarkMode) }

            ProteksiIotTheme(darkTheme = currentTheme) {
                // Apply insets to handle system bars properly
                val systemUiController = rememberSystemUiController()
                val useDarkIcons = !currentTheme

                SideEffect {
                    // Update the status bar color and icons
                    systemUiController.setSystemBarsColor(
                        color = Color.Transparent,
                        darkIcons = useDarkIcons
                    )
                }

                // Main container with proper padding for system bars
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colors.background)
                ) {
                    MainAppContent(
                        isDarkMode = currentTheme,
                        onThemeToggle = { currentTheme = it }
                    )
                }
            }
        }
    }
}