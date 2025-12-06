package com.example.tugaskelompoknew.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contact_table")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String, // Field 1
    val phoneNumber: String, // Field 2
    val email: String? = null // Field 3 (Opsional, untuk memenuhi min 3 field)
)