import java.util.ArrayList;
import java.util.Scanner;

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
}

public class PROJEK {
    static ArrayList<Meja> daftarMeja = new ArrayList<>();
    static ArrayList<Reservasi> daftarReservasi = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) daftarMeja.add(new Meja(i, i % 2 == 0 ? 4 : 2));

        int pilihan;
        do {
            System.out.println("\n ===== SISTEM RESERVASI MEJA CAFE ====");
            System.out.println("1. Lihat meja ");
            System.out.println("2. Reservasi ");
            System.out.println("3. Lihat Reservasi ");
            System.out.println("0. keluar ");

            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.println("\n -- Daftar Meja --");
                for (Meja m : daftarMeja)
                    System.out.println("Meja " + m.nomorMeja + " kapasitas " + m.kapasitas + " " + (m.tersedia ? "kosong" : "terisi"));
            } else if (pilihan == 2) {
                buatReservasi();
            } else if (pilihan == 3) {
                System.out.println("\n -- Daftar Reservasi --");
                if (daftarReservasi.isEmpty()) System.out.println("Belum ada reservasi.");
                for (Reservasi r : daftarReservasi) r.tampilkanInfo();
            }else if (pilihan == 0) {
                System.out.println("Program selesai. ");
            }else {
                System.out.println("Pilihan tidak valid. ");
            }
        } while (pilihan != 0);

        input.close();
    }

    static Meja cariMejaTersedia(int jumlah) {
        for (Meja m : daftarMeja)
            if (m.tersedia && m.kapasitas >= jumlah) return m;
        return null;
    }

    static void buatReservasi() {
        System.out.println("Nama: ");
        String nama = input.nextLine();
        System.out.println("Jumlah orang: ");
        int jumlah = input.nextInt();
        input.nextLine();
        System.out.println("Jam: ");
        String jam = input.nextLine();

        Meja meja = cariMejaTersedia(jumlah);
        if (meja == null) {
            System.out.println("Meja tidak tersedia.");
            return;
        }

        System.out.print("Deposit (Minimal 250000): ");
        double deposit = input.nextDouble();
        input.nextLine();

        meja.tersedia = false;
        daftarReservasi.add(new Reservasi(nama, jumlah, jam, meja, deposit));
        System.out.println("Reservasi berhasil!");
    }
}
