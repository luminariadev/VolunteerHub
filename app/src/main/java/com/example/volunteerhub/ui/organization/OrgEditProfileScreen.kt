package com.example.volunteerhub.ui.organization

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.volunteerhub.ui.theme.BluePrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrgEditProfileScreen(navController: NavController) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // State untuk Form (Nantinya dihubungkan ke Firestore)
    var orgName by remember { mutableStateOf("Yayasan Peduli Sesama") }
    var orgLocation by remember { mutableStateOf("Bandung, Indonesia") }
    var orgDescription by remember { mutableStateOf("Fokus pada bantuan pendidikan anak jalanan di wilayah perkotaan.") }
    var orgEmail by remember { mutableStateOf("contact@pedulisesama.org") }
    var orgWebsite by remember { mutableStateOf("www.pedulisesama.org") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Informasi Organisasi",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF1E293B)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8FAFC)) // Background abu-abu muda bersih
                .verticalScroll(scrollState)
                .padding(24.dp)
        ) {
            // SEKSI 1: PROFIL PUBLIK
            Text(
                "Profil Publik",
                fontWeight = FontWeight.ExtraBold,
                color = BluePrimary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Nama Organisasi
            OutlinedTextField(
                value = orgName,
                onValueChange = { orgName = it },
                label = { Text("Nama Organisasi") },
                leadingIcon = { Icon(Icons.Default.Business, null, tint = BluePrimary) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = Color(0xFFE2E8F0)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Lokasi Pusat
            OutlinedTextField(
                value = orgLocation,
                onValueChange = { orgLocation = it },
                label = { Text("Lokasi Pusat") },
                leadingIcon = { Icon(Icons.Default.Place, null, tint = BluePrimary) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Deskripsi Organisasi
            OutlinedTextField(
                value = orgDescription,
                onValueChange = { orgDescription = it },
                label = { Text("Tentang Organisasi") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                shape = RoundedCornerShape(12.dp),
                maxLines = 5
            )

            Spacer(modifier = Modifier.height(32.dp))

            // SEKSI 2: KONTAK & TAUTAN
            Text(
                "Kontak & Tautan",
                fontWeight = FontWeight.ExtraBold,
                color = BluePrimary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Email Organisasi
            OutlinedTextField(
                value = orgEmail,
                onValueChange = { orgEmail = it },
                label = { Text("Email Kontak") },
                leadingIcon = { Icon(Icons.Default.Email, null, tint = BluePrimary) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Website/Social Media
            OutlinedTextField(
                value = orgWebsite,
                onValueChange = { orgWebsite = it },
                label = { Text("Website / Instagram") },
                leadingIcon = { Icon(Icons.Default.Language, null, tint = BluePrimary) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // TOMBOL SIMPAN
            Button(
                onClick = {
                    // Logic Update ke Firebase diletakkan di sini nantinya
                    Toast.makeText(context, "Data Organisasi Diperbarui!", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    "Simpan Perubahan",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}