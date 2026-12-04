# 🏆 Pertemuan 8 - Latihan Studi Kasus Terpadu

## 🎯 Tujuan Pembelajaran
* Menggabungkan seluruh konsep dasar OOP (encapsulation, 
  constructor, relasi objek, koleksi) dalam satu studi kasus.
* Melatih perancangan alur logika bisnis dan validasi kondisi 
  antar objek.
* Memastikan konsistensi struktur paket (*package*) dan 
  komunikasi antar class.

## 📖 Ringkasan Materi
Pertemuan ini merupakan sesi penguatan dan evaluasi sebelum 
memasuki konsep pewarisan (*inheritance*). 

Fokus utama terletak pada penyempurnaan logika interaksi antar 
objek dalam manajemen reservasi, memastikan perubahan status 
meja dan pengelolaan daftar reservasi berjalan konsisten.

## ⚙️ Komponen Utama yang Diterapkan

### ✅ Validasi Logika Bisnis
Memastikan meja yang sudah terisi tidak dapat dipesan ulang 
sebelum reservasi sebelumnya selesai atau dibatalkan.

### 🔄 Sinkronisasi State Objek
Menjaga keselarasan data antara daftar reservasi yang tercatat 
dan status aktual masing-masing objek meja.

### 🧱 Modularitas Kode
Memisahkan tanggung jawab setiap class sesuai entitasnya 
masing-masing.

## 💡 Konsep Kunci & Catatan Materi

### 🎯 Single Responsibility Principle (SRP)
Setiap class memiliki satu fokus tanggung jawab utama (`Meja` 
mengurus status fisik meja, `Reservasi` mengurus data pemesanan).

### 🛡️ Defensive Programming
Melakukan pengecekan kondisi (seperti cek ketersediaan meja 
atau referensi `null`) sebelum mengeksekusi perubahan status.

### 🧩 Kohesi & Kopling
Menjaga keterkaitan logika di dalam satu class tetap kuat 
(*high cohesion*) namun ketergantungan antar class tetap 
terkendali (*loose coupling*).
