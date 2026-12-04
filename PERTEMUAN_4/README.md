# 🔒 Pertemuan 4 - Access Modifier & Encapsulation

## 🎯 Tujuan Pembelajaran

- Memahami konsep penyembunyian data (data hiding) sebagai
salah satu pilar utama OOP.

- Mengatur hak akses atribut dan method menggunakan access
modifier (private, public, dan default).

- Membuat method Getter dan Setter untuk mengontrol
pembacaan dan perubahan nilai atribut.

## 📖 Ringkasan Materi

Encapsulation bertujuan melindungi data internal objek agar
tidak diubah secara sembarangan dari luar class.

Dengan menandai atribut memakai private, atribut hanya bisa
diakses dari dalam class itu sendiri. Akses dari luar diarahkan
lewat method public berupa Getter (mengambil nilai) dan
Setter (mengubah nilai disertai logika validasi).

# ⚙️ Komponen Utama yang Diterapkan

### 🛡️ Access Modifier private

Mengunci variabel instance agar tidak bisa diubah langsung
melalui operator titik (.).

### 📤 Method Getter (get...)

Mengembalikan nilai atribut internal sesuai tipe datanya
secara aman.

### 📥 Method Setter (set...)

Memperbarui nilai atribut disertai pengecekan kondisi agar
data tetap konsisten dan valid.

### 💡 Konsep Kunci & Catatan Materi

### ✅ Data Integrity

Setter berfungsi sebagai gerbang validasi (contoh: menolak
angka negatif untuk harga atau kapasitas) sebelum nilai
disimpan ke atribut.

### 🔐 Read-Only & Write-Only

Atribut bisa dibuat hanya dapat dibaca (read-only) dengan
menyediakan Getter saja tanpa Setter.

### 🔧 Fleksibilitas Pemeliharaan

Struktur internal class dapat diubah tanpa merusak kode pada
class lain selama tanda tangan Getter/Setter tetap sama.
