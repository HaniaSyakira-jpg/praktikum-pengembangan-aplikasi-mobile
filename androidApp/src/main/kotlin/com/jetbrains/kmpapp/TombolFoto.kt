
package com.jetbrains.kmpapp

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun TombolFoto() {

    val context = LocalContext.current

    var izinDiberikan by remember {
        mutableStateOf(
            context.checkSelfPermission(
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    var pesan by remember {
        mutableStateOf("Izin kamera belum diperiksa")
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { diberikan ->

        izinDiberikan = diberikan

        pesan = if (diberikan) {
            "Izin kamera diberikan"
        } else {
            "Izin kamera ditolak"
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Foto Bukti Kendaraan")

        Button(
            onClick = {
                if (
                    context.checkSelfPermission(
                        Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    izinDiberikan = true
                    pesan = "Izin kamera diberikan"
                } else {
                    launcher.launch(Manifest.permission.CAMERA)
                }
            }
        ) {
            Text("Ambil Foto")
        }

        Text(pesan)

        Button(
            onClick = {
                val intent = Intent(
                    Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.fromParts(
                        "package",
                        context.packageName,
                        null
                    )
                )

                context.startActivity(intent)
            }
        ) {
            Text("Buka Pengaturan")
        }
    }
}
