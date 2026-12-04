package com.jetbrains.kmpapp.news

sealed class NetworkResult {
    data object Loading : NetworkResult()
    data class Success(val data: List<News>) : NetworkResult()
    data class Error(val message: String) : NetworkResult()
}