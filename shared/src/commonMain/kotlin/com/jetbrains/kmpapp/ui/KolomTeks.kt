
package com.jetbrains.kmpapp.ui

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = androidx.compose.ui.Modifier
            .then(androidx.compose.ui.Modifier)
    )
}
