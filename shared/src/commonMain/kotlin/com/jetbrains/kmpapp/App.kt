
package com.jetbrains.kmpapp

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.jetbrains.kmpapp.data.PenyimpananLaporan
import com.jetbrains.kmpapp.ui.FormLaporanScreen
import com.jetbrains.kmpapp.ui.MyProfileScreen
import com.jetbrains.kmpapp.ui.ProfileViewModel

@Composable
fun App() {
    val navController = rememberNavController()

    val profileViewModel = remember {
        ProfileViewModel()
    }
    val profileState = profileViewModel.uiState

    MaterialTheme {
        Scaffold { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = RuteBeranda,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                composable<RuteBeranda> {
                    LayarBeranda(navController)
                }

                composable<RuteDetail> { backStackEntry ->
                    val detail = backStackEntry.toRoute<RuteDetail>()

                    LayarDetail(
                        id = detail.id,
                        navController = navController
                    )
                }

                composable<RuteForm> {
                    FormLaporanScreen()
                }

                composable<RuteAsisten> {
                    LayarAsisten(navController)
                }

                composable<RuteProfil> {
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
            }
        }
    }
}

@Composable
fun LayarBeranda(navController: NavHostController) {
    val daftarLaporan by PenyimpananLaporan.daftar.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "LaporKampus",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    navController.navigate(RuteForm)
                }
            ) {
                Text("Form")
            }

            OutlinedButton(
                onClick = {
                    navController.navigate(RuteAsisten)
                }
            ) {
                Text("Asisten")
            }

            OutlinedButton(
                onClick = {
                    navController.navigate(RuteProfil)
                }
            ) {
                Text("Profil")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Total laporan: ${daftarLaporan.size}")

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                navController.navigate(RuteDetail(7))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka Detail 7")
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(
                items = daftarLaporan,
                key = { it.id }
            ) { laporan ->
                Button(
                    onClick = {
                        navController.navigate(RuteDetail(laporan.id))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text("${laporan.judul} - Detail ${laporan.id}")
                }
            }
        }
    }
}

@Composable
fun LayarDetail(
    id: Int,
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Detail Laporan",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("ID Laporan: $id")

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Kembali")
        }
    }
}

@Composable
fun LayarAsisten(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Halaman Asisten",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Kembali")
        }
    }
}
