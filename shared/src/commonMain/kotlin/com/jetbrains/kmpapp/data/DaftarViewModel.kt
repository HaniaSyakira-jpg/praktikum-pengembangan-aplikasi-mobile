package com.jetbrains.kmpapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jetbrains.kmpapp.data.SumberLaporan
import com.jetbrains.kmpapp.data.pesanUntuk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DaftarViewModel(
    private val sumber: SumberLaporan
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)

    val uiState: StateFlow<DaftarUiState> = _uiState

    init {
        muatLaporan()
    }

    fun muatLaporan() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat

            try {
                val laporan = sumber.semua()

                _uiState.value = if (laporan.isEmpty()) {
                    DaftarUiState.Kosong
                } else {
                    DaftarUiState.Berhasil(laporan)
                }
            } catch (e: Exception) {
                _uiState.value = DaftarUiState.Gagal(
                    pesanUntuk(e)
                )
            }
        }
    }
}