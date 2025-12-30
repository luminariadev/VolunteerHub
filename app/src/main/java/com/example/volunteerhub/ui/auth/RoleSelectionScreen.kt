package com.example.volunteerhub.ui.auth

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.volunteerhub.R
import com.example.volunteerhub.Screen
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// Warna background saat dipilih
val SelectedColor = Color(0xFFE3F2FD)

@Composable
fun RoleSelectionScreen(navController: NavController) {
    var selectedRole by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 1. LOGO & JUDUL
        Image(
            painter = painterResource(id = R.drawable.logo_vertikal),
            contentDescription = "Logo",
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Pilih Peran Anda",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = BluePrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Kami siap menghubungkan Anda dengan proyek yang tepat atau relawan terbaik.",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 2. KARTU PILIHAN
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RoleCardItem(
                title = "Organisasi",
                description = "Perlu merekrut panitia untuk event.",
                icon = Icons.Default.Apartment,
                isSelected = selectedRole == "organization",
                modifier = Modifier.weight(1f),
                onClick = { selectedRole = "organization" }
            )

            RoleCardItem(
                title = "Relawan",
                description = "Ingin ikut serta dalam event.",
                icon = Icons.Default.Person,
                isSelected = selectedRole == "volunteer",
                modifier = Modifier.weight(1f),
                onClick = { selectedRole = "volunteer" }
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // 3. TOMBOL LANJUTKAN
        Button(
            onClick = {
                if (selectedRole != null) {
                    isLoading = true
                    val userId = auth.currentUser?.uid

                    if (userId != null) {
                        db.collection("users").document(userId)
                            .update("role", selectedRole)
                            .addOnSuccessListener {
                                isLoading = false
                                showSuccessDialog = true
                            }
                            .addOnFailureListener {
                                isLoading = false
                                Toast.makeText(context, "Gagal simpan role", Toast.LENGTH_SHORT).show()
                            }
                    } else {
                        showSuccessDialog = true
                    }
                }
            },
            enabled = selectedRole != null && !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BluePrimary,
                disabledContainerColor = Color.LightGray
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
            } else {
                Text("Lanjutkan", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }

    // --- CUSTOM SUCCESS DIALOG ---
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { },
            icon = {
                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(60.dp))
            },
            title = {
                Text(
                    text = "Berhasil!",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            text = {
                val roleText = if (selectedRole == "volunteer") "Relawan" else "Organisasi"
                Text(
                    text = "Profil Anda sebagai $roleText telah disiapkan. Silahkan masuk ke dashboard.",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        val route = if (selectedRole == "volunteer") {
                            Screen.VolunteerDashboard.route
                        } else {
                            Screen.OrgDashboard.route
                        }
                        navController.navigate(route) {
                            popUpTo(Screen.RoleSelection.route) { inclusive = true }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Buka Dashboard", color = Color.White)
                }
            },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White
        )
    }
}

@Composable
fun RoleCardItem(
    title: String,
    description: String,
    icon: ImageVector,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(220.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) SelectedColor else Color.White
        ),
        border = if (isSelected) BorderStroke(2.dp, BluePrimary) else BorderStroke(1.dp, Color.LightGray),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 8.dp else 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) BluePrimary else Color.Gray,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) BluePrimary else Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}