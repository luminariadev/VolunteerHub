package com.example.volunteerhub.ui.organization

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.volunteerhub.Screen
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrgProfileScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val context = LocalContext.current
    var showLogoutDialog by remember { mutableStateOf(false) }

    // 1. DIALOG KELUAR (Warna Selaras Logo)
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Konfirmasi Keluar", fontWeight = FontWeight.Bold, color = BluePrimary) },
            text = { Text("Apakah Anda yakin ingin keluar dari akun organisasi?") },
            confirmButton = {
                Button(
                    onClick = {
                        auth.signOut()
                        // FIX: Navigasi ke Splash agar user harus pilih role lagi
                        // popUpTo(0) memastikan semua layar dashboard dihapus dari memori
                        navController.navigate(Screen.Splash.route) {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                        showLogoutDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                ) { Text("Ya, Keluar", color = Color.White) }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Batal", color = Color.Gray)
                }
            },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White
        )
    }

    Scaffold(
        bottomBar = { OrgBottomNavigation(navController, "Profil") }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8FAFC))
        ) {
            // 2. HEADER SECTION (Biru Gradient Logo)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(BluePrimary, BluePrimary.copy(alpha = 0.7f))
                        ),
                        shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(contentAlignment = Alignment.BottomEnd) {
                        Surface(
                            modifier = Modifier.size(110.dp),
                            shape = CircleShape,
                            color = Color.White,
                            shadowElevation = 8.dp
                        ) {
                            AsyncImage(
                                model = "https://via.placeholder.com/150",
                                contentDescription = "Logo Organisasi",
                                modifier = Modifier.padding(4.dp).clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Surface(
                            modifier = Modifier.size(34.dp).offset(x = (-4).dp, y = (-4).dp),
                            shape = CircleShape,
                            color = Color.White,
                            shadowElevation = 4.dp
                        ) {
                            Icon(
                                Icons.Default.CameraAlt,
                                null,
                                tint = BluePrimary,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Yayasan Peduli Sesama", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Text("Bandung, Indonesia", fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f))
                }
            }

            // 3. MENU SECTION
            Column(
                modifier = Modifier.padding(horizontal = 24.dp).offset(y = (-30).dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        ProfileMenuRow(
                            title = "Informasi Organisasi",
                            icon = Icons.Default.Business,
                            iconBgColor = BluePrimary
                        ) {
                            navController.navigate("edit_organisasi")
                        }

                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF1F5F9))

                        ProfileMenuRow(
                            title = "Riwayat Event",
                            icon = Icons.Default.History,
                            iconBgColor = BluePrimary.copy(alpha = 0.8f)
                        ) {
                            navController.navigate("event_saya")
                        }

                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF1F5F9))

                        ProfileMenuRow(
                            title = "Pengaturan Akun",
                            icon = Icons.Default.Settings,
                            iconBgColor = BluePrimary.copy(alpha = 0.6f)
                        ) {
                            navController.navigate("settings_akun")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // 4. LOGOUT BUTTON
                Button(
                    onClick = { showLogoutDialog = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BluePrimary.copy(alpha = 0.1f),
                        contentColor = BluePrimary
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = null
                ) {
                    Icon(Icons.Default.Logout, null, tint = BluePrimary)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Keluar dari Akun", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    "VolunteerHub v1.0.0",
                    modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 24.dp),
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}


@Composable
fun ProfileMenuRow(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBgColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        color = Color.Transparent,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBgColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = iconBgColor, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, modifier = Modifier.weight(1f), fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Color(0xFF334155))
            Icon(Icons.Default.ChevronRight, null, tint = Color.LightGray)
        }
    }
}