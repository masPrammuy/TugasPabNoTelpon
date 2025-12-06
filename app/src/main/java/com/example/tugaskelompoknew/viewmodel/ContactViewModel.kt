package com.example.tugaskelompoknew.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.tugaskelompoknew.data.Contact
import com.example.tugaskelompoknew.repository.ContactRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Data Class untuk merepresentasikan State UI
data class ContactListState(
    val contacts: List<Contact> = emptyList()
)

class ContactViewModel(private val repository: ContactRepository) : ViewModel() {

    // State list data
    val uiState: StateFlow<ContactListState> = repository.allContacts
        .map { contacts ->
            ContactListState(contacts = contacts)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000), // Agar reaktif
            initialValue = ContactListState()
        )

    // Fungsi untuk menambah data baru ke database
    fun addNewContact(name: String, phoneNumber: String, email: String?) {
        // Meluncurkan coroutine di ViewModelScope
        viewModelScope.launch {
            val newContact = Contact(name = name, phoneNumber = phoneNumber, email = email)
            repository.insert(newContact) // Memanggil fungsi repository
        }
    }
}

// Factory untuk membuat instance ViewModel dengan parameter Repository
class ContactViewModelFactory(private val repository: ContactRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ContactViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}