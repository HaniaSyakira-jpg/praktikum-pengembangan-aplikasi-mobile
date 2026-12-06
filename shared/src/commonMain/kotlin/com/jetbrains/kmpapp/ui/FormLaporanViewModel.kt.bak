package com.jetbrains.kmpapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jetbrains.kmpapp.data.Laporan
import com.jetbrains.kmpapp.data.StatusLaporan
import com.jetbrains.kmpapp.data.SumberLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: SumberLaporan
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update {
            it.copy(judul = teks.take(40), pesan = null)
        }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update {
            it.copy(lokasi = teks, pesan = null)
        }
    }

    fun ubahDeskripsi(teks: String) {
        _uiState.update {
            it.copy(deskripsi = teks)
        }
    }

    fun kirim() {
        val data = _uiState.value

        if (!data.bisaKirim) {
            _uiState.update {
                it.copy(
                    pesan = it.pesanGalatJudul
                        ?: "Lengkapi judul dan lokasi."
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(sedangMengirim = true, pesan = null)
            }

            try {
                sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = data.judul.trim(),
                        lokasi = data.lokasi.trim(),
                        status = StatusLaporan.Baru
                    )
                )

                _uiState.value = FormLaporanUiState(
                    pesan = "Laporan terkirim"
                )
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        sedangMengirim = false,
                        pesan = "Laporan gagal dikirim: ${e.message}"
                    )
                }
            }
        }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }
}