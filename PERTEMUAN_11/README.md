## Soal 1 — Tebak Output (try, catch, finally)

Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris "B" ikut tercetak atau tidak beserta alasannya.
``` java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```
```
Output
- A
- C
- D
- E
```
B tidak tercetak alasannya:
    Karena array angka hanya punya index 0-2, sehingga angka[3] melempar ArrayIndexOutOfBoundsException. Program langsung ke code catch dan melewati code try, termasuk "B".

---------
## Soal 2 — Identifikasi Jenis Exception
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

1. int hasil = 15 / 0;
2. String nama = null; System.out.println(nama.length());
3. int nilai = Integer.parseInt("sepuluh");
4. int[] data = {1, 2}; System.out.println(data[5]);

## Jawaban:
1. Class AritmeticException
2. Class NullPointerException
3. Class NumberFormatException
4. Class ArrayIndexOutOfBoundsException

---------

## Soal 3 Cari dan Perbaiki Bug (Debugging)
Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

``` java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
``` 

#### Kesalahan 1:
Urutan catch terbalik. Exception adalah induk dari InputMismatchException, jadi catch kedua tidak akan pernah terjangkau dan program gagal dikompilasi. Class yang lebih spesifik harus ditulis lebih dulu.

#### Kesalahan 2:
Input yang salah tidak dibuang. Jika nextInt() gagal, teksnya masih tersimpan di buffer Scanner. Akibatnya teks itu terbaca terus dan terjadi infinite loop. Solusinya panggil sc.nextLine().

#### Perbaikannya:

``` java
package PERTEMUAN_11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // buang input yang salah
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                break;
            }
        }
    }
}
```
```
Output
Masukkan umur: 19
Umur: 19
```

--------

## Soal 4 — Penggunaan throw dan throws
Buatlah sebuah method public static void tarikSaldo(int saldo, int jumlah) throws Exception dengan ketentuan:

- Jika jumlah <= 0, lempar exception dengan pesan "Jumlah penarikan harus lebih dari 0".
- Jika jumlah > saldo, lempar exception dengan pesan "Saldo tidak mencukupi".
- Jika valid, tampilkan "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah).
- Kemudian panggil method tersebut dari main() di dalam blok try-catch (uji dengan kasus gagal, misalnya tarikSaldo(50000, 100000)) dan tampilkan pesan error menggunakan e.getMessage().

#### Jawaban:

``` java
package PERTEMUAN_11;

public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```
``` 
Output
Saldo tidak mencukupi
```

--------
## Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)
Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b. Ketentuan:

1. Tangani jika user memasukkan bukan angka (InputMismatchException).
2. Tangani jika b bernilai 0 (ArithmeticException).
3. Gunakan while (true) agar user diminta mengulang input sampai pembagian berhasil.
4. Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan. 

#### Jawaban:

```Java
package PERTEMUAN_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil: " + a + " / " + b + " = " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine(); // buang input yang salah
            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

```
Output
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---
Masukkan bilangan a: hahahah
Input harus berupa angka!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 5
Hasil: 10 / 5 = 2
--- Proses pengecekan selesai ---
```

#### Penjelasan
Program ini digunakan untuk membagi dua bilangan bulat yang dimasukkan user melalui Scanner. Proses input dan pembagian diletakkan di dalam perulangan while (true), sehingga user akan terus diminta mengisi nilai a dan b sampai pembagian berhasil. Di dalam blok try, program membaca kedua bilangan dengan nextInt(), menghitung a / b, menampilkan hasilnya, lalu keluar dari perulangan dengan break. Jika user memasukkan sesuatu yang bukan bilangan bulat, catch (InputMismatchException e) akan menampilkan pesan kesalahan dan membuang input tersebut dengan sc.nextLine(). Jika nilai b adalah 0, catch (ArithmeticException e) akan memberi tahu bahwa bilangan tidak bisa dibagi nol. Blok finally mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan, baik berhasil maupun gagal, dan setelah perulangan berakhir Scanner ditutup dengan sc.close().