import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Table> daftarMeja = new ArrayList<>();
    static ArrayList<Reservation> daftarReservasi = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static String[] menuMakanan = {"Kentang Goreng", "Roti Bakar", "Pisang Goreng"};
    static String[] menuMinuman = {"Es Teh", "Kopi Hitam", "Lemon Tea"};

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n===== SISTEM RESERVASI MEJA KAFE =====");
            System.out.println("1. Lihat Meja");
            System.out.println("2. Tambah Meja");
            System.out.println("3. Reservasi");
            System.out.println("4. Lihat Reservasi");
            System.out.println("5. Batalkan Reservasi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.println("\n-- Daftar Meja --");
                if (daftarMeja.isEmpty()) System.out.println("Belum ada meja.");
                for (Table m : daftarMeja)
                    System.out.println("Meja " + m.getNomorMeja() + " | kapasitas " + m.getKapasitas() +
                        " | " + (m.isTersedia() ? "kosong" : "terisi"));
            } else if (pilihan == 2) {
                tambahMeja();
            } else if (pilihan == 3) {
                buatReservasi();
            } else if (pilihan == 4) {
                System.out.println("\n-- Daftar Reservasi --");
                if (daftarReservasi.isEmpty()) System.out.println("Belum ada reservasi.");
                for (Reservation r : daftarReservasi) r.tampilkanInfo();
            } else if (pilihan == 5) {
                batalkanReservasi();
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }

    static void tambahMeja() {
        System.out.print("Nomor meja: ");
        int nomor = input.nextInt();
        System.out.print("Kapasitas (jumlah orang): ");
        int kapasitas = input.nextInt();
        input.nextLine();

        daftarMeja.add(new Table(nomor, kapasitas));
        System.out.println("Meja " + nomor + " dengan kapasitas "
        + kapasitas + " orang berhasil ditambahkan.");
    }

    static Table cariMejaTersedia(int jumlah) {
        for (Table m : daftarMeja)
            if (m.isTersedia() && m.getKapasitas() >= jumlah) return m;
        return null;
    }

    static void buatReservasi() {
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Jumlah orang: ");
        int jumlah = input.nextInt();
        input.nextLine();
        System.out.print("Jam: ");
        String jam = input.nextLine();

        Table meja = cariMejaTersedia(jumlah);
        if (meja == null) {
            System.out.println("Meja tidak tersedia.");
            return;
        }

        System.out.print("Deposit (wajib 250000): ");
        double deposit = input.nextDouble();
        input.nextLine();

        if (deposit != 250000) {
            System.out.println("Deposit harus tepat Rp250000.");
            return;
        }

        System.out.println("\nDeposit lunas! Silakan pilih bonus gratis:");
        System.out.println("-- Pilih Makanan --");
        for (int i = 0; i < menuMakanan.length; i++) System.out.println((i + 1) +
        ". " + menuMakanan[i]);
        System.out.print("Pilih nomor: ");
        int pilihMakanan = input.nextInt();
        input.nextLine();

        System.out.println("-- Pilih Minuman --");
        for (int i = 0; i < menuMinuman.length; i++) System.out.println((i + 1) +
        ". " + menuMinuman[i]);
        System.out.print("Pilih nomor: ");
        int pilihMinuman = input.nextInt();
        input.nextLine();

        String makanan = menuMakanan[pilihMakanan - 1];
        String minuman = menuMinuman[pilihMinuman - 1];

        meja.setTersedia(false);
        daftarReservasi.add(new Reservation(nama, jumlah, jam, meja, deposit, makanan, minuman));
        System.out.println("Reservasi berhasil! Bonus: " + makanan + " + " + minuman);
    }

    static void batalkanReservasi() {
        if (daftarReservasi.isEmpty()) {
            System.out.println("Belum ada reservasi.");
            return;
        }

        System.out.print("Nama pemesan yang mau dibatalkan: ");
        String nama = input.nextLine();

        Reservation target = null;
        for (Reservation r : daftarReservasi)
            if (r.getNama().equalsIgnoreCase(nama)) target = r;

        if (target == null) {
            System.out.println("Reservasi tidak ditemukan.");
            return;
        }

        System.out.print("Jam sekarang (contoh 18): ");
        int jamSekarang = input.nextInt();
        input.nextLine();

        target.batalkan(jamSekarang, Integer.parseInt(target.getJam().split(":")[0]));
        daftarReservasi.remove(target);
    }
}
