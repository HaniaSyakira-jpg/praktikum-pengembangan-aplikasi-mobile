
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporan() {
    var judul by remember {
        mutableStateOf("")
    }

    var lokasi by remember {
        mutableStateOf("")
    }

    var deskripsi by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Form Laporan Baru")

        KolomTeks(
            label = "Judul",
            value = judul,
            onValueChange = { judul = it }
        )

        KolomTeks(
            label = "Lokasi",
            value = lokasi,
            onValueChange = { lokasi = it }
        )

        KolomTeks(
            label = "Deskripsi",
            value = deskripsi,
            onValueChange = { deskripsi = it }
        )

        Text("Pratinjau:")
        Text("Judul: $judul")
        Text("Lokasi: $lokasi")
        Text("Deskripsi: $deskripsi")

        Button(
            onClick = {
                judul = ""
                lokasi = ""
                deskripsi = ""
            }
        ) {
            Text("Kosongkan")
        }
    }
}
