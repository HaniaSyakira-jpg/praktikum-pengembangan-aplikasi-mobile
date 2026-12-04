
sealed class NetworkResult {
    data object Loading : NetworkResult()

    data class Success(val data: String) : NetworkResult()

    data class Error(val message: String) : NetworkResult()
}

fun handleResult(result: NetworkResult) {
    when (result) {
        is NetworkResult.Loading -> {
            println("Sedang memuat data...")
        }

        is NetworkResult.Success -> {
            println("Berhasil: ${result.data}")
        }

        is NetworkResult.Error -> {
            println("Terjadi kesalahan: ${result.message}")
        }
    }
}

fun main() {
    handleResult(NetworkResult.Loading)
    handleResult(NetworkResult.Success("Berita berhasil dimuat"))
    handleResult(NetworkResult.Error("Koneksi gagal"))
}
