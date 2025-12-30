package com.example.volunteerhub.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.volunteerhub.R
import com.example.volunteerhub.Screen
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    // Efek Samping: Jalan sekali saat layar muncul
    LaunchedEffect(Unit) {
        delay(3000) // Tahan selama 3 detik (3000 ms)

        // Cek apakah user sudah pernah login sebelumnya?
        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser != null) {
            // Kalau sudah login, langsung lempar ke Dashboard/Role Selection
            // (Untuk sekarang kita arahkan ke RoleSelection dulu)
            navController.navigate(Screen.RoleSelection.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        } else {
            // Kalau belum login, lempar ke Login
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        }
    }

    // TAMPILAN SPLASH
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White), // Latar putih bersih
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Logo Besar
            Image(
                painter = painterResource(id = R.drawable.logo_), // Pastikan nama file logo benar
                contentDescription = "Logo",
                modifier = Modifier.size(150.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Nama Aplikasi
            Text(
                text = "VolunteerHub",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2) // Warna Biru Utama
            )
        }
    }
}