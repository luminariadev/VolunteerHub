package com.example.volunteerhub.ui.organization

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.volunteerhub.Screen
import com.example.volunteerhub.model.Event
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrgEventSayaScreen(navController: NavController) {
    val db = FirebaseFirestore.getInstance()
    val auth = FirebaseAuth.getInstance()
    val currentOrgId = auth.currentUser?.uid ?: ""

    var myEvents by remember { mutableStateOf(listOf<Event>()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        db.collection("events")
            .whereEqualTo("organizerId", currentOrgId)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    isLoading = false
                    return@addSnapshotListener
                }
                if (value != null) {
                    myEvents = value.documents.mapNotNull { doc ->
                        try {
                            doc.toObject(Event::class.java)?.copy(id = doc.id)
                        } catch (e: Exception) { null }
                    }
                }
                isLoading = false
            }
    }

    Scaffold(
        floatingActionButton = {
            // Tombol Tambah yang menonjol agar tidak terasa kosong
            FloatingActionButton(
                onClick = { navController.navigate(Screen.AddEvent.route) },
                containerColor = BluePrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(modifier = Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Add, "Tambah Event")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Buat Event", fontWeight = FontWeight.Bold)
                }
            }
        },
        bottomBar = { OrgBottomNavigation(navController, "Event Saya") }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(padding)
        ) {
            // 1. HEADER GRADIENT RINGKAS (Agar layar tidak "botak" di atas)
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(BluePrimary, BluePrimary.copy(alpha = 0.8f))
                            ),
                            shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Column {
                        Text("Manajemen Event", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                        Text(
                            "${myEvents.size} Event yang telah Anda publikasikan",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // 2. KONTEN UTAMA
            item { Spacer(modifier = Modifier.height(16.dp)) }

            if (isLoading) {
                item {
                    Box(Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = BluePrimary)
                    }
                }
            } else if (myEvents.isEmpty()) {
                // 3. EMPTY STATE YANG ESTETIK
                item {
                    Column(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(horizontal = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Surface(
                            modifier = Modifier.size(120.dp),
                            shape = RoundedCornerShape(30.dp),
                            color = BluePrimary.copy(alpha = 0.1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.EventAvailable,
                                contentDescription = null,
                                modifier = Modifier.padding(24.dp),
                                tint = BluePrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            "Belum Ada Jejak Event",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Mulai buat perubahan dengan mengorganisir aksi sosial pertama Anda hari ini.",
                            color = Color.Gray,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // 4. DAFTAR EVENT DENGAN KARTU MODERN
                items(myEvents) { event ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        OrgEventCardItem(
                            event = event,
                            navController = navController
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(100.dp)) } // Space for FAB
            }
        }
    }
}