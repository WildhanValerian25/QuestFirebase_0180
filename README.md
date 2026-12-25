# Praktikum 14 - Firebase

Aplikasi Data Siswa berbasis Android yang dibuat dengan Kotlin, Jetpack Compose, dan Cloud Firestore.

## Fitur
- Menampilkan daftar siswa dari Firestore
- Menambah data siswa (nama, alamat, telepon)
- Melihat detail data siswa
- Mengedit data siswa
- Menghapus data siswa dengan dialog konfirmasi
- Validasi input: tombol Simpan aktif setelah semua kolom terisi

## Teknologi
- Kotlin dan Jetpack Compose
- Arsitektur MVVM
- Navigation Compose dengan argumen (id siswa)
- SavedStateHandle
- Firebase Cloud Firestore

## Struktur
- `modeldata` : model dan UI state
- `repositori` : akses Firestore (ambil, tambah, ambil satu, edit, hapus)
- `viewmodel` : logika halaman (Home, Entry, Detail, Edit)
- `view` : tampilan dan navigasi

## Hasil

### 1. Tambah Data
<img width="300" alt="Form tambah data siswa" src="https://github.com/user-attachments/assets/519603e3-a0bd-4ebe-9aba-77086e5162bd" />

### 2. Hasil Tambah Data pada Android
<img width="300" alt="Daftar siswa di aplikasi Android" src="https://github.com/user-attachments/assets/94f03bd4-18fc-4ec4-8ed2-6227f2af4eca" />

### 3. Hasil Tambah Data pada Firebase
<img width="800" alt="Data siswa di Cloud Firestore" src="https://github.com/user-attachments/assets/1e603d30-1076-40be-bb81-87453c6af02e" />

### 4. Edit Data
<!-- tempel screenshot halaman Edit Siswa di sini -->

### 5. Hapus Data
<!-- tempel screenshot dialog konfirmasi hapus di sini -->

### 6. Hasil Setelah Data Dihapus pada Android
<!-- tempel screenshot daftar siswa setelah dihapus di sini -->

### 7. Hasil Setelah Data Dihapus pada Firebase
<!-- tempel screenshot Firestore setelah dihapus di sini -->

## Keterangan
Kode awal project ini disusun dengan bantuan AI (Claude), dengan acuan repo [QuestFirebase_0220](https://github.com/Dioscuri222/QuestFirebase_0220).
