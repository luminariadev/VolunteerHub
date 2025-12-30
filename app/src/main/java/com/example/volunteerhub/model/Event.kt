package com.example.volunteerhub.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.Exclude // Gunakan Exclude milik Firebase

data class Event(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val capacity: Int = 0,
    val registered_count: Int = 0,
    val status: String = "published",
    val organizerId: String = "",
    val category: String = "",
    val location: Location? = null,
    val date_start: Timestamp? = null,
    val created_at: Timestamp? = null,
    val posterUrl: String = "",
    val documentUrl: String = "",
    val date: String = "",

    // Gunakan @get:Exclude agar Firebase mengabaikan field ini saat fetch
    @get:Exclude
    var isJoined: Boolean = false,

    @get:Exclude
    var participantStatus: String? = null
)