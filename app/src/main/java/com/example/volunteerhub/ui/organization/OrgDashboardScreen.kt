package com.example.volunteerhub.ui.organization

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.volunteerhub.Screen
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrgDashboardScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()

    // Logika State untuk Analitik
    var totalEvents by remember { mutableIntStateOf(0) }
    var totalVolunteers by remember { mutableIntStateOf(0) }
    var isLoading by remember { mutableStateOf(true) }

    // Ambil data real-time untuk dashboard analitik
    LaunchedEffect(Unit) {
        val userId = auth.currentUser?.uid ?: ""
        db.collection("events")
            .whereEqualTo("organizerId", userId)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    totalEvents = snapshot.size()
                    totalVolunteers = snapshot.documents.sumOf {
                        (it.getLong("registered_count") ?: 0L).toInt()
                    }
                }
                isLoading = false
            }
    }

    Scaffold(
        // Navigasi Bawah Konsisten
        bottomBar = { OrgBottomNavigation(navController, "Beranda") },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.AddEvent.route) },
                containerColor = BluePrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) { Icon(Icons.Default.Add, "Terbitkan Event") }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8FAFC)) // Warna background soft
        ) {
            // 1. HEADER DENGAN SAPAAN RAMAH & GRADIENT LOGO
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(BluePrimary, BluePrimary.copy(alpha = 0.7f))
                        ),
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(24.dp)
            ) {
                Column(modifier = Modifier.align(Alignment.TopStart).padding(top = 16.dp)) {
                    Text(
                        "Selamat Pagi,",
                        fontSize = 16.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        "Admin VolunteerHub 👋",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Text(
                        "Mari lihat dampak positif yang Anda buat hari ini.",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }

            // 2. KARTU ANALITIK UTAMA (MELAYANG)
            Row(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .offset(y = (-40).dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatCard(
                    label = "Event Aktif",
                    value = totalEvents.toString(),
                    icon = Icons.Default.Assignment,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = "Total Relawan",
                    value = totalVolunteers.toString(),
                    icon = Icons.Default.People,
                    modifier = Modifier.weight(1f)
                )
            }

            // 3. BAGIAN MANAJEMEN CEPAT
            Column(modifier = Modifier.padding(horizontal = 24.dp).offset(y = (-20).dp)) {
                Text(
                    "Kelola Organisasi",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF1E293B)
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Shortcut ke Event Saya
                QuickActionCard(
                    title = "Manajemen Event Saya",
                    subtitle = "Edit, hapus, atau pantau detail relawan",
                    icon = Icons.AutoMirrored.Filled.ListAlt,
                    onClick = { navController.navigate("event_saya") }
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Shortcut ke Profile
                QuickActionCard(
                    title = "Profil Organisasi",
                    subtitle = "Perbarui informasi dan kredibilitas",
                    icon = Icons.Default.Business,
                    onClick = { navController.navigate(Screen.OrgProfile.route) }
                )
            }
        }
    }
}

// --- KOMPONEN UI PENDUKUNG ---

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Surface(
                color = BluePrimary.copy(alpha = 0.1f),
                shape = CircleShape,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(icon, null, tint = BluePrimary, modifier = Modifier.padding(10.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 28.sp, color = Color(0xFF0F172A))
            Text(label, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun QuickActionCard(title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = Color(0xFFF1F5F9),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.size(48.dp)
            ) {
                Icon(icon, null, tint = Color(0xFF64748B), modifier = Modifier.padding(12.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1E293B))
                Text(subtitle, fontSize = 12.sp, color = Color.Gray)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Color.LightGray)
        }
    }
}

@Composable
fun OrgBottomNavigation(navController: NavController, currentScreen: String) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentScreen == "Beranda",
            onClick = { if (currentScreen != "Beranda") navController.navigate(Screen.OrgDashboard.route) },
            icon = { Icon(Icons.Default.Dashboard, null) },
            label = { Text("Beranda") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = BluePrimary, selectedTextColor = BluePrimary)
        )
        NavigationBarItem(
            selected = currentScreen == "Event Saya",
            onClick = { if (currentScreen != "Event Saya") navController.navigate("event_saya") },
            icon = { Icon(Icons.AutoMirrored.Filled.ListAlt, null) },
            label = { Text("Event Saya") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = BluePrimary, selectedTextColor = BluePrimary)
        )
        NavigationBarItem(
            selected = currentScreen == "Profil",
            onClick = { if (currentScreen != "Profil") navController.navigate(Screen.OrgProfile.route) },
            icon = { Icon(Icons.Default.AccountCircle, null) },
            label = { Text("Profil") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = BluePrimary, selectedTextColor = BluePrimary)
        )
    }
}