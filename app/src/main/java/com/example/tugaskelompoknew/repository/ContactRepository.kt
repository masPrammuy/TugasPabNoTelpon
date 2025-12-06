package com.example.tugaskelompoknew.repository

import com.example.tugaskelompoknew.data.Contact
import com.example.tugaskelompoknew.data.ContactDao
import kotlinx.coroutines.flow.Flow

// Repository menerima DAO sebagai parameter
class ContactRepository(private val contactDao: ContactDao) {

    // Fungsi untuk mengambil semua kontak dari DAO
    // Tidak perlu 'suspend' karena Flow sudah bersifat asynchronous
    val allContacts: Flow<List<Contact>> = contactDao.getAllContacts()

    // Fungsi untuk menambahkan kontak
    // Memanggil fungsi 'suspend' dari DAO
    suspend fun insert(contact: Contact) {
        contactDao.insert(contact)
    }
}