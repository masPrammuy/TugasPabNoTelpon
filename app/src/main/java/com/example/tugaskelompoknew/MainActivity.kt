package com.example.tugaskelompoknew


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface

import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugaskelompoknew.data.ContactDatabase
import com.example.tugaskelompoknew.repository.ContactRepository
import com.example.tugaskelompoknew.uii.ContactScreen // Ganti uii menjadi ui, sesuai struktur folder
import com.example.tugaskelompoknew.ui.theme.TugasKelompokNewTheme // Menggunakan nama kelas 'Theme' dari paket 'ui.theme'
import com.example.tugaskelompoknew.viewmodel.ContactViewModel
import com.example.tugaskelompoknew.viewmodel.ContactViewModelFactory

class MainActivity : ComponentActivity() {

    // Inisialisasi Database dan Repository (Dibuat di level Activity)
    private val database by lazy { ContactDatabase.getDatabase(this) }
    private val repository by lazy { ContactRepository(database.contactDao()) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TugasKelompokNewTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Mendapatkan instance ViewModel menggunakan Factory
                    val viewModel: ContactViewModel = viewModel(
                        factory = ContactViewModelFactory(repository)
                    )

                    // Memanggil Composable utama
                    ContactScreen(viewModel = viewModel)
                }
            }
        }
    }
}

