package PERTEMUAN_10.Quiz;

// Class katak (amfibi)
public class Katak extends Hewan {
    @Override
    void bergerak() {
        System.out.println("Katak melompat dan berenang.");
}
    @Override
    void makan() {
        System.out.println("Katak makan serangga.");
}
    @Override
    void bersuara() {
        System.out.println("Katak bersuara: kwek kwek.");
    }
}