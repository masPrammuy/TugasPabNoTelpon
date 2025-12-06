package com.example.tugaskelompoknew.uii

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tugaskelompoknew.data.Contact
import com.example.tugaskelompoknew.viewmodel.ContactViewModel
import androidx.compose.material3.ExperimentalMaterial3Api // Tambahkan ini


@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ContactScreen(
    viewModel: ContactViewModel
) {
    // 1. Mengamati state dari ViewModel
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Daftar Kontak Saya") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Form Input Sederhana
            ContactInputForm(
                onSaveContact = { name, phone ->
                    // Memanggil fungsi di ViewModel
                    viewModel.addNewContact(name, phone, null)
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Tampilan List Data
            ContactList(contacts = uiState.contacts)
        }
    }
}

// --- Komponen Form Input ---
@Composable
fun ContactInputForm(
    onSaveContact: (name: String, phone: String) -> Unit
) {
    var nameInput by remember { mutableStateOf("") }
    var phoneInput by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "Tambah Kontak Baru", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phoneInput,
            onValueChange = { phoneInput = it },
            label = { Text("Nomor Telepon") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (nameInput.isNotBlank() && phoneInput.isNotBlank()) {
                    onSaveContact(nameInput, phoneInput) // Menyimpan data
                    nameInput = "" // Reset form
                    phoneInput = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nameInput.isNotBlank() && phoneInput.isNotBlank()
        ) {
            Text("Simpan Kontak")
        }
    }
}


// --- Komponen List Data ---
@Composable
fun ContactList(contacts: List<Contact>) {
    LazyColumn(modifier = Modifier.fillMaxWidth()) {
        item {
            Text(
                text = "Daftar Kontak (${contacts.size})",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            HorizontalDivider()
        }

        items(contacts) { contact ->
            ContactListItem(contact = contact)
            HorizontalDivider()
        }
    }
}

// --- Komponen Item List ---
@Composable
fun ContactListItem(contact: Contact) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Aksi ketika di klik, opsional */ }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Phone,
            contentDescription = "Telepon",
            modifier = Modifier.size(40.dp).padding(end = 12.dp)
        )
        Column {
            Text(text = contact.name, style = MaterialTheme.typography.titleMedium)
            Text(text = contact.phoneNumber, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
        }
    }
}