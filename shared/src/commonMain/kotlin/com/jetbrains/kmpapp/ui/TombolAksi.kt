
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpan: () -> Unit = {},
    onBatal: () -> Unit = {}
) {
    Column {
        Button(
            onClick = onKirim
        ) {
            Text("Kirim Laporan")
        }

        Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))

        OutlinedButton(
            onClick = onSimpan
        ) {
            Text("Simpan Draft")
        }

        Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))

        TextButton(
            onClick = onBatal
        ) {
            Text("Batal")
        }
    }
}
