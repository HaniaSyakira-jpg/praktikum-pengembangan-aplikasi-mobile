package com.jetbrains.kmpapp.ui

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class ProfileViewModel : ViewModel() {

    var uiState by mutableStateOf(ProfileUiState())
        private set

    fun ubahNama(nama: String) {
        uiState = uiState.copy(nama = nama)
    }

    fun ubahBio(bio: String) {
        uiState = uiState.copy(bio = bio)
    }

    fun ubahEmail(email: String) {
        uiState = uiState.copy(email = email)
    }

    fun ubahTelepon(telepon: String) {
        uiState = uiState.copy(telepon = telepon)
    }

    fun ubahLokasi(lokasi: String) {
        uiState = uiState.copy(lokasi = lokasi)
    }

    fun ubahMode() {
        uiState = uiState.copy(
            isDarkMode = !uiState.isDarkMode
        )
    }

    fun ubahEdit() {
        uiState = uiState.copy(
            isEditing = !uiState.isEditing
        )
    }
}