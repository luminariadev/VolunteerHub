package com.example.volunteerhub.ui.volunteer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.volunteerhub.model.Event
import com.example.volunteerhub.ui.theme.BluePrimary
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun VolunteerSearchScreen(navController: NavController) {
    val db = FirebaseFirestore.getInstance()
    val focusManager = LocalFocusManager.current

    var searchQuery by remember { mutableStateOf("") }
    var searchResults by remember { mutableStateOf(listOf<Event>()) }
    var isSearching by remember { mutableStateOf(false) }
    var hasSearched by remember { mutableStateOf(false) }

    val popularCategories = listOf("Pendidikan", "Lingkungan", "Kesehatan", "Sosial", "Bencana")

    fun performSearch(query: String) {
        if (query.isBlank()) return
        isSearching = true
        hasSearched = true
        db.collection("events")
            .whereEqualTo("category", query.trim())
            .get()
            .addOnSuccessListener { documents ->
                searchResults = documents.mapNotNull { doc ->
                    try {
                        doc.toObject(Event::class.java)?.copy(id = doc.id)
                    } catch (e: Exception) {
                        null
                    }
                }
                isSearching = false
            }
            .addOnFailureListener { isSearching = false }
    }

    Scaffold(
        topBar = {
            Surface(shadowElevation = 4.dp) {
                Column(
                    modifier = Modifier
                        .background(Color.White)
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    Text(
                        "Cari Event",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BluePrimary
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Cari kategori event...") },
                        leadingIcon = { Icon(Icons.Default.Search, null, tint = BluePrimary) },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = {
                                    searchQuery = ""
                                    hasSearched = false
                                    searchResults = emptyList()
                                }) {
                                    Icon(Icons.Default.Clear, null)
                                }
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = {
                            performSearch(searchQuery)
                            focusManager.clearFocus()
                        }),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BluePrimary,
                            focusedLabelColor = BluePrimary
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(paddingValues)
        ) {
            // TAMPILAN AWAL (SUGGESTION)
            if (!hasSearched) {
                item {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Mungkin kamu tertarik:",
                            modifier = Modifier.fillMaxWidth(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        // FIX: Menggunakan horizontal/verticalArrangement
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            popularCategories.forEach { cat ->
                                SuggestionChip(
                                    onClick = {
                                        searchQuery = cat
                                        performSearch(cat)
                                    },
                                    label = { Text(cat) },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        labelColor = BluePrimary
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(60.dp))
                        Icon(
                            imageVector = Icons.Default.VolunteerActivism,
                            contentDescription = null,
                            modifier = Modifier.size(100.dp),
                            tint = Color.LightGray.copy(alpha = 0.5f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Temukan peluang kebaikan di sini", color = Color.Gray)
                    }
                }
            }

            // LOADING STATE
            if (isSearching) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(bottom = 100.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = BluePrimary)
                    }
                }
            }

            // HASIL PENCARIAN
            if (hasSearched && !isSearching) {
                if (searchResults.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillParentMaxSize()
                                .padding(bottom = 100.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "Oops! Kategori '$searchQuery' tidak ditemukan.",
                                color = Color.Gray
                            )
                        }
                    }
                } else {
                    items(searchResults) { event ->
                        Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                            // Gunakan komponen card yang sudah Anda miliki
                            VolunteerEventCard(
                                event = event,
                                onClick = {
                                    navController.navigate("detail_event/${event.id}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}