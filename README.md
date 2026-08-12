<div align="center">

<img src="https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/colored.png" width="100%" />

# ⚡ PLTMH IoT Monitoring

**Aplikasi Monitoring Pembangkit Listrik Tenaga Mikro Hidro (PLTMH) Berbasis IoT**

Integrasi sensor arus, tegangan, dan daya untuk menampilkan data real-time serta histori dalam bentuk grafik.

[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)](https://developer.android.com/studio)
[![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)](https://firebase.google.com/)
[![MQTT](https://img.shields.io/badge/MQTT-660066?style=for-the-badge&logo=eclipsemosquitto&logoColor=white)](https://mqtt.org/)

`IoT` `Realtime Database` `ESP32` `Sensor Kelistrikan`

</div>

---

## 📋 Deskripsi

**PLTMH IoT Monitoring** adalah aplikasi Android untuk memantau kinerja **Pembangkit Listrik Tenaga Mikro Hidro (PLTMH)** secara jarak jauh berbasis IoT. Aplikasi ini terintegrasi dengan sensor **arus**, **tegangan**, dan **daya** yang terpasang pada unit pembangkit, sehingga operator dapat memantau performa pembangkit secara **real-time** tanpa harus berada di lokasi.

Data sensor dikirim dari perangkat IoT di lapangan melalui protokol **MQTT**, disinkronkan ke **Firebase**, lalu divisualisasikan dalam bentuk grafik histori di aplikasi. Sistem juga dilengkapi **alert system** untuk memberi peringatan dini bila terjadi anomali pada parameter kelistrikan, serta fitur **export data** untuk keperluan pelaporan dan analisis lebih lanjut.

Project ini merupakan bagian dari portfolio pengembangan software oleh **Mohamad Rangga Nur Faizin**, yang mencakup berbagai bidang mulai dari *Android Development*, *Backend Engineering*, *Internet of Things (IoT)*, *Machine Learning*, hingga *Web Development*.

---

## ✨ Fitur Utama

| Fitur | Deskripsi |
|---|---|
| 📡 **Monitoring Sensor** | Pemantauan arus, tegangan, dan daya secara langsung dari unit PLTMH |
| 📈 **Grafik Real-time** | Visualisasi data kelistrikan secara langsung dan historis |
| 🔔 **Alert System** | Peringatan otomatis saat parameter kelistrikan tidak normal |
| 📤 **Export Data** | Ekspor data histori untuk keperluan laporan dan analisis |

---

## 🛠️ Teknologi yang Digunakan

**Aplikasi Android**
- 🟣 **Kotlin** — Bahasa pemrograman utama aplikasi Android
- 🤖 **Android Studio** — IDE resmi untuk pengembangan Android
- 🏗️ **MVVM Architecture** — Pola arsitektur untuk pemisahan logika UI dan data
- 📊 **MPAndroidChart** — Library untuk menampilkan grafik real-time dan histori
- 📄 **Apache POI / OpenCSV** — Library untuk fitur export data ke Excel/CSV

**Komunikasi IoT**
- 📶 **MQTT** — Protokol komunikasi ringan antara perangkat sensor dan aplikasi
- 🔌 **ESP32 / ESP8266** — Mikrokontroler pengumpul data sensor di lokasi PLTMH
- ⚡ **Sensor ACS712 (Arus)**, **Sensor ZMPT101B (Tegangan)**, dan **Modul Perhitungan Daya** — Sensor kelistrikan pada unit pembangkit

**Backend & Database**
- 🔥 **Firebase Realtime Database** — Sinkronisasi data sensor secara real-time
- 🔐 **Firebase Authentication** — Autentikasi pengguna/operator aplikasi
- ☁️ **Firebase Cloud Functions** — Logika trigger notifikasi saat parameter melewati ambang batas
- 🔔 **Firebase Cloud Messaging (FCM)** — Pengiriman notifikasi alert ke perangkat pengguna

**Tools & Development**
- 📦 **Gradle** — Build automation untuk project Android
- 🔧 **Git & GitHub** — Version control dan kolaborasi kode
- 🧪 **MQTT Explorer** — Pengujian koneksi dan payload data sensor

---

## 📁 Struktur Project

```
pltmhiotdadang/
├── app/                     # Source code aplikasi Android
│   ├── src/main/java/       # Kotlin source (UI, ViewModel, Repository)
│   ├── src/main/res/        # Resource (layout, drawable, string)
│   └── src/main/AndroidManifest.xml
├── firmware/                 # Kode firmware ESP32/ESP8266 untuk pembacaan sensor
├── assets/                    # Asset (gambar, ikon, dll)
├── config/                     # Konfigurasi Firebase & MQTT broker
├── README.md                    # Dokumentasi project
└── .gitignore                    # File yang diabaikan Git
```

---

## 🚀 Cara Menjalankan

### Prasyarat

Pastikan tools dan hardware berikut sudah tersedia:

- [Android Studio](https://developer.android.com/studio) versi terbaru
- Perangkat Android atau emulator (min. Android 8.0)
- Akun [Firebase](https://firebase.google.com/) dengan Realtime Database aktif
- Hardware: mikrokontroler ESP32/ESP8266, sensor arus & tegangan, dan broker MQTT (mis. Mosquitto)

### Instalasi

```bash
# 1. Clone repository
git clone https://github.com/RanggaNf/pltmhiotdadang.git
cd pltmhiotdadang

# 2. Buka project menggunakan Android Studio
#    File > Open > pilih folder pltmhiotdadang

# 3. Tambahkan file google-services.json dari Firebase Console
#    ke dalam folder app/
```

### Menjalankan

```bash
# 1. Flash firmware ke ESP32/ESP8266 melalui Arduino IDE
#    (buka folder firmware/ dan upload ke board)

# 2. Jalankan aplikasi Android dari Android Studio
#    Klik tombol Run ▶ atau shortcut Shift+F10
```

---

## 📸 Screenshot

<img width="1672" height="941" alt="ChatGPT Image 12 Agu 2026, 10 01 11" src="https://github.com/user-attachments/assets/b32f0ccb-b59e-459e-b9f2-26671d9ab029" />


<div align="center">
  <img src="https://via.placeholder.com/800x400?text=pltmhiotdadang" alt="pltmhiotdadang Screenshot" width="600"/>
</div>

---

## 📊 Status Project

| Info | Detail |
|---|---|
| **Status** | ✅ Completed |
| **Kategori** | Aplikasi Android — IoT & Energi Terbarukan |
| **Periode** | 2024 – 2025 |

---

## 🤝 Kontribusi

Project ini adalah project personal untuk portfolio. Namun, jika Anda tertarik untuk berkontribusi atau memberikan saran, silakan ikuti langkah berikut:

1. **Fork** repository ini
2. Buat branch fitur baru
   ```bash
   git checkout -b fitur-keren
   ```
3. Commit perubahan Anda
   ```bash
   git commit -m "Menambahkan fitur keren"
   ```
4. Push ke branch Anda
   ```bash
   git push origin fitur-keren
   ```
5. Buat **Pull Request**

---

## 📝 Lisensi

Project ini dibuat untuk keperluan **portfolio** dan **pembelajaran**.

---

## 👤 Author

<div align="center">

<a href="https://github.com/RanggaNf">
  <img src="https://github.com/RanggaNf.png" width="100" style="border-radius: 50%;" alt="RanggaNf"/>
</a>

### Mohamad Rangga Nur Faizin

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/RanggaNf)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/rangfaziii)

🚀 Android Developer | IoT Engineer | Backend Developer | ML Enthusiast

</div>

---

<div align="center">

<img src="https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/colored.png" width="100%" />

⭐ **Jangan lupa beri bintang jika project ini bermanfaat!**

</div>
