import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Meja> daftarMeja = new ArrayList<>();
    static ArrayList<Reservasi> daftarReservasi = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        siapkanMeja();

        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaAngka("Pilih: ");

            if (pilihan == 1) {
                tampilkanDaftarMeja();
            } else if (pilihan == 2) {
                buatReservasi();
            } else if (pilihan == 3) {
                tampilkanDaftarReservasi();
            } else if (pilihan == 4) {
                batalkanReservasi();
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }

    // ===== FUNCTION TANPA PARAMETER, TANPA RETURN (void) =====
    static void siapkanMeja() {
        for (int i = 1; i <= 5; i++) daftarMeja.add(new Meja(i, i % 2 == 0 ? 4 : 2));
    }

    static void tampilkanMenu() {
        System.out.println("\n===== SISTEM RESERVASI MEJA KAFE =====");
        System.out.println("1. Lihat Meja");
        System.out.println("2. Reservasi");
        System.out.println("3. Lihat Reservasi");
        System.out.println("4. Batalkan Reservasi");
        System.out.println("0. Keluar");
    }

    static void tampilkanDaftarMeja() {
        System.out.println("\n-- Daftar Meja --");
        for (Meja m : daftarMeja)
            System.out.println("Meja " + m.nomorMeja + " | kapasitas " + m.kapasitas + " | " + (m.tersedia ? "kosong" : "terisi"));
    }

    static void tampilkanDaftarReservasi() {
        System.out.println("\n-- Daftar Reservasi --");
        if (daftarReservasi.isEmpty()) System.out.println("Belum ada reservasi.");
        for (Reservasi r : daftarReservasi) r.tampilkanInfo();
    }

    // ===== FUNCTION DENGAN PARAMETER DAN RETURN VALUE =====
    static int bacaAngka(String pesan) {
        System.out.print(pesan);
        int angka = input.nextInt();
        input.nextLine();
        return angka;
    }

    static double bacaDesimal(String pesan) {
        System.out.print(pesan);
        double angka = input.nextDouble();
        input.nextLine();
        return angka;
    }

    static String bacaTeks(String pesan) {
        System.out.print(pesan);
        return input.nextLine();
    }

    static boolean depositValid(double deposit) {
        return deposit == 250000;
    }

    static Meja cariMejaTersedia(int jumlah) {
        for (Meja m : daftarMeja)
            if (m.tersedia && m.kapasitas >= jumlah) return m;
        return null;
    }

    static Reservasi cariReservasi(String nama) {
        Reservasi target = null;
        for (Reservasi r : daftarReservasi)
            if (r.nama.equalsIgnoreCase(nama)) target = r;
        return target;
    }

    // ===== FUNCTION YANG MEMANGGIL FUNCTION LAIN =====
    static void buatReservasi() {
        String nama = bacaTeks("Nama: ");
        int jumlah = bacaAngka("Jumlah orang: ");
        String jam = bacaTeks("Jam: ");

        Meja meja = cariMejaTersedia(jumlah);
        if (meja == null) {
            System.out.println("Meja tidak tersedia.");
            return;
        }

        double deposit = bacaDesimal("Deposit (wajib 250000): ");
        if (!depositValid(deposit)) {
            System.out.println("Deposit harus tepat Rp250000.");
            return;
        }

        meja.tersedia = false;
        daftarReservasi.add(new Reservasi(nama, jumlah, jam, meja, deposit));
        System.out.println("Reservasi berhasil!");
    }

    static void batalkanReservasi() {
        if (daftarReservasi.isEmpty()) {
            System.out.println("Belum ada reservasi.");
            return;
        }

        Reservasi target = cariReservasi(bacaTeks("Nama pemesan yang mau dibatalkan: "));
        if (target == null) {
            System.out.println("Reservasi tidak ditemukan.");
            return;
        }

        int jamSekarang = bacaAngka("Jam sekarang (contoh 18): ");
        target.batalkan(jamSekarang, Integer.parseInt(target.jam.split(":")[0]));
        daftarReservasi.remove(target);
    }
}

class Meja {
    int nomorMeja, kapasitas;
    boolean tersedia;

    Meja(int nomorMeja, int kapasitas) {
        this.nomorMeja = nomorMeja;
        this.kapasitas = kapasitas;
        this.tersedia = true;
    }
}

class Reservasi {
    String nama, jam;
    int jumlah;
    Meja meja;
    double deposit;

    Reservasi(String nama, int jumlah, String jam, Meja meja, double deposit) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.jam = jam;
        this.meja = meja;
        this.deposit = deposit;
    }

    void tampilkanInfo() {
        System.out.println(nama + " | " + jumlah + " orang | jam " + jam + " | meja " + meja.nomorMeja + " | deposit " + deposit);
    }

    void batalkan(int jamSekarang, int jamReservasi) {
        if (jamReservasi - jamSekarang < 1) {
            System.out.println("Dibatalkan mendadak, deposit hangus: Rp" + deposit);
        } else {
            System.out.println("Dibatalkan, deposit dikembalikan: Rp" + deposit);
        }
        meja.tersedia = true;
    }
}