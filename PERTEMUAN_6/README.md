# 🔗 Pertemuan 6 - Relasi Antar Class (Association)

## 🎯 Tujuan Pembelajaran
* Memahami hubungan asosiasi (*has-a relationship*) di mana 
  sebuah class menggunakan objek lain sebagai atributnya.
* Mengintegrasikan interaksi antar objek dan menjaga 
  sinkronisasi status antar class.
* Menerapkan enkapsulasi saat satu objek memodifikasi status 
  objek lain.

## 📖 Ringkasan Materi
Dalam sistem berskala nyata, class tidak berdiri sendiri 
melainkan saling berinteraksi. Pada tahap ini, class `Reservasi` 
memiliki referensi langsung ke objek `Meja`. 

Ketika reservasi dibuat, dibatalkan, atau dipindahkan, status 
ketersediaan pada objek `Meja` terkait otomatis diperbarui 
melalui setter (`setTersedia`) agar tidak terjadi bentrok.

## 📂 Daftar File & Penjelasan

### 🪑 `Meja.java`
Menyimpan data nomor meja, kapasitas, dan status ketersediaan 
meja restoran.

### 📅 `Reservasi.java`
Menyimpan detail pemesanan pelanggan dan objek `Meja` yang 
dipesan, serta logika pembaruan status meja.

### ▶️ `Main.java`
Menginisialisasi objek `Meja`, membuat `Reservasi`, dan 
mensimulasikan alur pemesanan maupun pembatalan.

## 💡 Konsep Kunci & Catatan Materi

### 🤝 Relasi *Has-A* (Association)
Class `Reservasi` memiliki (*has-a*) objek `Meja` sebagai 
atribut, memungkinkan akses ke perilaku `Meja` melalui 
delegasi method.

### 🎯 Single Source of Truth
Status ketersediaan meja hanya disimpan di dalam objek `Meja`, 
bukan diduplikasi di dalam `Reservasi`, agar tidak terjadi 
perbedaan status.

### 💬 Kolaborasi Antar Objek
Objek saling berkomunikasi dengan memanggil method `public` 
milik objek pasangannya.
