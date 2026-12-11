package PERTEMUAN_10.Quiz;

// Class turunan: Sapi 
public class Sapi extends Hewan {
    Sapi() {
        super("Sapi");
    }

    @Override
    void bergerak() {
        super.bergerak(); // buat panggil method milik Hewan
        System.out.println(getNama() + " berjalan dengan 4 kaki.");
    }

    @Override
    void makan() {
        super.makan(); // buat panggil method milik Hewan
        System.out.println(getNama() + " makan rumput.");
    }

    @Override
    void bersuara() {
        super.bersuara(); // buat panggil method milik Hewan
        System.out.println(getNama() + " bersuara: moooo.");
    }
}