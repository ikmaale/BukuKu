# BukuKu — Aplikasi Pencatatan Buku Pribadi

Repository: https://github.com/ikmaale/BukuKu

|                    |                                                                                    |
|--------------------|------------------------------------------------------------------------------------|
| **Nama**           | M IKMAL                                                                            |
| **NIM**            | 0102523033                                                                         |
| **Kelas**          | IF23 A                                                                             |
| **Mata kuliah**    | Pemrograman Bergerak                                                               |
| **Kelompok topik** | **A — Buku Bacaan** (digit NIM terakhir 3)                                         |
| **Link video**     | https://drive.google.com/file/d/1fBknocF90cXITY6TG7TXG-sMJ0S_s4hk/view?usp=sharing |

## Deskripsi
BukuKu adalah aplikasi Android untuk menyimpan daftar buku yang dimiliki atau ingin dibaca.
Pengguna dapat menambah buku (judul, penulis, kategori), melihat detailnya, mengubah data,
menandai **Sudah dibaca / Belum dibaca**, dan menghapus buku. Preferensi **Mode tampilan
ringkas** tersimpan dan tetap aktif setelah aplikasi ditutup lalu dibuka lagi.

## Fitur
1. Tiga layar: **Daftar Buku**, **Detail Buku**, dan **Form Tambah/Ubah**, dihubungkan Navigation Compose.
2. CRUD: tambah, tampilkan, ubah, hapus (dengan dialog konfirmasi), serta ubah status baca.
3. Validasi: judul tidak boleh kosong, pesan galat tampil di bawah kolom judul.
4. ViewModel + StateFlow: `BukuViewModel` mengelola `BukuUiState` dan `FormUiState`; UI hanya mengamati state dan mengirim event.
5. Room Database: `Buku` (entity), `BukuDao`, `BukuDatabase`, `BukuRepository`; data tidak hilang saat aplikasi ditutup.
6. DataStore Preferences: satu preferensi "Mode tampilan ringkas" (ON/OFF).
7. Kondisi kosong: bila daftar kosong, tampil pesan "Belum ada buku...".
8. Alur pengguna: Daftar → Detail → ubah status/edit → kembali, tanpa crash.

## Arsitektur
```
Compose UI (ui/) → BukuViewModel (StateFlow) → Repository (data/) → Room (BukuDao) 
                                             ↘ SettingsRepository → DataStore
```
| Berkas | Fungsi |
|---|---|
| `data/Buku.kt` | Entity Room: id, judul, penulis, kategori, sudahDibaca |
| `data/BukuDao.kt` | Query dan operasi tambah/ubah/hapus |
| `data/BukuDatabase.kt` | Konfigurasi database Room (singleton) |
| `data/BukuRepository.kt` | Perantara ViewModel ↔ DAO |
| `data/SettingsRepository.kt` | Preferensi mode ringkas (DataStore) |
| `BukuApp.kt` | Class Application, pembuat repository |
| `BukuViewModel.kt` | State + event handler + validasi |
| `ui/BukuKuApp.kt` | NavHost dan rute |
| `ui/screen/*.kt` | Layar Daftar, Detail, Form |

## Perangkat dan library
- Android Studio (versi terbaru, mis. Ladybug 2024.2 atau lebih baru), JDK 17
- Kotlin 2.0.21, Android Gradle Plugin 8.7.2, Gradle 8.9, KSP 2.0.21-1.0.28
- Jetpack Compose (BOM 2024.10.01), Material 3, Navigation Compose 2.8.3
- Room 2.6.1, DataStore Preferences 1.1.1, Lifecycle/ViewModel 2.8.7
- minSdk 24, targetSdk/compileSdk 35

## Cara menjalankan
1. Buka Android Studio → **File > Open** → pilih folder `BukuKu`.
2. Tunggu **Gradle Sync** selesai (butuh internet pada sinkronisasi pertama).
3. Pilih emulator atau perangkat (API 24+), tekan **Run ▶**.
4. Uji: tambah minimal lima buku, buka detail, ubah status, edit, hapus, nyalakan
   "Mode tampilan ringkas", tutup aplikasi sepenuhnya, lalu buka lagi.

## Deklarasi penggunaan AI
Lihat `DEKLARASI_AI.md`.
