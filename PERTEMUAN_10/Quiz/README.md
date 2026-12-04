# Quiz Polimorfisme (Method Overriding) - Java

Program sederhana untuk mendemonstrasikan **polimorfisme** dengan **method overriding** pada class hewan.

## Struktur File

| File | Keterangan |
|------|------------|
| `Hewan.java` | Class induk (parent) |
| `Katak.java` | Class turunan: hewan amfibi |
| `Sapi.java` | Class turunan: hewan berkaki 4 |
| `Harimau.java` | Class turunan: hewan bergigi tajam |
| `Main.java` | Program utama untuk menjalankan |

Semua file berada di package `PERTEMUAN_10.Quiz`.

## Method

Class `Hewan` punya 3 method, lalu di-override oleh setiap class turunan:

| Method | Fungsi |
|--------|--------|
| `bergerak()` | Menampilkan cara hewan bergerak |
| `makan()` | Menampilkan cara hewan makan |
| `bersuara()` | Menampilkan suara hewan |

## Konsep

- **Inheritance (pewarisan):** `Katak`, `Sapi`, dan `Harimau` mewarisi class `Hewan` dengan kata kunci `extends`.
- **Overriding:** setiap class turunan menulis ulang method dari `Hewan` memakai `@Override`.
- **Polimorfisme:** objek dibuat bertipe `Hewan`, tetapi method yang dijalankan mengikuti class aslinya.

```java
Hewan h2 = new Katak();
h2.bergerak();   // yang jalan method milik Katak
```

## Cara Menjalankan

**Lewat VS Code:** buka file `Main.java`, lalu klik tombol **Run**.

**Lewat terminal:** dari folder yang berisi `PERTEMUAN_10`:

```
javac PERTEMUAN_10/Quiz/*.java
java PERTEMUAN_10.Quiz.Main
```

## Contoh Output

```
Hewan bergerak.
Hewan sedang makan.
Hewan mengeluarkan suara.

Katak melompat dan berenang.
Katak makan serangga.
Katak bersuara: kwek kwek.

Sapi berjalan dengan 4 kaki.
Sapi makan rumput.
Sapi bersuara: moooo.

Harimau berlari mengejar mangsa.
Harimau mencabik daging dengan gigi tajam.
Harimau bersuara: grrrr.
```