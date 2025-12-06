package com.example.tugaskelompoknew.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    // 1. Fungsi untuk mengambil semua data (getAll())
    // Flow digunakan agar data yang diambil bersifat reaktif (langsung update di UI)
    @Query("SELECT * FROM contact_table ORDER BY name ASC")
    fun getAllContacts(): Flow<List<Contact>>

    // 2. Fungsi untuk menambah data (insert())
    // onConflict = Strategy.IGNORE: Jika terjadi konflik (misal: ID sama), data diabaikan
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(contact: Contact)
    // Menggunakan 'suspend' karena ini adalah operasi I/O yang berjalan secara asynchronous
}