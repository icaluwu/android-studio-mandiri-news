# Aplikasi Berita BeritaIcal

Aplikasi berita sederhana untuk Android yang menampilkan artikel berita terbaru menggunakan NewsAPI.org. Aplikasi ini dibuat berdasarkan desain UI yang diberikan oleh pengguna.

## Fitur

- Menampilkan daftar artikel berita dari Indonesia.
- Mengambil data secara *real-time* dari [NewsAPI.org](https://newsapi.org).
- Antarmuka pengguna yang bersih dan sederhana.

## Tumpukan Teknologi

- **Bahasa:** [Kotlin](https://kotlinlang.org/)
- **Arsitektur:** MVVM (Model-View-ViewModel)
- **UI:** Android SDK dengan ViewBinding, Material Components, dan RecyclerView.
- **Jaringan:** [Retrofit](https://square.github.io/retrofit/) untuk membuat permintaan HTTP ke NewsAPI.
- **Pemuatan Gambar:** [Coil](https://coil-kt.github.io/coil/) untuk memuat dan menyimpan gambar dalam cache.
- **Pemrograman Asinkron:** Kotlin Coroutines untuk mengelola tugas di latar belakang.

## Cara Menjalankan

Ikuti petunjuk ini untuk menjalankan proyek di mesin lokal Anda.

### Prasyarat

- Android Studio Giraffe (atau yang lebih baru)
- Android SDK API Level 24 atau lebih tinggi

### Instalasi & Konfigurasi

1.  **Buka Proyek:**
    Buka proyek ini di Android Studio.

2.  **Kunci API:**
    Aplikasi ini menggunakan kunci API dari [NewsAPI.org](https://newsapi.org). Kunci API yang digunakan saat ini sudah ada di dalam kode. Jika Anda ingin menggunakan kunci Anda sendiri, buka file berikut:
    `app/src/main/java/com/berita/icaluwu/network/ApiService.kt`

    Ganti nilai `apiKey` dengan kunci Anda:
    ```kotlin
    // ...
    interface ApiService {
        @GET("v2/top-headlines")
        suspend fun getTopHeadlines(
            @Query("country") country: String = "id",
            // Ganti dengan kunci API Anda jika perlu
            @Query("apiKey") apiKey: String = "900fd0b540654426ad831eb57db79456"
        ): NewsResponse
    }
    ```

3.  **Jalankan Aplikasi:**
    Sinkronkan file Gradle dan jalankan aplikasi di emulator atau perangkat fisik.

---
Dibuat dengan bantuan Asisten AI di Android Studio.
