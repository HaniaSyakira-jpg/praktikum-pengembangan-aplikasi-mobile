
package com.jetbrains.kmpapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.data.Laporan
import com.jetbrains.kmpapp.data.StatusLaporan
import com.jetbrains.kmpapp.ui.FormLaporan
import com.jetbrains.kmpapp.ui.MyProfileScreen

// Fungsi ulangi dengan lambda (Int) -> Unit
fun ulangi(
    jumlah: Int,
    aksi: (Int) -> Unit
) {
    for (i in 1..jumlah) {
        aksi(i)
    }
}

// Contoh penggunaan fungsi ulangi
fun contohUlangi() {
    ulangi(5) { angka ->
        println("Perulangan ke-$angka")
    }
}

// Membuat 200 data laporan
fun buatDataLaporan(): List<Laporan> {
    val daftar = mutableListOf<Laporan>()

    ulangi(200) { nomor ->
        val status = when (nomor % 3) {
            0 -> StatusLaporan.Selesai
            1 -> StatusLaporan.Baru
            else -> StatusLaporan.Diproses
        }

        daftar.add(
            Laporan(
                id = nomor,
                judul = "Laporan $nomor",
                lokasi = "Gedung ${nomor % 10 + 1}",
                status = status
            )
        )
    }

    return daftar
}

// Komponen kartu laporan
@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onKlik() },
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = laporan.judul,
                fontWeight = FontWeight.Bold
            )

            if (!ringkas) {
                Text(text = laporan.lokasi)
                Text(text = "Status: ${laporan.status.name}")
            }
        }
    }
}

@Composable
fun App() {
    val semuaLaporan = remember {
        buatDataLaporan()
    }

    var gunakanLazyColumn by remember {
        mutableStateOf(true)
    }

    var laporanDipilih by remember {
        mutableStateOf("Belum ada laporan dipilih")
    }

    var tampilkanProfil by remember {
        mutableStateOf(false)
    }

    var tampilkanForm by remember {
        mutableStateOf(false)
    }

    // Filter laporan yang belum selesai dan urutkan terbaru
    val laporanAktif = semuaLaporan
        .filter { it.status != StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    // Menjalankan pengujian fungsi ulangi
    LaunchedEffect(Unit) {
        contohUlangi()
    }

    MaterialTheme {
        Scaffold(
            floatingActionButton = {
                if (!tampilkanProfil && !tampilkanForm) {
                    FloatingActionButton(
                        onClick = {
                            tampilkanForm = true
                        }
                    ) {
                        Text("+")
                    }
                }
            }
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {

                Text(
                    text = when {
                        tampilkanProfil -> "My Profile"
                        tampilkanForm -> "Form Laporan"
                        else -> "LaporKampus"
                    },
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Tombol navigasi
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            tampilkanProfil = false
                            tampilkanForm = false
                        }
                    ) {
                        Text("LaporKampus")
                    }

                    OutlinedButton(
                        onClick = {
                            tampilkanProfil = true
                            tampilkanForm = false
                        }
                    ) {
                        Text("My Profile")
                    }

                    OutlinedButton(
                        onClick = {
                            tampilkanProfil = false
                            tampilkanForm = true
                        }
                    ) {
                        Text("Form")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                when {
                    // Halaman My Profile
                    tampilkanProfil -> {
                        MyProfileScreen()
                    }

                    // Halaman Form Laporan
                    tampilkanForm -> {
                        FormLaporan()
                    }

                    // Halaman LaporKampus
                    else -> {
                        Text("Total laporan: ${semuaLaporan.size}")

                        Text(
                            "Laporan belum selesai: ${laporanAktif.size}"
                        )

                        Text(laporanDipilih)

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    gunakanLazyColumn = true
                                }
                            ) {
                                Text("LazyColumn")
                            }

                            OutlinedButton(
                                onClick = {
                                    gunakanLazyColumn = false
                                }
                            ) {
                                Text("Column")
                            }
                        }

                        Text(
                            text = if (gunakanLazyColumn) {
                                "LazyColumn: item dibuat sesuai kebutuhan tampilan."
                            } else {
                                "Column: seluruh item dibuat sekaligus."
                            },
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        if (gunakanLazyColumn) {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                            ) {
                                items(
                                    items = laporanAktif,
                                    key = { it.id }
                                ) { laporan ->
                                    KartuLaporan(
                                        laporan = laporan,
                                        onKlik = {
                                            laporanDipilih =
                                                "Dipilih: ${laporan.judul}"
                                        }
                                    )
                                }
                            }
                        } else {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .verticalScroll(
                                        rememberScrollState()
                                    )
                            ) {
                                laporanAktif.forEach { laporan ->
                                    KartuLaporan(
                                        laporan = laporan,
                                        onKlik = {
                                            laporanDipilih =
                                                "Dipilih: ${laporan.judul}"
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
