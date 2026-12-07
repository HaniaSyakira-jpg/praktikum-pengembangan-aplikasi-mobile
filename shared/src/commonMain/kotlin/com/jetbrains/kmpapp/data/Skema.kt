package com.jetbrains.kmpapp.data

data class Skema(
    val nama: String,
    val deskripsi: String,
    val tipe: String
)

val SKEMA_SARAN = """
{
  "type": "OBJECT",
  "properties": {
    "judul": {
      "type": "STRING"
    },
    "lokasi": {
      "type": "STRING"
    },
    "kategori": {
      "type": "STRING"
    },
    "urgensi": {
      "type": "STRING"
    },
    "deskripsi": {
      "type": "STRING"
    }
  },
  "required": [
    "judul",
    "lokasi",
    "kategori",
    "urgensi",
    "deskripsi"
  ]
}
""".trimIndent()