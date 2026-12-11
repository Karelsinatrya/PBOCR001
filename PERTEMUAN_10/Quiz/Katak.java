package PERTEMUAN_10.Quiz;

// Class turunan: Katak
public class Katak extends Hewan {
    Katak() {
        super("Katak");
    }

    @Override
    void bergerak() {
        super.bergerak(); // buat panggil method milik Hewan
        System.out.println(getNama() + " melompat dan berenang.");
    }

    @Override
    void makan() {
        super.makan(); // buat panggil method milik Hewan
        System.out.println(getNama() + " makan serangga.");
    }

    @Override
    void bersuara() {
        super.bersuara(); // buat panggil method milik Hewan
        System.out.println(getNama() + " bersuara: kwek kwek.");
    }
}