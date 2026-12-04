package com.jetbrains.kmpapp.news

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NewsRepository {

    fun getNews(): Flow<List<News>> = flow {
        delay(1500)
        emit(newsList)
    }
}