
package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.db.LaporKampusDb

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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import androidx.savedstate.read
import com.jetbrains.kmpapp.ai.AsistenLaporan
import com.jetbrains.kmpapp.ai.AsistenPalsu
import com.jetbrains.kmpapp.data.PenyimpananLaporan
import com.jetbrains.kmpapp.data.buatClient
import com.jetbrains.kmpapp.data.LaporanApi
import com.jetbrains.kmpapp.data.SumberLaporanJaringan
import com.jetbrains.kmpapp.nav.pindahTab
import com.jetbrains.kmpapp.ui.FormLaporanScreen
import com.jetbrains.kmpapp.ui.FormLaporanViewModel
import com.jetbrains.kmpapp.ui.MyProfileScreen
import com.jetbrains.kmpapp.ui.ProfileViewModel
import com.jetbrains.kmpapp.ui.AsistenUiState
import com.jetbrains.kmpapp.ui.KartuSaran
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

private const val GUNAKAN_PINDAH_TAB = true

@Composable
fun App(
    database: LaporKampusDb? = null,
    asisten: AsistenLaporan = AsistenPalsu()
) {
    val navController = rememberNavController()

    val profileViewModel = remember {
        ProfileViewModel()
    }

    // Koneksi API LaporKampus
    val client = remember {
        buatClient()
    }

    val api = remember {
        LaporanApi(client)
    }

    val sumber = remember {
        SumberLaporanJaringan(api)
    }

    val formViewModel = remember {
        FormLaporanViewModel(sumber, database)
    }

    val profileState = profileViewModel.uiState

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    val entry by navController.currentBackStackEntryAsState()
                    val currentRoute = entry?.destination?.route.orEmpty()

                    NavigationBarItem(
                        selected = currentRoute.contains("RuteBeranda"),
                        onClick = {
                            if (GUNAKAN_PINDAH_TAB) {
                                pindahTab(navController, RuteBeranda)
                            } else {
                                navController.navigate(RuteBeranda)
                            }
                        },
                        icon = { Text("⌂") },
                        label = { Text("Beranda") }
                    )

                    NavigationBarItem(
                        selected = currentRoute.contains("RuteAsisten"),
                        onClick = {
                            if (GUNAKAN_PINDAH_TAB) {
                                pindahTab(navController, RuteAsisten)
                            } else {
                                navController.navigate(RuteAsisten)
                            }
                        },
                        icon = { Text("✦") },
                        label = { Text("Asisten") }
                    )

                    NavigationBarItem(
                        selected = currentRoute.contains("RuteProfil"),
                        onClick = {
                            if (GUNAKAN_PINDAH_TAB) {
                                pindahTab(navController, RuteProfil)
                            } else {
                                navController.navigate(RuteProfil)
                            }
                        },
                        icon = { Text("●") },
                        label = { Text("Profil") }
                    )
                }
            }
        ) { innerPadding ->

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

                composable(
                    route = "detail/{id}",
                    arguments = listOf(
                        navArgument("id") {
                            type = NavType.IntType
                        }
                    )
                ) { backStackEntry ->

                    val id = backStackEntry.arguments?.read {
                        getString("id")?.toIntOrNull()
                    } ?: 0

                    LayarDetail(
                        id = id,
                        navController = navController
                    )
                }

                composable<RuteForm> {
                    FormLaporanScreen(
                        selesai = {
                            navController.popBackStack()
                        },
                        vm = formViewModel
                    )
                }

                composable<RuteAsisten> {
                    LayarAsisten(
                        navController = navController,
                        asisten = asisten
                    )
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

        Button(
            onClick = {
                navController.navigate("detail/abc")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Uji ID String ABC")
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
    val daftarLaporan by PenyimpananLaporan.daftar.collectAsState()
    val laporan = daftarLaporan.find { it.id == id }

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

        when {
            laporan == null -> {
                Text("Laporan tidak ditemukan.")
            }

            else -> {
                Text("ID Laporan: ${laporan.id}")
                Text("Judul: ${laporan.judul}")
                Text("Lokasi: ${laporan.lokasi}")
                Text("Status: ${laporan.status}")
            }
        }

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
fun LayarAsisten(
    navController: NavHostController,
    asisten: AsistenLaporan
) {
    var deskripsi by remember {
        mutableStateOf("")
    }

    var state by remember {
        mutableStateOf<AsistenUiState>(
            AsistenUiState.Kosong
        )
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Asisten LaporKampus",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            "Tuliskan masalah fasilitas kampus menggunakan bahasa sehari-hari."
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = {
                deskripsi = it
            },
            label = {
                Text("Deskripsi laporan")
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                scope.launch {
                    state = AsistenUiState.Memuat

                    try {
                        val hasil = asisten.sarankan(deskripsi)

                        state = hasil.fold(
                            onSuccess = {
                                AsistenUiState.Saran(it)
                            },
                            onFailure = {
                                AsistenUiState.Gagal(
                                    it.message ?: "Terjadi kesalahan"
                                )
                            }
                        )
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        state = AsistenUiState.Gagal(
                            e.message ?: "Terjadi kesalahan"
                        )
                    }
                }
            },
            enabled = deskripsi.isNotBlank() &&
                    state != AsistenUiState.Memuat,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Minta Saran AI")
        }

        when (val hasil = state) {
            AsistenUiState.Kosong -> {
                Text("Saran AI akan muncul di sini.")
            }

            AsistenUiState.Memuat -> {
                CircularProgressIndicator()
                Text("AI sedang membaca laporan...")
            }

            is AsistenUiState.Saran -> {
                KartuSaran(
                    saran = hasil.data,
                    onPakai = {
                        navController.navigate(RuteForm)
                    },
                    onAbaikan = {
                        state = AsistenUiState.Kosong
                    }
                )
            }

            is AsistenUiState.Gagal -> {
                Text("Gagal: ${hasil.pesan}")

                Text(
                    "Silakan coba kembali atau isi laporan secara manual."
                )

                Button(
                    onClick = {
                        state = AsistenUiState.Kosong
                    }
                ) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
