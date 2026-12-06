
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    vm: FormLaporanViewModel = viewModel {
        FormLaporanViewModel()
    }
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan != null) {
            selesai()
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Form Laporan Baru")

        KolomTeks(
            label = "Judul",
            value = state.judul,
            onValueChange = vm::ubahJudul
        )

        state.pesanGalatJudul?.let {
            Text(it)
        }

        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = vm::ubahLokasi
        )

        KolomTeks(
            label = "Deskripsi",
            value = state.deskripsi,
            onValueChange = vm::ubahDeskripsi
        )

        Text("Pratinjau:")
        Text("Judul: ${state.judul}")
        Text("Lokasi: ${state.lokasi}")
        Text("Deskripsi: ${state.deskripsi}")

        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim
        ) {
            Text(
                if (state.sedangMengirim) "Mengirim..."
                else "Kirim Laporan"
            )
        }

        OutlinedButton(
            onClick = vm::kosongkan
        ) {
            Text("Kosongkan")
        }

        state.pesan?.let {
            Text(it)
        }
    }
}
