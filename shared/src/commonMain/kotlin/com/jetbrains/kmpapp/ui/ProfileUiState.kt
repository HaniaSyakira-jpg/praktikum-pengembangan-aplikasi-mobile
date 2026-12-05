package com.jetbrains.kmpapp.ui

data class ProfileUiState(
    val nama: String = "Hania Syakira",
    val bio: String = "Informatics Engineering Student",
    val email: String = "hania.124140114@student.itera.ac.id",
    val telepon: String = "08227990xxxx",
    val lokasi: String = "Lampung, Indonesia",
    val isDarkMode: Boolean = false,
    val isEditing: Boolean = false
)