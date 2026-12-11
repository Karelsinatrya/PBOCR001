# 📚 Pertemuan 7 - Array of Objects & `ArrayList`

## 🎯 Tujuan Pembelajaran
* Mengelola sekumpulan objek dalam jumlah banyak menggunakan 
  struktur data dinamis `ArrayList`.
* Melakukan operasi CRUD dasar (tambah, baca, cari, dan hapus) 
  pada daftar objek.
* Menggunakan perulangan `for-each` untuk menelusuri seluruh 
  elemen objek di dalam koleksi.

## 📖 Ringkasan Materi
Berbeda dengan array standar yang ukurannya tetap (*fixed size*), 
**`ArrayList`** dari paket `java.util` memungkinkan penyimpanan 
objek secara dinamis sehingga daftar reservasi maupun meja dapat 
bertambah dan berkurang selama program berjalan. 

Pendekatan ini mempermudah pengelolaan riwayat transaksi serta 
pencarian data berdasarkan kriteria tertentu.

## ⚙️ Komponen Utama yang Diterapkan

### 📦 Deklarasi `ArrayList<T>`
Membuat daftar khusus penampung tipe objek tertentu (seperti 
`ArrayList<Reservasi>` atau `ArrayList<Meja>`).

### ➕ Manipulasi Koleksi
Menggunakan `.add()` untuk menambah data, `.get()` untuk 
mengakses elemen, dan `.remove()` untuk menghapus data.

### 🔁 Iterasi Objek
Menampilkan seluruh daftar data secara terstruktur memakai 
perulangan `for-each`.

## 💡 Konsep Kunci & Catatan Materi

### 🛡️ Generic Type Safety (`<T>`)
Penggunaan parameter tipe memastikan hanya objek dari class 
yang sesuai yang bisa masuk ke dalam `ArrayList`, mencegah 
error saat runtime.

### ⚖️ Array Statis vs ArrayList
Array memakai `.length` dan indeks `[]`, sedangkan `ArrayList` 
memakai `.size()` dan method `.get(index)` dengan kapasitas 
yang tumbuh otomatis.

### 🔍 Enhanced For-Loop (`for-each`)
Menyederhanakan pembacaan seluruh koleksi objek tanpa perlu 
mengelola variabel indeks secara manual.
