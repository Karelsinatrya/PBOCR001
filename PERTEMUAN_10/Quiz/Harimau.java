package PERTEMUAN_10.Quiz;

// Class turunan: Harimau (gigi tajam)
public class Harimau extends Hewan {
    @Override
    void bergerak() {
        System.out.println("Harimau berlari mengejar mangsa.");
    }

    @Override
    void makan() {
        System.out.println("Harimau mencabik daging dengan gigi tajam.");
    }

    @Override
    void bersuara() {
        System.out.println("Harimau bersuara: grrrr.");
    }
}
