package com.example.volunteerhub.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Menggunakan variabel warna baru dari Color.kt
private val DarkColorScheme = darkColorScheme(
    primary = BluePastel,       // Biru lembut untuk mode gelap
    secondary = BlueGreyPastel,
    tertiary = CyanPastel
)

private val LightColorScheme = lightColorScheme(
    primary = BluePrimary,      // Biru Logo Utama (0xFF1976D2)
    secondary = BlueSecondary,
    tertiary = BlueTertiary

    /* Kalau mau background putih tulang yang bersih, bisa uncomment ini:
    background = WhiteGhost,
    surface = WhiteGhost,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = BlackText,
    onSurface = BlackText,
    */
)

@Composable
fun VolunteerHubTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // PENTING: Set 'false' agar warna aplikasi KONSISTEN BIRU (tidak ikut warna wallpaper HP user)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // --- TAMBAHAN KODE RAPI ---
    // Kode ini membuat Status Bar (Jam/Baterai di atas) ikut berwarna Biru
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Warnai status bar sesuai warna Primary (Biru)
            window.statusBarColor = colorScheme.primary.toArgb()
            // Atur warna ikon jam/baterai (Putih jika gelap, Hitam jika terang)
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}