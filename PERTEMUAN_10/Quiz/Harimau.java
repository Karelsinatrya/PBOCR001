package PERTEMUAN_10.Quiz;

// Class turunan: Harimau
public class Harimau extends Hewan {
    Harimau() {
        super("Harimau");
    }

    @Override
    void bergerak() {
        super.bergerak(); // buat panggil method milik Hewan
        System.out.println(getNama() + " berlari mengejar mangsa.");
    }

    @Override
    void makan() {
        super.makan(); // buat panggil method milik Hewan
        System.out.println(getNama() + " mencabik daging dengan gigi tajam.");
    }

    @Override
    void bersuara() {
        super.bersuara(); // buat panggil method milik Hewan
        System.out.println(getNama() + " bersuara: grrrr.");
    }
}