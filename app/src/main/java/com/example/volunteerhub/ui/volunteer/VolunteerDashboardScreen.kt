package com.example.volunteerhub.ui.volunteer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.volunteerhub.Screen // Wajib di-import agar Screen tidak merah
import com.example.volunteerhub.model.Event
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun VolunteerDashboardScreen(navController: NavController) {
    val db = FirebaseFirestore.getInstance()
    val auth = FirebaseAuth.getInstance()

    // State untuk data dinamis
    var userName by remember { mutableStateOf("Relawan") }
    var eventList by remember { mutableStateOf(listOf<Event>()) }
    var isLoading by remember { mutableStateOf(true) }

    // Fetch Data dari Firestore
    LaunchedEffect(Unit) {
        val userId = auth.currentUser?.uid ?: ""

        // 1. Ambil Nama Pengguna
        if (userId.isNotEmpty()) {
            db.collection("users").document(userId).get()
                .addOnSuccessListener { document ->
                    userName = document.getString("name") ?: "Relawan"
                }
        }

        // 2. Ambil List Event (Safe Method tanpa orderBy untuk cegah crash)
        db.collection("events")
            .addSnapshotListener { value, error ->
                if (error != null) {
                    isLoading = false
                    return@addSnapshotListener
                }

                if (value != null) {
                    eventList = value.documents.mapNotNull { doc ->
                        try {
                            doc.toObject(Event::class.java)?.copy(id = doc.id)
                        } catch (e: Exception) {
                            null
                        }
                    }
                }
                isLoading = false
            }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Beranda") },
                    selected = true,
                    onClick = { /* Sudah di Beranda */ }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Search, null) },
                    label = { Text("Cari") },
                    selected = false,
                    // Menggunakan rute dari Screen agar aman
                    onClick = { navController.navigate(Screen.VolunteerSearch.route) }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Akun") },
                    selected = false,
                    onClick = { navController.navigate(Screen.VolunteerProfile.route) }
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
        ) {
            // HEADER SECTION
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Selamat Datang,", fontSize = 14.sp, color = Color.Gray)
                        Text("Halo, $userName! 👋", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                    }
                    IconButton(
                        onClick = { /* Notifikasi */ },
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White, CircleShape)
                    ) {
                        Icon(Icons.Outlined.Notifications, null, tint = BluePrimary)
                    }
                }
            }

            // BANNER PROMO
            item {
                Spacer(modifier = Modifier.height(20.dp))
                Card(
                    modifier = Modifier.fillMaxWidth().height(140.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = BluePrimary)
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Ayo Beraksi!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("Temukan event sosial di sekitarmu.", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        }
                        Icon(
                            Icons.Default.VolunteerActivism,
                            null,
                            tint = Color.White.copy(alpha = 0.3f),
                            modifier = Modifier.size(80.dp)
                        )
                    }
                }
            }

            // KATEGORI SECTION
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text("Kategori Utama", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))

                val categories = listOf("Semua", "Pendidikan", "Lingkungan", "Kesehatan")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(categories) { category ->
                        CategoryChip(text = category, isSelected = category == "Semua")
                    }
                }
            }

            // REKOMENDASI SECTION
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text("Rekomendasi Untukmu", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (isLoading) {
                item {
                    Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = BluePrimary)
                    }
                }
            } else if (eventList.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("Belum ada event tersedia saat ini.", color = Color.Gray)
                    }
                }
            } else {
                items(eventList) { event ->
                    VolunteerEventCard(
                        event = event,
                        onClick = {
                            navController.navigate("detail_event/${event.id}")
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun CategoryChip(text: String, isSelected: Boolean) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) BluePrimary else Color.White,
        border = if (isSelected) null else androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun VolunteerEventCard(event: Event, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            AsyncImage(
                model = event.posterUrl.ifEmpty { "https://via.placeholder.com/300" },
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(150.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Surface(color = BluePrimary.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp)) {
                    Text(
                        event.category,
                        color = BluePrimary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    event.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Icon(Icons.Default.Place, null, modifier = Modifier.size(14.dp), tint = Color.Gray)
                    Text(
                        " ${event.location?.address ?: "Lokasi tidak set"}",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}