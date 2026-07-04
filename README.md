# UAS Mobile - Ayu Munawaroh

Repositori ini dibuat untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah Pemrograman Mobile. Proyek ini terdiri dari aplikasi mobile (Android) serta backend API sebagai penyedia datanya.


## Struktur Proyek

*   **`app/`**: Modul utama aplikasi Android yang dikembangkan menggunakan Kotlin dan Gradle Kotlin DSL (`.kts`).
*   **`api_akademik/`**: Folder yang berisi source code untuk API/Backend akademik yang digunakan oleh aplikasi mobile untuk mengelola data.
*   **`.idea/` & `gradle/`**: File konfigurasi environment pengembangan (Android Studio / IntelliJ IDEA).

---

## Fitur Utama

*   **Manajemen Data Akademik**: Integrasi dengan `api_akademik` untuk mengambil, menambah, atau memperbarui data secara dinamis.
*   **Arsitektur Modern**: Menggunakan komponen Android modern untuk memastikan aplikasi berjalan dengan responsif.
*   **Gradle Kotlin DSL**: Konfigurasi build sistem yang lebih bersih dan aman menggunakan file `.kts`.

---

## Prasyarat & Instalasi

### 1. Backend (API Akademik)
Sebelum menjalankan aplikasi Android, pastikan API akademik sudah berjalan:
1. Masuk ke direktori `api_akademik`.
2. Ikuti instruksi konfigurasi database (jika ada).
3. Jalankan server lokal Anda.

### 2. Aplikasi Android
1. Clone repositori ini ke komputer Anda.
2. Buka project menggunakan **Android Studio**.
3. Pastikan Gradle melakukan sinkronisasi (`Sync Project with Gradle Files`) dengan sukses.
4. Sesuaikan URL Base API pada konfigurasi aplikasi agar mengarah ke alamat IP server `api_akademik` Anda.
5. Jalankan aplikasi menggunakan Emulator atau Perangkat Android fisik.

---

## Teknologi yang Digunakan

*   **Bahasa Pemrograman**: Kotlin
*   **Build System**: Gradle Kotlin DSL (`build.gradle.kts`)
*   **IDE**: Android Studio
*   **Backend**: PHP / Node.js *(Sesuaikan dengan teknologi yang Anda pakai di folder api_akademik)*

---

## 👤 Identitas Mahasiswa

*   **Nama**: Ayu Munawaroh
*   **Mata Kuliah**: Pemrograman Mobile
