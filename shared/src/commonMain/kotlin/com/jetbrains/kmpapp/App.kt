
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jetbrains.kmpapp.data.PenyimpananLaporan
import com.jetbrains.kmpapp.data.Laporan
import com.jetbrains.kmpapp.ui.FormLaporanScreen
import com.jetbrains.kmpapp.ui.MyProfileScreen
import com.jetbrains.kmpapp.ui.ProfileViewModel

@Composable
fun App() {
    var halaman by remember {
        mutableStateOf("LaporKampus")
    }

    val daftarLaporan by PenyimpananLaporan.daftar.collectAsState()

    val profileViewModel: ProfileViewModel = viewModel()
    val profileState = profileViewModel.uiState

    MaterialTheme(
        colorScheme = if (profileState.isDarkMode) {
            darkColorScheme()
        } else {
            lightColorScheme()
        }
    ) {
        Scaffold { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(
                    text = when (halaman) {
                        "Profil" -> "My Profile"
                        "Form" -> "Form Laporan"
                        else -> "LaporKampus"
                    },
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { halaman = "LaporKampus" }
                    ) {
                        Text("LaporKampus")
                    }

                    OutlinedButton(
                        onClick = { halaman = "Profil" }
                    ) {
                        Text("My Profile")
                    }

                    OutlinedButton(
                        onClick = { halaman = "Form" }
                    ) {
                        Text("Form")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (halaman) {
                    "Profil" -> {
                        MyProfileScreen(
                            state = profileState,
                            onNamaChange = {
                                profileViewModel.ubahNama(it)
                            },
                            onBioChange = {
                                profileViewModel.ubahBio(it)
                            },
                            onEmailChange = {
                                profileViewModel.ubahEmail(it)
                            },
                            onTeleponChange = {
                                profileViewModel.ubahTelepon(it)
                            },
                            onLokasiChange = {
                                profileViewModel.ubahLokasi(it)
                            },
                            onEditClick = {
                                profileViewModel.ubahEdit()
                            },
                            onDarkModeClick = {
                                profileViewModel.ubahMode()
                            }
                        )
                    }

                    "Form" -> {
                        FormLaporanScreen()
                    }

                    else -> {
                        Text("Total laporan: ${daftarLaporan.size}")

                        Spacer(modifier = Modifier.height(8.dp))

                        LazyColumn(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(
                                items = daftarLaporan,
                                key = { it.id }
                            ) { laporan ->
                                KartuLaporanUtama(laporan)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun KartuLaporanUtama(laporan: Laporan) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { },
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
            Text(text = laporan.lokasi)
            Text(text = "Status: ${laporan.status.name}")
        }
    }
}
