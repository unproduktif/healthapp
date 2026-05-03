# Tugas 4 Pemrograman Bergerak - Aplikasi HEALZY

Aplikasi Android sederhana berbasis Kotlin yang mengimplementasikan penggunaan **SQLite Database**, **RecyclerView**, **Multi User Authentication**, dan desain antarmuka modern berbasis XML.

Aplikasi ini digunakan untuk mencatat data kesehatan pengguna seperti penyakit, deskripsi, dan tingkat risiko kesehatan.

## Fitur Aplikasi

- **Registrasi Akun:**  
  Pengguna dapat membuat akun baru menggunakan nama, email, dan password yang disimpan pada database SQLite.

- **Login User:**  
  Pengguna dapat login menggunakan akun yang telah terdaftar sebelumnya.

- **Input Data Kesehatan:**  
  Pengguna dapat menambahkan data kesehatan berupa:
  - Nama penyakit
  - Deskripsi penyakit
  - Tingkat risiko

- **Penyimpanan SQLite:**  
  Data pengguna dan data kesehatan disimpan menggunakan SQLite (`SQLiteOpenHelper`).

- **RecyclerView:**  
  Menampilkan daftar data kesehatan pengguna secara dinamis menggunakan RecyclerView.

- **Multi User:**  
  Setiap pengguna hanya dapat melihat data kesehatannya masing-masing.

- **Logout:**  
  Pengguna dapat keluar dari aplikasi menggunakan fitur logout.

## Teknologi yang Digunakan

- Kotlin
- Android Studio
- SQLite Database
- RecyclerView
- XML Layout
- SharedPreferences

## Struktur Database

### Tabel Users

| Kolom | Tipe |
|---|---|
| user_id | INTEGER |
| nama | TEXT |
| email | TEXT |
| password | TEXT |

### Tabel Health Data

| Kolom | Tipe |
|---|---|
| id | INTEGER |
| health_user_id | INTEGER |
| penyakit | TEXT |
| deskripsi | TEXT |
| risiko | TEXT |

## 📸 Screenshot Hasil Aplikasi

| Login | Register |
| :---: | :---: |
| <img src="screenshot/login.png" width="300"> | <img src="screenshot/register.png" width="300"> |

| Input Data | List Data |
| :---: | :---: |
| <img src="screenshot/input.png" width="300"> | <img src="screenshot/list.png" width="300"> |

## Struktur Project

```plaintext
com.example.healthapp
│
├── adapter
│   └── HealthAdapter.kt
│
├── data
│   ├── DatabaseHelper.kt
│   └── HealthEntity.kt
│
├── ui
│   ├── LoginActivity.kt
│   ├── RegisterActivity.kt
│   ├── InputHealthActivity.kt
│   └── HealthListActivity.kt
│
└── MainActivity.kt
