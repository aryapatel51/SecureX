package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "secure_notes")
data class SecureNote(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String, // Encrypted payload
    val iv: String,      // Base64 encoded Initialization Vector for realistic cryptographic security
    val createdAt: Long = System.currentTimeMillis()
)
