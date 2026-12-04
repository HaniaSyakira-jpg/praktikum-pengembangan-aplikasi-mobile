package com.jetbrains.kmpapp.news

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.collect

@Composable
fun NewsFeedScreen() {
    var result by remember {
        mutableStateOf<NetworkResult>(NetworkResult.Loading)
    }

    LaunchedEffect(Unit) {
        try {
            NewsRepository().getNews().collect { news ->
                result = NetworkResult.Success(news)
            }
        } catch (e: Exception) {
            result = NetworkResult.Error(
                e.message ?: "Terjadi kesalahan"
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "News Feed",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = result) {
            is NetworkResult.Loading -> {
                CircularProgressIndicator()
                Text("Memuat berita...")
            }

            is NetworkResult.Success -> {
                LazyColumn {
                    items(state.data) { news ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = news.title,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(news.description)
                                Text("Kategori: ${news.category}")
                                Text("Penulis: ${news.author}")
                            }
                        }
                    }
                }
            }

            is NetworkResult.Error -> {
                Text("Error: ${state.message}")
            }
        }
    }
}