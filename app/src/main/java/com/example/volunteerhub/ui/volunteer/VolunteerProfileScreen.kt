package com.example.volunteerhub.ui.volunteer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.volunteerhub.Screen
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VolunteerProfileScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("Memuat...") }
    var email by remember { mutableStateOf("Memuat...") }
    var profilePic by remember { mutableStateOf("") }
    var showLogoutDialog by remember { mutableStateOf(false) }

    // Fetch Data User
    LaunchedEffect(Unit) {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("users").document(userId).get()
                .addOnSuccessListener { doc ->
                    name = doc.getString("name") ?: "Relawan"
                    email = doc.getString("email") ?: ""
                    profilePic = doc.getString("profilePic") ?: ""
                }
        }
    }

    // 1. DIALOG KELUAR (Warna Selaras Logo)
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Konfirmasi Keluar", fontWeight = FontWeight.Bold, color = BluePrimary) },
            text = { Text("Apakah Anda yakin ingin keluar dari akun relawan?") },
            confirmButton = {
                Button(
                    onClick = {
                        auth.signOut()
                        navController.navigate(Screen.Splash.route) {
                            popUpTo(0) { inclusive = true }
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

    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC)) // Latar belakang abu-abu sangat muda
                .padding(padding)
        ) {
            // 2. HEADER SECTION (Rounded Blue Gradient)
            item {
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
                                    model = profilePic.ifEmpty { "https://ui-avatars.com/api/?name=$name&background=1976D2&color=fff" },
                                    contentDescription = "Foto Profil",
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
                        Text(name, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                        Text(email, fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f))
                    }
                }
            }

            // 3. MENU SECTION (Floating Card Style)
            item {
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
                                title = "Detail Profil",
                                icon = Icons.Default.Person,
                                iconBgColor = BluePrimary
                            ) {
                                navController.navigate("edit_profile")
                            }

                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF1F5F9))

                            ProfileMenuRow(
                                title = "Riwayat Event",
                                icon = Icons.Default.History,
                                iconBgColor = BluePrimary.copy(alpha = 0.8f)
                            ) {
                                navController.navigate("event_history")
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

                    Spacer(modifier = Modifier.height(40.dp))

                    Text(
                        "VolunteerHub v1.0.0",
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                }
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