package PERTEMUAN_10.Quiz;

// Class turunan: Sapi (berkaki 4)
public class Sapi extends Hewan {
    @Override
    void bergerak() {
        System.out.println("Sapi berjalan dengan 4 kaki.");
    }

    @Override
    void makan() {
        System.out.println("Sapi makan rumput.");
    }

    @Override
    void bersuara() {
        System.out.println("Sapi bersuara: moooo.");
    }
}