package com.example.volunteerhub.ui.theme

import androidx.compose.ui.graphics.Color

// --- PALET WARNA BARU (VolunteerHub Blue) ---
val BluePrimary = Color(0xFF1976D2)       // Biru Utama (Sesuai Logo)
val BlueSecondary = Color(0xFF1565C0)     // Biru lebih gelap (untuk variasi)
val BlueTertiary = Color(0xFF64B5F6)      // Biru muda (untuk aksen)

val WhiteGhost = Color(0xFFF5F5F5)        // Putih tulang (untuk background)
val BlackText = Color(0xFF333333)         // Hitam lembut (untuk teks)

// --- WARNA MODE GELAP (Dark Mode) ---
// Di mode gelap, kita pakai warna biru pastel agar tidak menyilaukan mata
val BluePastel = Color(0xFF90CAF9)
val BlueGreyPastel = Color(0xFFB0BEC5)
val CyanPastel = Color(0xFF80DEEA)

// --- MAPPING KE VARIABEL LAMA (PENTING!) ---
// Kita arahkan variabel "Purple" bawaan ke warna "Blue" kita.
// Tujuannya: Agar Theme.kt tidak error dan otomatis berubah jadi biru semua.

val Purple80 = BluePastel
val PurpleGrey80 = BlueGreyPastel
val Pink80 = CyanPastel

val Purple40 = BluePrimary       // <--- Ini yang bikin tombol jadi Biru Logo
val PurpleGrey40 = BlueSecondary
val Pink40 = BlueTertiary