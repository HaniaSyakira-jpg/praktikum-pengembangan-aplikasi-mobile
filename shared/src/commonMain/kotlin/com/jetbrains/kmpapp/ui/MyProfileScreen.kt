package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ProfileHeader(
    nama: String,
    bio: String
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Foto profil",
                modifier = Modifier.size(70.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = nama,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Text(text = bio)
    }
}

@Composable
fun InfoItem(
    ikon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    nilai: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = ikon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(25.dp)
        )

        Column(
            modifier = Modifier.padding(start = 14.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                text = nilai,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun ProfileCard(state: ProfileUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Informasi Pribadi",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            InfoItem(Icons.Default.Email, "Email", state.email)
            InfoItem(Icons.Default.Phone, "Nomor Telepon", state.telepon)
            InfoItem(Icons.Default.LocationOn, "Lokasi", state.lokasi)
        }
    }
}

@Composable
fun MyProfileScreen(
    state: ProfileUiState,
    onNamaChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onTeleponChange: (String) -> Unit,
    onLokasiChange: (String) -> Unit,
    onEditClick: () -> Unit,
    onDarkModeClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        Text(
            text = "My Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        ProfileHeader(
            nama = state.nama,
            bio = state.bio
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (state.isEditing) {
            OutlinedTextField(
                value = state.nama,
                onValueChange = onNamaChange,
                label = { Text("Nama") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.bio,
                onValueChange = onBioChange,
                label = { Text("Bio") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.email,
                onValueChange = onEmailChange,
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.telepon,
                onValueChange = onTeleponChange,
                label = { Text("Nomor Telepon") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.lokasi,
                onValueChange = onLokasiChange,
                label = { Text("Lokasi") },
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            ProfileCard(state)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (state.isEditing) "Simpan Profil"
                else "Edit Profile"
            )
        }

        OutlinedButton(
            onClick = onDarkModeClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (state.isDarkMode) "Light Mode"
                else "Dark Mode"
            )
        }
    }
}