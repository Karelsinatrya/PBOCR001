# 🧬 Pertemuan 9 - Inheritance (Pewarisan) & Hierarki Class

## 🎯 Tujuan Pembelajaran
* Memahami konsep pewarisan (*inheritance*) dengan kata kunci 
  `extends` untuk mengurangi duplikasi kode (*code reusability*).
* Merancang hubungan **Superclass** dan **Subclass** beserta 
  pemanggilan constructor induk menggunakan `super()`.
* Menerapkan *method overriding* untuk menyesuaikan perilaku 
  method warisan pada subclass.

## 📖 Ringkasan Materi
**Inheritance** memungkinkan class baru mewarisi atribut dan 
method dari class induknya. Pada studi kasus reservasi restoran, 
pencatatan umum dipisahkan ke superclass `Transaksi`.

`Reservasi` bertindak sebagai subclass yang mewarisi atribut 
dasar transaksi sekaligus menambahkan fitur khusus seperti bonus 
makanan/minuman gratis, perhitungan selisih jam, dan pindah meja.

## 📂 Daftar File & Penjelasan

### 🧾 `Transaksi.java`
Superclass penyimpan atribut dan method dasar transaksi 
(kode transaksi, nama pelanggan, dan waktu transaksi).

### 🍽️ `Reservasi.java`
Subclass dari `Transaksi` (`extends Transaksi`) dengan atribut 
`makananGratis`, `minumanGratis`, referensi `Meja`, serta 
method `tampilkanInfo()`, `batalkan()`, `hitungSelisihJam()`, 
dan `pindahMeja()`.

### 🪑 `Meja.java`
Mengelola informasi nomor meja (`getNomorMeja()`) dan status 
ketersediaan meja (`setTersedia()`).

### ▶️ `Main.java`
Menjalankan simulasi pembuatan transaksi reservasi, pengecekan 
bonus, perpindahan meja, dan pembatalan reservasi.

## 💡 Konsep Kunci & Catatan Materi

### 🌳 Relasi *Is-A* (Inheritance)
`Reservasi` adalah bentuk spesifik dari `Transaksi` (*Reservasi 
is-a Transaksi*), sehingga seluruh atribut umum cukup 
didefinisikan satu kali di induk.

### ⬆️ Kata Kunci `super`
Digunakan untuk memanggil constructor milik superclass 
(`super(...)`) pada baris pertama constructor subclass atau 
mengakses method induk yang di-*override*.

### 🎭 Method Overriding (`@Override`)
Subclass mendefinisikan ulang method milik superclass (seperti 
`tampilkanInfo()`) dengan nama dan parameter sama untuk 
menambahkan detail khusus.
