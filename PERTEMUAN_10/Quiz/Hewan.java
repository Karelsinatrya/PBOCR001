package PERTEMUAN_10.Quiz;

// Class induk
public class Hewan {
    private String nama; 

    // Constructor untuk mengisi nama
    Hewan(String nama) {
        this.nama = nama;
    }

    // Getter: cara class lain membaca nama
    String getNama() {
        return nama;
    }

    void bergerak() {
        System.out.println("Hewan bergerak.");
    }

    void makan() {
        System.out.println("Hewan sedang makan.");
    }

    void bersuara() {
        System.out.println("Hewan mengeluarkan suara.");
    }
}