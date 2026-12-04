### 🛠️ Pertemuan 3 - Constructor, this, & Overloading

### 🎯 Tujuan Pembelajaran

Memahami fungsi dan cara kerja constructor saat proses
pembuatan objek baru.

Menggunakan kata kunci this untuk membedakan variabel
instance (atribut class) dengan parameter lokal.

Menerapkan konsep overloading pada constructor dan method.

### 📖 Ringkasan Materi

Constructor adalah method khusus yang namanya sama persis
dengan nama class dan tidak memiliki return type (bahkan
tanpa void). Constructor otomatis dipanggil saat new
dieksekusi agar objek langsung memiliki nilai awal yang valid.

Selain itu, Overloading memungkinkan satu class memiliki
beberapa method atau constructor bernama sama asalkan daftar
parameternya berbeda (jumlah atau tipe datanya).

### ⚙️ Komponen Utama yang Diterapkan

### 🏭 Default & Parameterized Constructor

Menyediakan opsi pembuatan objek tanpa parameter maupun dengan
pengisian data awal secara langsung.

### 🎯 Penggunaan Keyword this

Menghindari variable shadowing saat nama parameter lokal
sama dengan nama atribut class.

### 🔄 Alur Pemanggilan Method (Calling Sequence)

Melacak urutan eksekusi antar method saat objek dibuat dan
dipanggil di dalam program.

## 💡 Konsep Kunci & Catatan Materi

### ⚙️ Aturan Constructor Bawaan

Jika tidak ada constructor yang ditulis, Java otomatis membuat
default constructor kosong; namun jika sudah membuat satu
constructor berparameter, constructor kosong harus ditulis
manual jika masih dibutuhkan.

### 🔀 Syarat Overloading

Dibedakan berdasarkan jumlah parameter, tipe data parameter,
atau urutan tipe parameter—bukan dari perbedaan return type.

### ⛓️ Constructor Chaining (this())

Memungkinkan satu constructor memanggil constructor lain di
dalam class yang sama untuk menghindari duplikasi kode.
