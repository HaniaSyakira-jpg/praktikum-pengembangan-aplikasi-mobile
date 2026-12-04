package com.jetbrains.kmpapp.news

data class News(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val author: String
)

val newsList = listOf(
    News(1, "Teknologi AI Berkembang",
        "Perkembangan AI semakin pesat.",
        "Teknologi", "Admin"),

    News(2, "Kegiatan Kampus ITERA",
        "ITERA mengadakan kegiatan mahasiswa.",
        "Kampus", "Admin"),

    News(3, "Inovasi Digital",
        "Mahasiswa mengembangkan inovasi digital.",
        "Teknologi", "Admin"),

    News(4, "Prestasi Mahasiswa",
        "Mahasiswa meraih prestasi terbaru.",
        "Pendidikan", "Admin")
)