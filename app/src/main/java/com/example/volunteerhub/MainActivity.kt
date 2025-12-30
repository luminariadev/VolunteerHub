package com.example.volunteerhub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.volunteerhub.ui.NavGraph
import com.example.volunteerhub.ui.theme.VolunteerHubTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VolunteerHubTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Inisialisasi satu NavController untuk seluruh aplikasi
                    val navController = rememberNavController()

                    // Memanggil NavGraph yang berisi daftar rute
                    NavGraph(navController = navController)
                }
            }
        }
    }
}