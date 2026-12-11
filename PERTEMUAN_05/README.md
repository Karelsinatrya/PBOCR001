# 🧠 Pertemuan 5 - Memori (Stack & Heap) & Class `Meja`

## 🎯 Tujuan Pembelajaran
* Memahami cara Java mengalokasikan memori **Stack** untuk 
  variabel referensi dan memori **Heap** untuk objek.
* Menganalisis dampak penyalinan referensi objek terhadap 
  perubahan data di memori.
* Mulai membangun fondasi studi kasus Sistem Reservasi Restoran 
  melalui class `Meja`.

## 📖 Ringkasan Materi
Di dalam Java Virtual Machine (JVM), variabel primitif dan 
referensi objek disimpan di **Stack**, sementara objek aktual 
beserta atributnya dialokasikan di **Heap**. 

Ketika dua variabel referensi menunjuk ke alamat objek yang sama 
di Heap, perubahan status lewat satu referensi akan langsung 
terlihat oleh referensi lainnya. Konsep ini diterapkan pada 
entitas meja restoran yang statusnya berubah secara dinamis.

## 📂 Daftar File & Penjelasan

### 🪑 `Meja.java`
Merepresentasikan entitas meja restoran dengan atribut nomor 
meja, kapasitas kursi, dan status ketersediaan (`tersedia`), 
lengkap dengan constructor, getter, setter, dan info meja.

## 💡 Konsep Kunci & Catatan Materi

### 📦 Pass-by-Value pada Referensi
Java selalu mengirim nilai secara *pass-by-value*; untuk 
objek, nilai yang disalin adalah alamat memori referensi 
menuju Heap, bukan menggandakan objek.

### 👥 Aliasing Objek
Kondisi ketika dua variabel referensi (`m1` dan `m2`) menunjuk 
ke satu objek yang sama di memori Heap.

### 🧹 Garbage Collection
Objek di Heap yang tidak lagi memiliki referensi aktif dari 
Stack akan otomatis dibersihkan oleh JVM.
