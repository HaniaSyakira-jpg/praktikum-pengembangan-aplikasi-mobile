package com.jetbrains.kmpapp.ai

import com.jetbrains.kmpapp.data.SaranLaporan
import kotlinx.coroutines.delay

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)

        return Result.success(
            SaranLaporan(
                kategori = "AC",
                gedung = "GKU 1",
                urgensi = "Sedang",
                alasan = "AC mengalami gangguan berdasarkan deskripsi laporan."
            )
        )
    }
}

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        return Result.failure(
            Exception("Simulasi kegagalan asisten")
        )
    }
}