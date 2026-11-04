# 📱 VolunteerHub - Platform Relawan Indonesia

[![Android CI](https://github.com/luminariadev/volunteer-hub/actions/workflows/ci.yml/badge.svg)](https://github.com/luminariadev/volunteer-hub/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)


![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-badge&logo=firebase&logoColor=black)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpack-compose&logoColor=white)

**VolunteerHub** adalah aplikasi mobile yang menghubungkan relawan dengan organisasi sosial di seluruh Indonesia. Platform ini memudahkan pencarian kegiatan sukarela, manajemen partisipasi, dan pembangunan komunitas relawan yang solid.

## ✨ Fitur Utama

### 👤 Untuk Relawan
- 🔍 **Pencarian Cerdas** - Temukan kegiatan relawan berdasarkan lokasi, kategori, dan minat
- 📊 **Dashboard Personal** - Pantau statistik partisipasi dan pencapaian
- ✏️ **Edit Nama & Hapus Akun** - Edit Nama & Hapus Akun
### 🏢 Untuk Organisasi
- 📱 **Manajemen Kegiatan** - Buat, edit, dan kelola acara dengan mudah
- 👥 **Manajemen Relawan** - Pantau peserta, kirim broadcast, verifikasi kehadiran
- ✅ **Sistem Verifikasi** - Validasi partisipasi
- ✏️ **Edit Profile Organisasi & Setting Kata Sandi atau Hapus Akun** - Edit Profile dan setting Akun
## 🛠️ Teknologi yang Digunakan

| Komponen | Teknologi |
|----------|-----------|
| **Bahasa Pemrograman** | Kotlin 100% |
| **UI Framework** | Jetpack Compose |
| **Arsitektur** | MVVM (Model-View-ViewModel) |
| **Database** | Firebase Firestore, Room (offline) |
| **Authentication** | Firebase Authentication |
| **Storage** | Firebase Storage, Cloudinary |
| **Push Notification** | Firebase Cloud Messaging |
| **Dependency Injection** | Dagger Hilt |
| **Networking** | Retrofit, Kotlin Coroutines |
| **Image Loading** | Coil |
| **Maps & Location** | Google Maps SDK |

## 📱 Screenshots

<div align="center">
  <img src="screenshots/login.png" width="200" alt="Login Screen"/>
  <img src="screenshots/dashboard.png" width="200" alt="Dashboard"/>
  <img src="screenshots/events.png" width="200" alt="Events List"/>
  <img src="screenshots/profile.png" width="200" alt="Profile"/>
</div>

## 🚀 Cara Memulai

### Prasyarat
- Android Studio Flamingo atau lebih baru
- JDK 17 atau lebih baru
- Firebase Project (untuk backend)

### Instalasi

1. **Clone Repository**
   ```bash
   git clone https://github.com/username/volunteerhub-android.git
   cd volunteerhub-android
   ```

2. **Setup Firebase**
   - Buat project di [Firebase Console](https://console.firebase.google.com)
   - Tambahkan aplikasi Android (package: `com.pam5d.volunteerhub`)
   - Download `google-services.json` dan taruh di `app/` folder

3. **Setup Cloudinary** (untuk upload gambar)
   - Buat akun di [Cloudinary](https://cloudinary.com)
   - Dapatkan API credentials
   - Setup configuration (lihat bagian [Environment Variables](#-environment-variables))

4. **Build dan Run**
   ```bash
   ./gradlew assembleDebug
   ```
   Atau buka di Android Studio dan tekan `Run`

## 🔐 Environment Variables

Untuk keamanan, API keys disimpan secara eksternal:

1. **Buat file `secrets.properties`** di luar project:
   ```
   📁 Documents/AndroidSecrets/
   └── secrets.properties
   ```

2. **Isi dengan credentials Anda**:
   ```properties
   # Cloudinary Configuration
   CLOUDINARY_CLOUD_NAME=your_cloud_name
   CLOUDINARY_API_KEY=your_api_key
   CLOUDINARY_API_SECRET=your_api_secret
   
   # Google Maps (optional)
   GOOGLE_MAPS_API_KEY=your_maps_key
   ```

3. **Konfigurasi path** di `local.properties`:
   ```properties
   secrets.file=C:/Users/YourName/Documents/AndroidSecrets/secrets.properties
   ```

**Template file** tersedia di: `secrets.properties.template`

## 📁 Struktur Project

```
volunteerhub/
├── app/
│   ├── src/main/
│   │   ├── java/com/pam5d/volunteerhub/
│   │   │   ├── ui/
│   │   │   │   ├── auth/          # Screens authentication
│   │   │   │   ├── volunteer/     # Volunteer features
│   │   │   │   ├── organization/  # Organization features
│   │   │   │   ├── common/        # Shared components
│   │   │   │   └── theme/         # Design system
└── build.gradle
```

## 🤝 Kontribusi

Kami menyambut kontribusi dari komunitas! Berikut cara berkontribusi:

1. **Fork repository**
2. **Buat branch fitur** (`git checkout -b feature/AmazingFeature`)
3. **Commit perubahan** (`git commit -m 'Add some AmazingFeature'`)
4. **Push ke branch** (`git push origin feature/AmazingFeature`)
5. **Buat Pull Request**

### Pedoman Kontribusi
- Ikuti [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Gunakan commit message yang deskriptif
- Tambahkan tests untuk fitur baru
- Update dokumentasi jika diperlukan

## 📋 Lisensi

Distributed under the MIT License. See `LICENSE` for more information.

## 🙏 Ucapan Terima Kasih

Terima kasih kepada semua kontributor dan komunitas yang telah mendukung pengembangan VolunteerHub:

- [JetBrains](https://www.jetbrains.com/) untuk lisensi open-source
- [Firebase](https://firebase.google.com/) untuk platform backend
- Komunitas Android Indonesia untuk dukungan dan masukan

**Laporkan Bug atau Request Fitur:**
[Issues](https://github.com/username/volunteerhub-android/issues)

---

<div align="center">
  <p><em>"Bersama membangun Indonesia yang lebih baik melalui aksi sukarela"</em></p>
  
  [![Download on Google Play](https://img.shields.io/badge/Google_Play-414141?style=for-the-badge&logo=google-play&logoColor=white)](https://play.google.com/store/apps/details?id=com.pam5d.volunteerhub)
  [![Get on GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/username/volunteerhub-android)
  
  <sub>Dibuat dengan ❤️ untuk Indonesia</sub>
</div>
