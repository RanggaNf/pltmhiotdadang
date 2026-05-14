package com.aplikasidadang.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.lightColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
@Composable
fun ProteksiIotTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        // Tema gelap
        lightColors(
            primary = Color(0xFF8ECDFF),
            primaryVariant = Color(0xFF60A5E0),
            secondary = Color(0xFF5ED5C8),
            background = Color(0xFF121212),
            surface = Color(0xFF1E1E1E),
            onPrimary = Color(0xFF102C45),
            onSecondary = Color(0xFF003A35),
            onBackground = Color(0xFFF6F6F6),
            onSurface = Color(0xFFE0E0E0)
        )
    } else {
        // Tema terang
        lightColors(
            primary = Color(0xFF102C45),
            primaryVariant = Color(0xFF054A91),
            secondary = Color(0xFF5ED5C8),
            background = Color(0xFFF6F6F6),
            surface = Color(0xFFFFFFFF),
            onPrimary = Color.White,
            onSecondary = Color.White,
            onBackground = Color(0xFF121212),
            onSurface = Color(0xFF121212)
        )
    }

    androidx.compose.material.MaterialTheme(
        colors = colors,
        content = content
    )
}